import java.io.File;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.Scanner;

/**
 * This java application will use File, Scanner, and NumberFormat classes. This program processes weekly sales data from
 * a text file, calculates total weekly sales, average daily sales,
 * overall monthly sales statistics, and determines the weeks with
 * the highest and lowest sales amounts.
 *
 * @author Amelia Durand, adurandamador@student.sdccd.edu
 * @since 5/10/2026, (Amelia Durand, v1.2)
 * @version v1.2
 */
public class SalesAnalysis
{
    /** Constant for number of weeks in a month */
    public static final int WEEKS_IN_MONTH = 4;

    /** Array to store weekly totals */
    private double[] weeklyTotal;

    /** Tracks current line number */
    private int lineNumber;

    /** Stores input file name */
    private String inputFile;

    /**
     * Constructor accepts the input file name.
     * 
     * @param fileName The name/path of the input file
     */
    public SalesAnalysis(String fileName)
    {
        inputFile = fileName;
        weeklyTotal = new double[WEEKS_IN_MONTH];
        lineNumber = 0;
    }

    /**
     * Reads and processes the sales file.
     * 
     * @throws IOException If file cannot be opened
     */
    public void processFile() throws IOException
    {
        File file = new File(inputFile);

        Scanner input = new Scanner(file);

        while (input.hasNextLine())
        {
            String line = input.nextLine();

            String[] salesArray = line.split(",");

            setArrayElement(salesArray);
        }

        input.close();
    }

    /**
     * Helper method that totals one week of sales
     * and stores the value in the weeklyTotal array.
     * 
     * @param inArray Array containing daily sales values
     */
    private void setArrayElement(String[] inArray)
    {
        double total = 0;

        for (String sales : inArray)
        {
            total += Double.parseDouble(sales);
        }

        weeklyTotal[lineNumber] = total;

        lineNumber++;
    }

    /**
     * Displays weekly and monthly sales statistics.
     */
    public void writeOutput()
    {
        NumberFormat currency = NumberFormat.getCurrencyInstance();

        double totalSales = 0;

        double min = weeklyTotal[0];
        double max = weeklyTotal[0];

        int minWeek = 0;
        int maxWeek = 0;

        for (int i = 0; i < weeklyTotal.length; i++)
        {
            double weeklySales = weeklyTotal[i];

            double avgDailySales = weeklySales / 7;

            totalSales += weeklySales;

            if (weeklySales < min)
            {
                min = weeklySales;
                minWeek = i;
            }

            if (weeklySales > max)
            {
                max = weeklySales;
                maxWeek = i;
            }

            System.out.println("Week" + (i + 1) + " Info");

            System.out.println("Total Sales: "
                    + currency.format(weeklySales));

            System.out.println("Avg Daily Sales for Week: "
                    + currency.format(avgDailySales));

            System.out.println();
        }

        double avgWeeklySales =
                totalSales / WEEKS_IN_MONTH;

        System.out.println("Total Sales for all Weeks: "
                + currency.format(totalSales));

        System.out.println("Avg Weekly Sales: "
                + currency.format(avgWeeklySales));

        System.out.println("Week" + (maxWeek + 1)
                + " had the highest amount of sales");

        System.out.println("Week" + (minWeek + 1)
                + " had the lowest amount of sales");
    }
}