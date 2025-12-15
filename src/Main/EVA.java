package Main;
import Utilty.*;
import Exceptions.*;
import java.util.*;
public class EVA {
	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		   String filePath = "input.csv";
	        Validator validator = row -> row.length == 5;

	        ResultProcessor processor = new ResultProcessor(validator) {};

	        List<BoothResult> booths = null;
	        List<ConstituencySummary> summary = null;

	        while (true) {
	            System.out.println("===== Election Aggregator Menu =====");
	            System.out.println("1. Load CSV File");
	            System.out.println("2. Aggregate Constituency Results");
	            System.out.println("3. Display Summary");
	            System.out.println("4. Exit");
	            System.out.print("Enter your choice: ");

	            int choice = sc.nextInt();

	            switch (choice) {
	            case 1:
	                try {
	                 	System.out.println(filePath);
	                 	booths = processor.loadData(filePath);
	                    System.out.println("CSV Loaded successfully!");
	                } catch (MalformedVoteRowException e) {
	                    System.out.println("Malformed row: " + e.getMessage());
	                } catch (DuplicateBoothEntryException e) {
	                    System.out.println("Duplicate entry: " + e.getMessage());
	                }
	                break;
                case 2:
                    if (booths == null) {
                        System.out.println("Please load CSV first!");
                    } else {
                        summary = processor.aggregate(booths);
                        System.out.println("Aggregation Completed!");
                    }
                    break;

                case 3:
                	 if (summary == null) {
                	        System.out.println("Please aggregate results first!");
                	    } else {
                	        processor.display(summary);  // FIXED
                	    }
                	    break;
                case 4:
                    System.out.println("Exiting... Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

	            }


	        }

