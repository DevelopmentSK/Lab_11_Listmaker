import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker
{
    private static ArrayList<String> list = new ArrayList<>();
    private static Scanner pipe = new Scanner(System.in);

    public static void main(String[] args)
    {
        boolean quit = false;

        do
        {
            displayMenuAndList();

            String choice = SafeInput.getRegExString(pipe,
                    "Choose an option (A=Add, D=Delete, I=Insert, P=Print, Q=Quit)",
                    "[AaDdIiPpQq]");
            char cmd = Character.toUpperCase(choice.charAt(0));

            switch (cmd)
            {
                case 'A':
                    doAdd();
                    break;
                case 'D':
                    doDelete();
                    break;
                case 'I':
                    doInsert();
                    break;
                case 'P':
                    doPrint();
                    break;
                case 'Q':
                    if (SafeInput.getYNConfirm(pipe, "Are you sure you want to quit?"))
                    {
                        quit = true;
                    }
                    break;
            }

        } while (!quit);

        System.out.println("\nExiting ListMaker. Goodbye!");
    }

    private static void displayMenuAndList()
    {
        System.out.println("\n+++++++++++++++++++++++++++");
        System.out.println("       CURRENT LIST");
        System.out.println("+++++++++++++++++++++++++++");
        if (list.isEmpty())
        {
            System.out.println("[List is empty]");
        }
        else
        {
            for (int i = 0; i < list.size(); i++)
            {
                System.out.printf("%2d. %s%n", i + 1, list.get(i));
            }
        }
        System.out.println("+++++++++++++++++++++++++++");
        System.out.println("Menu:");
        System.out.println("A - Add an item to the end of the list");
        System.out.println("D - Delete an item from the list");
        System.out.println("I - Insert an item into the list");
        System.out.println("P - Print the list");
        System.out.println("Q - Quit the program");
    }

    private static void doAdd()
    {
        String item = SafeInput.getNonZeroLenString(pipe, "Enter item to add");
        list.add(item);
        System.out.println("Added: \"" + item + "\"");
    }

    private static void doDelete()
    {
        if (list.isEmpty())
        {
            System.out.println("List is empty — nothing to delete.");
            return;
        }

        doPrint();

        int idx = SafeInput.getRangedInt(pipe, "Enter the item number to DELETE", 1, list.size());
        String removed = list.remove(idx - 1);
        System.out.println("Deleted: \"" + removed + "\"");
    }

    private static void doInsert()
    {
        if (list.isEmpty())
        {
            System.out.println("List is currently empty — insertion will add the first item.");
            String item = SafeInput.getNonZeroLenString(pipe, "Enter item to insert");
            list.add(item);
            System.out.println("Inserted as first item: \"" + item + "\"");
            return;
        }

        doPrint();

        int position = SafeInput.getRangedInt(pipe,
                "Enter the position number to INSERT at (1 will become the first item)",
                1, list.size() + 1);

        String item = SafeInput.getNonZeroLenString(pipe, "Enter item to insert");
        list.add(position - 1, item);
        System.out.println("Inserted: \"" + item + "\" at position " + position);
    }

    private static void doPrint()
    {
        System.out.println("\n+++++ LIST +++++");
        if (list.isEmpty())
        {
            System.out.println("[List is empty]");
        }
        else
        {
            for (int i = 0; i < list.size(); i++)
            {
                System.out.printf("%2d. %s%n", i + 1, list.get(i));
            }
        }
        System.out.println("+++++++++++++++++++++++++++");
    }
}
