package com.nghia.hotelbooking.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.nghia.hotelbooking.dto.response.RoleResponse;
import com.nghia.hotelbooking.dto.response.RoomCheckoutResponse;
import com.nghia.hotelbooking.dto.response.RoomTypeResponse;
import com.nghia.hotelbooking.dto.response.UserResponse;
import com.nghia.hotelbooking.entity.Branch;
import com.nghia.hotelbooking.entity.RoomType;
import com.nghia.hotelbooking.entity.RoomTypeBookingTypePrice;
import com.nghia.hotelbooking.entity.User;
import com.nghia.hotelbooking.enums.BranchStatus;
import com.nghia.hotelbooking.exception.AppException;
import com.nghia.hotelbooking.exception.ErrorCode;
import com.nghia.hotelbooking.mapper.BranchMapper;
import com.nghia.hotelbooking.mapper.RoomTypeMapper;
import com.nghia.hotelbooking.mapper.UserMapper;
import com.nghia.hotelbooking.repository.RoomTypeBookingTypePriceRepository;
import com.nghia.hotelbooking.repository.RoomTypeLockRepository;
import com.nghia.hotelbooking.repository.RoomTypeRepository;
import com.nghia.hotelbooking.repository.UserRepository;
import com.nghia.hotelbooking.util.BookingTimeUtil;
import com.nghia.hotelbooking.util.PriceCalculatorUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class CheckoutService {

    private final RoomTypeRepository roomTypeRepository;
    private final RoomTypeBookingTypePriceRepository roomTypeBookingTypePriceRepository;
    private final RoomAvailabilityService roomAvailabilityService;

    @Autowired
    UserRepository userRepository;

    @Autowired
    UserMapper  userMapper;

    @Autowired
    RoomTypeMapper roomTypeMapper;

    @Autowired
    BranchMapper branchMapper;

    @Autowired
    RoomTypeLockRepository  roomTypeLockRepository;


    public CheckoutService(RoomTypeRepository roomTypeRepository,
                           RoomTypeBookingTypePriceRepository roomTypeBookingTypePriceRepository,
                           RoomAvailabilityService roomAvailabilityService) {
        this.roomTypeRepository = roomTypeRepository;
        this.roomTypeBookingTypePriceRepository = roomTypeBookingTypePriceRepository;
        this.roomAvailabilityService = roomAvailabilityService;
    }


    @PreAuthorize("hasAuthority('SCOPE_ROLE_CUSTOMER')")
    public RoomCheckoutResponse checkRoomAvailability(
            Long roomTypeId,
            String bookingTypeCode,
            LocalDateTime checkIn,
            LocalDateTime checkOut,
            Integer hours
    ) {
        RoomType roomType = roomTypeRepository.findById(roomTypeId)
                .orElseThrow(() -> new AppException(ErrorCode.ROOM_TYPE_NOT_FOUND, "Room type not found"));

        // 👉 Lấy branch từ roomType và kiểm tra status
        Branch branch = roomType.getBranch();
        if (branch.getStatus() == BranchStatus.MAINTENANCE) {
            throw new AppException(ErrorCode.UNHANDLED_EXCEPTION, "Branch is under maintenance.");
        }


        LocalDateTime normalizedCheckIn = checkIn;
        LocalDateTime normalizedCheckOut = checkOut;
        if (normalizedCheckIn != null && normalizedCheckOut == null && hours != null && hours > 0) {
            normalizedCheckOut = normalizedCheckIn.plusHours(hours);
        }

        RoomTypeBookingTypePrice priceCfg = roomTypeBookingTypePriceRepository
                .findByRoomTypeIdAndBookingTypeCode(roomTypeId, bookingTypeCode)
                .orElseThrow(() -> new AppException(ErrorCode.ROOM_TYPE_BOOKING_TYPE_PRICE_NOT_FOUND,
                        "Không tìm thấy cấu hình giá cho roomTypeId=" + roomTypeId));

        if (normalizedCheckIn != null && normalizedCheckOut != null) {
            BookingTimeUtil.validateBookingTime(normalizedCheckIn, normalizedCheckOut, priceCfg.getBookingType());
        }

        boolean available = roomAvailabilityService.isRoomTypeAvailable(
                roomTypeId, normalizedCheckIn, normalizedCheckOut);

        BigDecimal computedPrice = PriceCalculatorUtil.computeSearchPrice(priceCfg,
                priceCfg.getBookingType(),
                normalizedCheckIn,
                normalizedCheckOut,
                hours);

        int availableRooms = roomAvailabilityService.countAvailableRooms(
                roomTypeId, normalizedCheckIn, normalizedCheckOut);

        // 👉 Kiểm tra khóa loại phòng
        if (normalizedCheckIn != null && normalizedCheckOut != null) {
            int lockedCount = roomTypeLockRepository.countLocksByRoomTypeAndBranchAndBookingTypeAndDateRange(
                    roomTypeId,
                    roomType.getBranch().getId(),
                    bookingTypeCode,
                    normalizedCheckIn,
                    normalizedCheckOut
            );
            if (lockedCount > 0) {
                availableRooms = 0; // Nếu có khóa thì set về 0
            }
        }

        // 👉 Lấy email từ token
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND, "User not found"));

        UserResponse userRes = userMapper.toUserResponse(user);

        return RoomCheckoutResponse.builder()
                .roomType(roomTypeMapper.toRoomTypeResponse(roomType))
                .branch(branchMapper.toBranchResponse(roomType.getBranch()))
                .bookingTypeCode(bookingTypeCode)
                .checkIn(normalizedCheckIn)
                .checkOut(normalizedCheckOut)
                .hours(hours)
                .price(computedPrice)
                .currency(priceCfg.getCurrency() != null ? priceCfg.getCurrency() : "VND")
                .availableRooms(availableRooms)
                .user(userRes) // thêm user vào response
                .build();
    }
}