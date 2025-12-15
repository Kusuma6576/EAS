package Utilty;
import java.util.Map;

public class ConstituencySummary {

    private String constituency;
    private Map<String, Integer> totalVotes;
    private int totalVoteCount;
    private int totalRegistered;

    public ConstituencySummary(String constituency,
                               Map<String, Integer> totalVotes,
                               int totalVoteCount,
                               int totalRegistered) {

        this.constituency = constituency;
        this.totalVotes = totalVotes;
        this.totalVoteCount = totalVoteCount;
        this.totalRegistered = totalRegistered;
    }

    public String getConstituency() {
        return constituency;
    }

    public Map<String, Integer> getTotalVotes() {
        return totalVotes;
    }

    public int getTotalVoteCount() {
        return totalVoteCount;
    }

    public int getTotalRegistered() {
        return totalRegistered;
    }

    
    public void display() {
        System.out.println("------ Constituency Summary ------");
        System.out.println("Constituency: " + constituency);

        for (Map.Entry<String, Integer> entry : totalVotes.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("Total Votes: " + totalVoteCount);
        System.out.println("Total Registered Voters: " + totalRegistered);

        System.out.println("----------------------------------");
    }
}
