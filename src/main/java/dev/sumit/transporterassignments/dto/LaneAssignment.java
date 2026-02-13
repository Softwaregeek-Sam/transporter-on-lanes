package dev.sumit.transporterassignments.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LaneAssignment {
    private Integer laneId;
    private Integer transporterId;
}
