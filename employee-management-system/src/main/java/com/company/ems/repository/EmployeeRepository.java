package com.company.ems.repository;

import com.company.ems.entity.Employee;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Optional<Employee> findByIdAndDeletedFalse(Long id);

    boolean existsByEmailAndDeletedFalse(String email);

    boolean existsByEmployeeId(String employeeId);

    @Query("""
        SELECT e FROM Employee e
        WHERE e.deleted = false
        AND (:search IS NULL OR LOWER(CONCAT(e.firstName,' ',e.lastName)) LIKE LOWER(CONCAT('%', :search, '%')))
        AND (:department IS NULL OR LOWER(e.department) = LOWER(:department))
        AND (:designation IS NULL OR LOWER(e.designation) = LOWER(:designation))
        AND (:isActive IS NULL OR e.isActive = :isActive)
    """)
    Page<Employee> searchEmployees(
            @Param("search") String search,
            @Param("department") String department,
            @Param("designation") String designation,
            @Param("isActive") Boolean isActive,
            Pageable pageable
    );

    @Query("SELECT COUNT(e) FROM Employee e WHERE e.deleted = false")
    long countAllNotDeleted();

    @Query("SELECT COUNT(e) FROM Employee e WHERE e.deleted = false AND e.isActive = true")
    long countActive();

    @Query("SELECT COUNT(e) FROM Employee e WHERE e.deleted = false AND e.isActive = false")
    long countInactive();

    @Query("SELECT COALESCE(SUM(e.salary), 0) FROM Employee e WHERE e.deleted = false")
    BigDecimal totalSalary();

    @Query("SELECT COALESCE(AVG(e.salary), 0) FROM Employee e WHERE e.deleted = false")
    BigDecimal averageSalary();
}
