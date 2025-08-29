package series1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;
import java.util.regex.Pattern;

// SeriesModel class definition
class SeriesModel {
    public String SeriesId;
    public String SeriesName;
    public String SeriesAge;
    public String SeriesNumberOfEpisodes;
}

// Main application class
public class Series {
    private static ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        displayMainMenu();
    }

    private static void displayMainMenu() {
        System.out.println("LATEST SERIES - 2025");
        System.out.println("*******************************");
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        
        String input = scanner.nextLine();
        if (input.equals("1")) {
            showMenu();
        } else {
            ExitSeriesApplication();
        }
    }

    private static void showMenu() {
        while (true) {
            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series.");
            System.out.println("(2) Search for a series.");
            System.out.println("(3) Update series");
            System.out.println("(4) Delete a series.");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application.");
            System.out.print("Enter your choice: ");
            
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    CaptureSeries();
                    break;
                case "2":
                    SearchSeries();
                    break;
                case "3":
                    UpdateSeries();
                    break;
                case "4":
                    DeleteSeries();
                    break;
                case "5":
                    SeriesReport();
                    break;
                case "6":
                    ExitSeriesApplication();
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }

    public static void CaptureSeries() {
        SeriesModel newSeries = new SeriesModel();
        
        System.out.print("Enter the series id: ");
        newSeries.SeriesId = scanner.nextLine();
        
        System.out.print("Enter the series name: ");
        newSeries.SeriesName = scanner.nextLine();
        
        newSeries.SeriesAge = validateAgeRestriction();
        
        System.out.print("Enter the number of episodes: ");
        newSeries.SeriesNumberOfEpisodes = scanner.nextLine();
        
        seriesList.add(newSeries);
        System.out.println("Series details have been successfully saved!");
        returnToMenu();
    }

    private static String validateAgeRestriction() {
        while (true) {
            System.out.print("Enter the series age restriction: ");
            String age = scanner.nextLine();
            
            if (!Pattern.matches("\\d+", age)) {
                System.out.println("You have entered an incorrect series age!!! Please re-enter the series age >>");
                continue;
            }
            
            int ageValue = Integer.parseInt(age);
            if (ageValue < 2 || ageValue > 18) {
                System.out.println("You have entered an incorrect series age!!! Please re-enter the series age >>");
                continue;
            }
            
            return age;
        }
    }

    public static void SearchSeries() {
        System.out.print("Enter the series id to search: ");
        String searchId = scanner.nextLine();
        
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(searchId)) {
                System.out.println("-----------------------------------");
                System.out.println("SERIES ID: " + series.SeriesId);
                System.out.println("SERIES NAME: " + series.SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + series.SeriesAge);
                System.out.println("SERIES NUMBER OF EPISODES: " + series.SeriesNumberOfEpisodes);
                System.out.println("-----------------------------------");
                returnToMenu();
                return;
            }
        }
        
        System.out.println("-----------------------------------");
        System.out.println("Series with Series Id: " + searchId + " was not found!");
        System.out.println("-----------------------------------");
        returnToMenu();
    }

    public static void UpdateSeries() {
        System.out.print("Enter the series id to update: ");
        String updateId = scanner.nextLine();
        
        for (SeriesModel series : seriesList) {
            if (series.SeriesId.equals(updateId)) {
                System.out.print("Enter the series name: ");
                series.SeriesName = scanner.nextLine();
                
                series.SeriesAge = validateAgeRestriction();
                
                System.out.print("Enter the number of episodes: ");
                series.SeriesNumberOfEpisodes = scanner.nextLine();
                
                System.out.println("Series updated successfully!");
                returnToMenu();
                return;
            }
        }
        
        System.out.println("Series not found!");
        returnToMenu();
    }

    public static void DeleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String deleteId = scanner.nextLine();
        
        Iterator<SeriesModel> iterator = seriesList.iterator();
        while (iterator.hasNext()) {
            SeriesModel series = iterator.next();
            if (series.SeriesId.equals(deleteId)) {
                System.out.print("Are you sure you want to delete series " + deleteId + " from the system? Yes (y) to delete: ");
                String confirmation = scanner.nextLine();
                
                if (confirmation.equalsIgnoreCase("y")) {
                    iterator.remove();
                    System.out.println("----------------------------------------------");
                    System.out.println("Series with Series Id: " + deleteId + " WAS deleted!");
                    System.out.println("----------------------------------------------");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                returnToMenu();
                return;
            }
        }
        
        System.out.println("Series not found!");
        returnToMenu();
    }

    public static void SeriesReport() {
        System.out.println("\nSeries Report - 2025");
        System.out.println("====================");
        
        for (int i = 0; i < seriesList.size(); i++) {
            SeriesModel series = seriesList.get(i);
            System.out.println("Series " + (i + 1));
            System.out.println("-------------------------------------------------");
            System.out.println("SERIES ID: " + series.SeriesId);
            System.out.println("SERIES NAME: " + series.SeriesName);
            System.out.println("SERIES AGE RESTRICTION: " + series.SeriesAge);
            System.out.println("NUMBER OF EPISODES: " + series.SeriesNumberOfEpisodes);
            System.out.println("-------------------------------------------------\n");
        }
        
        returnToMenu();
    }

    public static void ExitSeriesApplication() {
        System.out.println("Exiting application...");
        System.exit(0);
    }

    private static void returnToMenu() {
        System.out.print("Enter (1) to launch menu or any other key to exit: ");
        String input = scanner.nextLine();
        if (input.equals("1")) {
            showMenu();
        } else {
            ExitSeriesApplication();
        }
    }
}