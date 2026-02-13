package dev.sumit.transporterassignments.dto;

import dev.sumit.transporterassignments.model.Lane;
import dev.sumit.transporterassignments.model.Transporter;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InputDataRequest {
    private List<Lane> lanes;
    private List<Transporter> transporters;
}