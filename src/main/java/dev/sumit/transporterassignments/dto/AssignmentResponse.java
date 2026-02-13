package dev.sumit.transporterassignments.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssignmentResponse {
    private String status;
    private Integer totalCost;
    private List<LaneAssignment> assignments;
    private List<Integer> selectedTransporters;
}
