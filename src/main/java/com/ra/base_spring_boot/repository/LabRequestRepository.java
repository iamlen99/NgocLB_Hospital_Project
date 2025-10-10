package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.dto.resp.LabRequestResponse;
import com.ra.base_spring_boot.model.LabRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Range;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface LabRequestRepository extends JpaRepository<LabRequest, Long> {
    @Query("""
                    SELECT lr FROM LabRequest lr
                    WHERE lr.status = com.ra.base_spring_boot.model.constants.LabRequestStatus.PENDING
                    AND lr.doctor.department.id = :departmentId
                    AND lr.labTest.id = :labTestId
            """)
    Page<LabRequest> findPendingByDepartmentAndLabTest(Pageable pageable, @Param("departmentId") Long departmentId, @Param("labTestId") Long labTestId);

    LabRequest findLabRequestByIdAndDoctor_Department_Id(Long id, Long departmentId);
}
