package dev.sumit.transporterassignments.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LaneQuote {
    private Integer laneId;
    private Integer quote;
}