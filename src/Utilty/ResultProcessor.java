package Utilty;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;

import Exceptions.DuplicateBoothEntryException;
import Exceptions.MalformedVoteRowException;

public abstract class ResultProcessor extends AbstractProcessor {

    public ResultProcessor(Validator validator) {
        super(validator);
    }

    // ----------------------------------------------------
    // 1. LOAD CSV DATA
    // ----------------------------------------------------
    @Override
    public List<BoothResult> loadData(String filePath)
            throws MalformedVoteRowException, DuplicateBoothEntryException {

        List<BoothResult> results = new ArrayList<>();
        Set<String> duplicateCheck = new HashSet<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String line;
            br.readLine(); // Skip header

            while ((line = br.readLine()) != null) {

                String[] parts = line.split(",");

                if (!validator.isValidRow(parts)) {
                    throw new MalformedVoteRowException("Malformed CSV row: " + line);
                }

                String booth = parts[0].trim();
                String party = parts[2].trim();
                String key = booth + "-" + party;

                if (duplicateCheck.contains(key)) {
                    throw new DuplicateBoothEntryException("Duplicate booth entry: " + key);
                }

                duplicateCheck.add(key);

                BoothResult brObj = new BoothResult(
                        booth,
                        parts[1].trim(),
                        party,
                        Integer.parseInt(parts[3].trim()),
                        Integer.parseInt(parts[4].trim())
                );

                results.add(brObj);
            }

        } catch (MalformedVoteRowException | DuplicateBoothEntryException e) {
            throw e;
        } catch (Exception e) {
            throw new MalformedVoteRowException("File error: " + e.getMessage());
        }

        return results;
    }

    // ----------------------------------------------------
    // 2. AGGREGATION (Party Votes, Winner, Margin)
    // ----------------------------------------------------
    @Override
    public List<ConstituencySummary> aggregate(List<BoothResult> booths) {

        Map<String, Map<String, Integer>> constituencyMap = new HashMap<>();
        Map<String, Integer> registeredMap = new HashMap<>();

        for (BoothResult b : booths) {

            constituencyMap.putIfAbsent(b.getConstituency(), new HashMap<>());
            registeredMap.putIfAbsent(b.getConstituency(), 0);

            // party votes
            Map<String, Integer> partyVotes = constituencyMap.get(b.getConstituency());
            partyVotes.put(b.getParty(), partyVotes.getOrDefault(b.getParty(), 0) + b.getVotes());

            // registered voters
            registeredMap.put(b.getConstituency(),
                    registeredMap.get(b.getConstituency()) + b.getRegistered());
        }

        List<ConstituencySummary> list = new ArrayList<>();

        for (String c : constituencyMap.keySet()) {
            Map<String, Integer> partyVotes = constituencyMap.get(c);

            int totalVotes = partyVotes.values().stream().mapToInt(i -> i).sum();
            int totalReg = registeredMap.get(c);

            list.add(new ConstituencySummary(c, partyVotes, totalVotes, totalReg));
        }

        return list;
    }

    // ----------------------------------------------------
    // 3. DISPLAY OUTPUT
    // ----------------------------------------------------
    @Override
    public void display(List<ConstituencySummary> list) {
        System.out.println("---- Constituency Summary ----");

        for (ConstituencySummary cs : list) {
            cs.display();  // Use its own display (shows winner)
        }
    }
}
