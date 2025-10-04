import java.io.FileWriter;
import java.io.IOException;

public class StarsandBarsSolution {
    
	
	    public static void main(String[] args) {
	        int count = 0;
	        StringBuilder sb = new StringBuilder();

	        // x, y, z must be >= -3 and x + y + z = 10
	        for (int x = -3; x <= 16; x++) {
	            for (int y = -3; y <= 16; y++) {
	                for (int z = -3; z <= 16; z++) {
	                    if (x + y + z == 10 && x >= -3 && y >= -3 && z >= -3) {
	                        sb.append(x).append(",").append(y).append(",").append(z).append("\n");
	                        count++;
	                    }
	                }
	            }
	        }

	        // Print number of solutions
	        System.out.println("Number of integer solutions: " + count);

	        // Write to CSV file
	        try {
	            FileWriter writer = new FileWriter("solutions.csv");
	            writer.write(sb.toString());
	            writer.close();
	            System.out.println("Solutions saved to solutions.csv");
	        } catch (IOException e) {
	            System.out.println("An error occurred while writing the file.");
	            e.printStackTrace();
	        }
	    }
	}

    


