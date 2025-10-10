package com.ra.base_spring_boot.repository;

import com.ra.base_spring_boot.dto.resp.CareNoteResponse;
import com.ra.base_spring_boot.model.CareNote;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CareNoteRepository extends JpaRepository<CareNote, Long> {
    Page<CareNote> findCareNotesByDepartment_IdAndPatient_Id(Pageable pageable, Long departmentId, Long patientId);
}
