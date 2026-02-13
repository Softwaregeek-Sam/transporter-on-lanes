package dev.sumit.transporterassignments.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Lane {
    private Integer id;
    private String origin;
    private String destination;
}
