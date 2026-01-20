package menu;

import model.*;
import exception.InvalidInputException;

import java.util.ArrayList;
import java.util.Scanner;

public class MenuManager implements Menu {

    private ArrayList<Product> products = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    @Override
    public void displayMenu() {
        System.out.println("\n--- CLOTHING SHOP ---");
        System.out.println("1. Add Shirt");
        System.out.println("2. Add Pants");
        System.out.println("3. View Products");
        System.out.println("0. Exit");
    }

    @Override
    public void run() {
        boolean running = true;

        while (running) {
            displayMenu();
            try {
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1 -> addShirt();
                    case 2 -> addPants();
                    case 3 -> viewProducts();
                    case 0 -> running = false;
                    default -> throw new InvalidInputException("Invalid menu option");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number");
            } catch (IllegalArgumentException | InvalidInputException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void addShirt() {
        System.out.print("ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Price: ");
        double price = Double.parseDouble(scanner.nextLine());

        System.out.print("Size: ");
        String size = scanner.nextLine();

        products.add(new Shirt(id, name, price, size));
        System.out.println("Shirt added!");
    }

    private void addPants() {
        System.out.print("ID: ");
        int id = Integer.parseInt(scanner.nextLine());

        System.out.print("Name: ");
        String name = scanner.nextLine();

        System.out.print("Price: ");
        double price = Double.parseDouble(scanner.nextLine());

        System.out.print("Length: ");
        int length = Integer.parseInt(scanner.nextLine());

        products.add(new Pants(id, name, price, length));
        System.out.println("Pants added!");
    }

    private void viewProducts() {
        for (Product p : products) {
            p.displayInfo();
        }
    }
}

