package com.nghia.hotelbooking.service;

import com.nghia.hotelbooking.entity.Room;
import com.nghia.hotelbooking.enums.BookingStatus;
import com.nghia.hotelbooking.repository.BookingRepository;
import com.nghia.hotelbooking.repository.RoomRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Log4j2
public class RoomAvailabilityService {
    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private BookingRepository bookingRepository;

    private static final List<BookingStatus> ACTIVE_STATUSES = List.of(
            BookingStatus.PENDING,
            BookingStatus.RESERVED,
            BookingStatus.PAID,
            BookingStatus.CHECKED_IN
    );


    public boolean isRoomTypeAvailable(Long roomTypeId, LocalDateTime checkIn, LocalDateTime checkOut) {
        int totalRooms = roomRepository.countByRoomType_Id(roomTypeId);

        int occupiedBookings = bookingRepository.countActiveBookingsByRoomTypeAndDateRange(
                roomTypeId,
                ACTIVE_STATUSES,
                checkIn,
                checkOut
        );

        log.info("Check availability: roomTypeId={}, checkIn={}, checkOut={}, totalRooms={}, occupiedBookings={}",
                roomTypeId, checkIn, checkOut, totalRooms, occupiedBookings);

        return occupiedBookings < totalRooms;
    }

    public int countAvailableRooms(Long roomTypeId, LocalDateTime checkIn, LocalDateTime checkOut) {

        int totalRooms = roomRepository.countByRoomType_Id(roomTypeId);

        int occupiedBookings = bookingRepository.countActiveBookingsByRoomTypeAndDateRange(
                roomTypeId,
                ACTIVE_STATUSES,
                checkIn,
                checkOut
        );

        int availableRooms = totalRooms - occupiedBookings;
        log.info("Count available rooms: roomTypeId={}, totalRooms={}, occupiedBookings={}, availableRooms={}",
                roomTypeId, totalRooms, occupiedBookings, availableRooms);

        return Math.max(availableRooms, 0);
    }
}

