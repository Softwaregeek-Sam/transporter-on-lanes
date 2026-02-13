package dev.sumit.transporterassignments.controller;


import dev.sumit.transporterassignments.dto.AssignmentRequest;
import dev.sumit.transporterassignments.dto.AssignmentResponse;
import dev.sumit.transporterassignments.dto.InputDataRequest;
import dev.sumit.transporterassignments.dto.InputDataResponse;
import dev.sumit.transporterassignments.service.TransporterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/transporters")
public class TransporterController {

    @Autowired
    private TransporterService transporterService;

    @PostMapping("/input")
    public ResponseEntity<InputDataResponse> submitInput(@RequestBody InputDataRequest request) {
        InputDataResponse response = transporterService.saveInputData(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/assignment")
    public ResponseEntity<AssignmentResponse> getAssignment(@RequestBody AssignmentRequest request) {
        AssignmentResponse response = transporterService.getOptimizedAssignment(request);
        return ResponseEntity.ok(response);
    }
}

