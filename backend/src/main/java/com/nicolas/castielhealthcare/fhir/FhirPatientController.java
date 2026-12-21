package com.nicolas.castielhealthcare.fhir;
import com.nicolas.castielhealthcare.patient.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;
@RestController
public class FhirPatientController {
    private final PatientRepository repository;
    public FhirPatientController(PatientRepository repository){this.repository=repository;}
    @GetMapping("/fhir/Patient/{id}")
    public Map<String,Object> patient(@PathVariable Long id){
        Patient p=repository.findById(id).orElseThrow(()->
                new ResponseStatusException(HttpStatus.NOT_FOUND,"Patient not found"));
        String gender="F".equalsIgnoreCase(p.getGender())?"female":
                "M".equalsIgnoreCase(p.getGender())?"male":"unknown";
        return Map.of(
                "resourceType","Patient",
                "id",String.valueOf(p.getId()),
                "identifier",List.of(Map.of("system","urn:castiel:his","value",p.getExternalId())),
                "name",List.of(Map.of("text",p.getFullName())),
                "birthDate",String.valueOf(p.getBirthDate()),
                "gender",gender);
    }
}