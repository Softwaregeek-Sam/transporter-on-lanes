package dev.sumit.transporterassignments.service;

import dev.sumit.transporterassignments.dto.*;
import dev.sumit.transporterassignments.model.Lane;
import dev.sumit.transporterassignments.model.LaneQuote;
import dev.sumit.transporterassignments.model.Transporter;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class TransporterService{

    private List<Lane> lanes;
    private List<Transporter> transporters;

    public InputDataResponse saveInputData(InputDataRequest request) {
        this.lanes = request.getLanes();
        this.transporters = request.getTransporters();

        InputDataResponse response = new InputDataResponse();
        response.setStatus("success");
        response.setMessage("Input data saved successfully.");
        return response;
    }

    public AssignmentResponse getOptimizedAssignment(AssignmentRequest request) {
        if (lanes == null || transporters == null) {
            throw new RuntimeException("No input data available. Please submit data first.");
        }

        int maxTransporters = request.getMaxTransporters();


        OptimizationResult result = findBestAssignment(maxTransporters);

        AssignmentResponse response = new AssignmentResponse();
        response.setStatus("success");
        response.setTotalCost(result.getTotalCost());
        response.setAssignments(result.getAssignments());
        response.setSelectedTransporters(result.getSelectedTransporters());

        return response;
    }

    private OptimizationResult findBestAssignment(int maxTransporters) {

        Map<Integer, Map<Integer, Integer>> laneToTransporterQuotes = new HashMap<>();

        for (Transporter transporter : transporters) {
            for (LaneQuote quote : transporter.getLaneQuotes()) {
                laneToTransporterQuotes
                        .computeIfAbsent(quote.getLaneId(), k -> new HashMap<>())
                        .put(transporter.getId(), quote.getQuote());
            }
        }


        for (Lane lane : lanes) {
            if (!laneToTransporterQuotes.containsKey(lane.getId()) ||
                    laneToTransporterQuotes.get(lane.getId()).isEmpty()) {
                throw new RuntimeException("Lane " + lane.getId() + " has no transporter quotes");
            }
        }


        List<Integer> transporterIds = transporters.stream()
                .map(Transporter::getId)
                .collect(Collectors.toList());

        OptimizationResult bestResult = null;


        for (int numTransporters = maxTransporters; numTransporters >= 1; numTransporters--) {
            OptimizationResult result = findBestForNTransporters(
                    numTransporters,
                    transporterIds,
                    laneToTransporterQuotes
            );

            if (result != null) {
                if (bestResult == null ||
                        result.getSelectedTransporters().size() > bestResult.getSelectedTransporters().size() ||
                        (result.getSelectedTransporters().size() == bestResult.getSelectedTransporters().size() &&
                                result.getTotalCost() < bestResult.getTotalCost())) {
                    bestResult = result;
                }


                if (result.getSelectedTransporters().size() == maxTransporters) {
                    break;
                }
            }
        }

        if (bestResult == null) {
            throw new RuntimeException("No valid assignment found");
        }

        return bestResult;
    }

    private OptimizationResult findBestForNTransporters(
            int n,
            List<Integer> transporterIds,
            Map<Integer, Map<Integer, Integer>> laneToTransporterQuotes) {

        OptimizationResult bestResult = null;


        List<List<Integer>> combinations = generateCombinations(transporterIds, n);

        for (List<Integer> transporterCombo : combinations) {

            OptimizationResult result = assignLanesWithTransporters(
                    transporterCombo,
                    laneToTransporterQuotes
            );

            if (result != null) {
                if (bestResult == null || result.getTotalCost() < bestResult.getTotalCost()) {
                    bestResult = result;
                }
            }
        }

        return bestResult;
    }

    private OptimizationResult assignLanesWithTransporters(
            List<Integer> selectedTransporterIds,
            Map<Integer, Map<Integer, Integer>> laneToTransporterQuotes) {

        List<LaneAssignment> assignments = new ArrayList<>();
        int totalCost = 0;

        for (Lane lane : lanes) {
            Map<Integer, Integer> availableQuotes = laneToTransporterQuotes.get(lane.getId());

            Integer bestTransporter = null;
            Integer bestQuote = null;

            for (Integer transporterId : selectedTransporterIds) {
                if (availableQuotes.containsKey(transporterId)) {
                    int quote = availableQuotes.get(transporterId);
                    if (bestQuote == null || quote < bestQuote) {
                        bestQuote = quote;
                        bestTransporter = transporterId;
                    }
                }
            }

            if (bestTransporter == null) {

                return null;
            }

            assignments.add(new LaneAssignment(lane.getId(), bestTransporter));
            totalCost += bestQuote;
        }

        OptimizationResult result = new OptimizationResult();

        result.setTotalCost(totalCost);
        result.setAssignments(assignments) ;
        result.setSelectedTransporters(selectedTransporterIds);
        Collections.sort(result.getSelectedTransporters());

        return result;
    }

    private List<List<Integer>> generateCombinations(List<Integer> items, int k) {
        List<List<Integer>> result = new ArrayList<>();
        generateCombinationsHelper(items, k, 0, new ArrayList<>(), result);
        return result;
    }

    private void generateCombinationsHelper(
            List<Integer> items,
            int k,
            int start,
            List<Integer> current,
            List<List<Integer>> result) {

        if (current.size() == k) {
            result.add(new ArrayList<>(current));
            return;
        }

        for (int i = start; i < items.size(); i++) {
            current.add(items.get(i));
            generateCombinationsHelper(items, k, i + 1, current, result);
            current.remove(current.size() - 1);
        }
    }


}
