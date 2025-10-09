package com.ra.base_spring_boot.services;

import com.ra.base_spring_boot.dto.req.VisitEncounterRequest;
import com.ra.base_spring_boot.model.VisitEncounter;

public interface IVisitEncounterService {
    VisitEncounter findById(Long id);
    VisitEncounter createVisitEncounter(VisitEncounterRequest visitEncounterRequest);
    VisitEncounter updateVisitEncounter(VisitEncounterRequest visitEncounterRequest);
}
