package com.nghia.hotelbooking.repository;

import com.nghia.hotelbooking.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepository extends JpaRepository<Permission, String> {
}
