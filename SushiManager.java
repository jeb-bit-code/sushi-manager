import java.util.*;
import java.io.*;


// This program simulates running a conveyor belt sushi restaurant. It can add sushi to the
// conveyor belt, marked when a customer eats sushi from the conveyor belt, calculates the total
// price of the sushi that's been eaten, views sushi on the belt, and view and pay the receipt
public class SushiManager {
    public static final String RED = "red";
    public static final String GREEN = "green";
    public static final String GOLD = "gold";
    public static final double RED_PRICE = 1.5;
    public static final double GREEN_PRICE = 3.0;
    public static final double GOLD_PRICE = 5.25;

    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        Queue<String> conveyorBelt = new LinkedList<>();
        Stack<String> platesEaten = new Stack<>();

        System.out.println("Welcome to the Cornbear's Sushi Restaurant Manager!");
        String choice = "";

        while(!choice.equalsIgnoreCase("Q")) {
            System.out.println("Menu: (A)dd sushi, (I)nsert sushi, (E)at sushi, (V)iew conveyor,"
                + " Print customer (R)eceipt, (P)ay for plates, (Q)uit? ");
            System.out.print("Enter your choice: ");
            choice = console.nextLine();
            String uppercaseChoice = choice.toUpperCase();

            if(!choice.equalsIgnoreCase("Q")) {
                if(!uppercaseChoice.equals("A") && !uppercaseChoice.equals("I") && 
                    !uppercaseChoice.equals("E") && !uppercaseChoice.equals("V")
                    && !uppercaseChoice.equals("R") && !uppercaseChoice.equals("P")) {
                System.out.println("Invalid choice: " + choice);
                System.out.println("Please try again");
                System.out.println();
                }
            } 

            if (uppercaseChoice.equals("A")) {
                addSushi(console, conveyorBelt);
            } else if (uppercaseChoice.equals("I")) {
                insertSushi(console, conveyorBelt);
            } else if (uppercaseChoice.equals("E")) {
                eatSushi(console, conveyorBelt, platesEaten);
            } else if (uppercaseChoice.equals("V")) {
                viewConveybelt(conveyorBelt);
            } else if (uppercaseChoice.equals("R")) {
                printReceipt(platesEaten);
            } else if (uppercaseChoice.equals("P")) {
                payForPlates(console, platesEaten);
            }
        }
        System.out.println();
    }

    // B: This method adds sushi to the conveyor belt
    // E: throws nothing
    // r: returns nothing
    // p: console: reads user input and conveyorBelt: a Queue<String> that contains the sushi 
        // on the conveyorbelt
    public static void addSushi(Scanner console, Queue<String> conveyorBelt) {
        System.out.print("Enter sushi plate: ");
        String sushiPlate = console.nextLine();
        conveyorBelt.add(sushiPlate);

        System.out.println("Successfully added " + sushiPlate);
        System.out.println();
    }

    // b: prompts the user for a new plate to add the conveyor, prompts for a target plate type,
        // and adds that new plate after the first color of that certain type
    // e: throws nothing 
    // r: returns nothing 
    // p: console: reads user input and conveyorBelt: a Queue<String> containing all of the sushi 
        // on the conveyor belt
    public static void insertSushi(Scanner console, Queue<String> conveyorBelt) {
        System.out.print("Enter sushi plate to insert: ");
        String insertedPlate = console.nextLine();
        System.out.print("Enter color to insert after: ");
        String colorPick = console.nextLine();

        int originalSize = conveyorBelt.size();
        boolean found = false;
        
        for(int i = 0; i < originalSize; i++) {
            String current = conveyorBelt.remove();
            if(!found && current.toLowerCase().startsWith(colorPick.toLowerCase())) {
                conveyorBelt.add(current);
                conveyorBelt.add(insertedPlate);
                found = true;
            } else {
                conveyorBelt.add(current);
            }
        }

        if(!found) {
            conveyorBelt.add(insertedPlate);
        }
        
        System.out.println("Successfully added " + insertedPlate + " after " + colorPick 
            + " plate");
        System.out.println();
    }

    // B: removes the sushi at the front of the conveyor
    // E: throws new IllegalStateException if the conveyorbelt queue is empty
    // r: returns nothing 
    // p: console: reads user input, conveyorBelt: a Queue<String> containing the sushi on the 
        // conveyor belt, and platesEaten: a Stack<String> containing all of the plates eaten
    public static void eatSushi(Scanner console, Queue<String> conveyorBelt, 
                                Stack<String> platesEaten) {
        if (conveyorBelt.isEmpty()) {
            throw new IllegalStateException("in the conveyorBelt method, the queue parameter" + 
                "must be non-empty"); 
        }

        String plateGrabbed = conveyorBelt.remove();
        System.out.println("Grabbing plate: " + plateGrabbed);
        platesEaten.add(plateGrabbed);
        System.out.println();
    }

    // b: prints all plates on the conveyor belt
    // e: throws nothing 
    // r: returns nothing
    // p: conveyorBelt: a Queue<String> that contains all of the sushi on the conveyor belt
    public static void viewConveybelt(Queue<String> conveyorBelt){
        int originalSize = conveyorBelt.size();

        if (conveyorBelt.isEmpty()) {
            System.out.println("No sushi available!");
        }
        
        for(int i = 0; i < originalSize; i++) {
            String current = conveyorBelt.remove();
            conveyorBelt.add(current);
            System.out.println("    " + current); 
        }
        System.out.println();
    }

    // b: prints the receipt along with the total price of all plates in the receipt
    // e: throws nothing
    // r: returns nothing 
    // p: platesEaten: a Stack<String> that contains all of the plates eaten
    public static void printReceipt(Stack<String> platesEaten){

        double sum = 0;
        if(!platesEaten.isEmpty()) {
            Stack<String> temp = new Stack<>();
            System.out.println("Current receipt:");
            while(!platesEaten.isEmpty()){
                String current = platesEaten.pop();
                System.out.println("    " + current);
                temp.add(current);

                current = current.toLowerCase();
                if(current.contains("red")) {
                    sum += RED_PRICE;
                } else if(current.contains("green")) {
                    sum += GREEN_PRICE;
                } else if(current.contains("gold")) {
                    sum += GOLD_PRICE;
                }
            }
            System.out.println("Total cost: $" + sum);
            System.out.println();

            int tempSize = temp.size();
            for(int i = 0; i < tempSize; i++) {
                platesEaten.add(temp.pop());
            }
        } else {
            System.out.println("All plates are paid for!");
            System.out.println();
        }
    }

    // b: prompts user if they want to pay off the top or bottom of receipt then pays off the 
        // number of plates they entered
    // e: throws IllegalArgumentException if number of plates entered is less than 0 and 
        // another IllegalArgumentException if the number of plates entered is less than the receipt
        // size
    // r: returns nothing 
    // p: console: reads user input, platesEaten: a Stack<String> that contains all plates eaten
    public static void payForPlates(Scanner console, Stack<String> platesEaten){
        System.out.print("Is customer paying from the (T)op or (B)ottom of receipt? ");
        String choice = console.nextLine();
        System.out.print("Enter number of plates to pay: ");
        String input = console.nextLine();
        int numPlates = Integer.parseInt(input);

        if (numPlates < 0) {
            throw new IllegalArgumentException("the number of plates entered must not" 
                + "be less than 0"); 
        }

        if (platesEaten.size() < numPlates) {
            throw new IllegalArgumentException("the number of plates entered must not" 
                + "be greater than the size of the receipt"); 
        }
        System.out.println();
        

        if(numPlates != 0 && choice.equalsIgnoreCase("T")) {
            int originalSize = platesEaten.size();
            for (int i = 0; i < numPlates; i++) {
                platesEaten.pop();
            }
        } else if(numPlates != 0 && choice.equalsIgnoreCase("B")) {
            Stack<String> temp = new Stack<>();
            int originalSize = platesEaten.size();

            for (int i = 0; i < originalSize; i++) {
                temp.add(platesEaten.pop());
            }

            for (int i = 0; i < numPlates; i++) {
                temp.pop();
            }

            int tempSize = temp.size();
            for (int i = 0; i < tempSize; i++){
                platesEaten.add(temp.pop());
            }
        }
    }
}