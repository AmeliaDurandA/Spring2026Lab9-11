import java.io.File;
import java.io.IOException;
import java.util.Scanner;

/**
 * I will be using Scanner and File classes in this java application.
 * This driver program prompts the user for the location of the
 * SalesData.txt file, verifies that the file exists, and then calls
 * the SalesAnalysis methods to process and display the sales data.
 *
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 5/10/2026, (Amelia Durand, v1.0)
 * @version v1.0
 */
public class SalesAnalysisDemo
{
    /**
     * Main method.
     * 
     * @param args Command line arguments
     * @throws IOException If file cannot be processed
     */
    public static void main(String[] args)
            throws IOException
    {
        Scanner keyboard = new Scanner(System.in);

        String fileName;

        File file;

        do
        {
            System.out.print(
                "Enter the path to the SalesData.txt file: ");

            fileName = keyboard.nextLine();

            file = new File(fileName);

            if (!file.exists())
            {
                System.out.println(
                    "File does not exist. Try again.");
            }

        } while (!file.exists());

        SalesAnalysis sales =
                new SalesAnalysis(fileName);

        sales.processFile();

        sales.writeOutput();

        keyboard.close();
    }
}