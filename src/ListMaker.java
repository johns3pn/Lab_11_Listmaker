import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        ArrayList<String> list = new ArrayList<>();

        String menuChoice;
        boolean done = false;

        do
        {
            displayList(list);
            displayMenu();

            menuChoice = SafeInput.getRegExString(
                    in,
                    "Enter your menu choice",
                    "[AaDdIiPpQq]"
            );

            menuChoice = menuChoice.toUpperCase();

            switch (menuChoice)
            {
                case "A":
                    addItem(in, list);
                    break;

                case "D":
                    deleteItem(in, list);
                    break;

                case "I":
                    insertItem(in, list);
                    break;

                case "P":
                    printList(list);
                    break;

                case "Q":
                    done = quitProgram(in);
                    break;
            }

        } while (!done);

        System.out.println("\nThank you for using ListMaker!");
        in.close();
    }

    private static void displayMenu()
    {
        System.out.println("\n=================================");
        System.out.println("          LIST MAKER MENU");
        System.out.println("=================================");
        System.out.println("A - Add an item");
        System.out.println("D - Delete an item");
        System.out.println("I - Insert an item");
        System.out.println("P - Print the list");
        System.out.println("Q - Quit the program");
        System.out.println("=================================");
    }

    private static void displayList(ArrayList<String> list)
    {
        System.out.println("\n=================================");
        System.out.println("           CURRENT LIST");
        System.out.println("=================================");

        if (list.isEmpty())
        {
            System.out.println("The list is currently empty.");
        }
        else
        {
            for (int i = 0; i < list.size(); i++)
            {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }

        System.out.println("=================================");
    }

    private static void addItem(Scanner in, ArrayList<String> list)
    {
        String item = SafeInput.getNonZeroLenString(
                in,
                "Enter the item you want to add"
        );

        list.add(item);

        System.out.println("\"" + item + "\" was added to the end of the list.");
    }

    private static void deleteItem(Scanner in, ArrayList<String> list)
    {
        if (list.isEmpty())
        {
            System.out.println("The list is empty. There is nothing to delete.");
            return;
        }

        displayList(list);

        int itemNumber = SafeInput.getRangedInt(
                in,
                "Enter the number of the item you want to delete",
                1,
                list.size()
        );

        String deletedItem = list.remove(itemNumber - 1);

        System.out.println("\"" + deletedItem + "\" was deleted from the list.");
    }

    private static void insertItem(Scanner in, ArrayList<String> list)
    {
        String item = SafeInput.getNonZeroLenString(
                in,
                "Enter the item you want to insert"
        );

        int location = SafeInput.getRangedInt(
                in,
                "Enter the position where you want to insert the item",
                1,
                list.size() + 1
        );

        list.add(location - 1, item);

        System.out.println(
                "\"" + item + "\" was inserted at position " + location + "."
        );
    }

    private static void printList(ArrayList<String> list)
    {
        System.out.println("\nYou selected Print.");

        displayList(list);
    }

    private static boolean quitProgram(Scanner in)
    {
        return SafeInput.getYNConfirm(
                in,
                "Are you sure you want to quit"
        );
    }
}

