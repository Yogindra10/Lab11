import java.util.ArrayList;
import java.util.Scanner;
import java.util.Arrays;

public class ListMaker {
    public static ArrayList<String> list = new ArrayList<>();

    static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        boolean cont = true;
        String choice;

        list.addAll(Arrays.asList("Rook", "Bishop", "Queen", "King", "Knight", "Pawn", "Gotham", "Sack", "Magnus", "Hikaru"));

        System.out.println("Current List");

        printList();
        while (cont) {
            System.out.println("\nChoose an option:");
            System.out.println("A - Add item to list");
            System.out.println("D - Delete item from list");
            System.out.println("P - Print list");
            System.out.println("Q - Quit");

            //Input
            choice = InputHelper.getRegExString(scan, "Enter menu choice:", "[AaDdPpQq]");

            //Check
            if (choice.equalsIgnoreCase("A")) {
                addValue(scan);
            } else if (choice.equalsIgnoreCase("D")) {
                deleteValue(scan);
            } else if (choice.equalsIgnoreCase("P")) {
                printList();
            } else if (choice.equalsIgnoreCase("Q")) {
                if (confirmExit(scan)) {
                    cont = false;
                }
            }
        }
    }

    public static void  addValue (Scanner scan){
        String value = InputHelper.getNonZeroLenString(scan,"Enter a String value to add");
        list.add(value);
    }

    public static void deleteValue(Scanner scan) {
        int index = InputHelper.getRangedInt(scan, "Input index of value to remove;", 0, list.size());
        list.remove(index);
    }

    public static void printList() {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i + " - " + list.get(i));
        }
    }

    public static boolean confirmExit(Scanner scan) {
        String answer = InputHelper.getRegExString(scan, "Do you want to quit [Y/N] ", "[YyNn]");
        return answer.equalsIgnoreCase("Y");
    }
}