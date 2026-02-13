package dev.sumit.transporterassignments.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transporter {
    private Integer id;
    private String name;
    private List<LaneQuote> laneQuotes;
}

