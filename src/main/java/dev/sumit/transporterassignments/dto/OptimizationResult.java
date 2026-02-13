package dev.sumit.transporterassignments.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;
@Getter
@Setter
public class OptimizationResult {
    int totalCost;
    List<LaneAssignment> assignments;
    List<Integer> selectedTransporters;
}
