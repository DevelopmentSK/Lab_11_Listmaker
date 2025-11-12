import java.util.Scanner;

public class SafeInput
{
    public static String getNonZeroLenString(Scanner pipe, String prompt)
    {
        String retString = "";
        do
        {
            System.out.print("\n" + prompt + ": ");
            retString = pipe.nextLine();
        } while (retString.length() == 0);

        return retString;
    }

    public static int getInt(Scanner pipe, String prompt)
    {
        int value = 0;
        boolean gotIt = false;
        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextInt())
            {
                value = pipe.nextInt();
                pipe.nextLine();
                gotIt = true;
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("You entered \"" + trash + "\" which is not an integer. Try again.");
            }
        } while (!gotIt);

        return value;
    }

    public static double getDouble(Scanner pipe, String prompt)
    {
        double value = 0.0;
        boolean gotIt = false;
        do
        {
            System.out.print("\n" + prompt + ": ");
            if (pipe.hasNextDouble())
            {
                value = pipe.nextDouble();
                pipe.nextLine();
                gotIt = true;
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("You entered \"" + trash + "\" which is not a number. Try again.");
            }
        } while (!gotIt);

        return value;
    }

    public static int getRangedInt(Scanner pipe, String prompt, int low, int high)
    {
        int value = 0;
        boolean gotIt = false;
        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextInt())
            {
                value = pipe.nextInt();
                pipe.nextLine();
                if (value >= low && value <= high)
                {
                    gotIt = true;
                }
                else
                {
                    System.out.println("Value out of range. Enter an integer between " + low + " and " + high + ".");
                }
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("You entered \"" + trash + "\" which is not an integer. Try again.");
            }
        } while (!gotIt);

        return value;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high)
    {
        double value = 0.0;
        boolean gotIt = false;
        do
        {
            System.out.print("\n" + prompt + " [" + low + " - " + high + "]: ");
            if (pipe.hasNextDouble())
            {
                value = pipe.nextDouble();
                pipe.nextLine();
                if (value >= low && value <= high)
                {
                    gotIt = true;
                }
                else
                {
                    System.out.println("Value out of range. Enter a value between " + low + " and " + high + ".");
                }
            }
            else
            {
                String trash = pipe.nextLine();
                System.out.println("You entered \"" + trash + "\" which is not a number. Try again.");
            }
        } while (!gotIt);

        return value;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt)
    {
        boolean ret = false;
        boolean gotIt = false;
        do
        {
            System.out.print("\n" + prompt + " [Y/N]: ");
            String s = pipe.nextLine();
            if (s.length() > 0)
            {
                char c = s.trim().charAt(0);
                if (c == 'Y' || c == 'y')
                {
                    ret = true;
                    gotIt = true;
                }
                else if (c == 'N' || c == 'n')
                {
                    ret = false;
                    gotIt = true;
                }
                else
                {
                    System.out.println("Please enter Y or N.");
                }
            }
            else
            {
                System.out.println("No input detected. Please enter Y or N.");
            }
        } while (!gotIt);

        return ret;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regEx)
    {
        String input = "";
        boolean gotIt = false;
        do
        {
            System.out.print("\n" + prompt + ": ");
            input = pipe.nextLine();
            if (input.matches(regEx))
            {
                gotIt = true;
            }
            else
            {
                System.out.println("Input does not match required pattern. Try again.");
            }
        } while (!gotIt);

        return input;
    }

    public static void prettyHeader(String msg)
    {
        final int width = 60;
        for (int i = 0; i < width; i++)
            System.out.print('*');
        System.out.println();

        String threeStars = "***";
        int innerWidth = width - (threeStars.length() * 2);
        int msgLen = msg.length();
        int leftPadding = (innerWidth - msgLen) / 2;
        int rightPadding = innerWidth - msgLen - leftPadding;

        System.out.print(threeStars);
        for (int i = 0; i < leftPadding; i++) System.out.print(' ');
        System.out.print(msg);
        for (int i = 0; i < rightPadding; i++) System.out.print(' ');
        System.out.print(threeStars);
        System.out.println();

        for (int i = 0; i < width; i++)
            System.out.print('*');
        System.out.println();
    }
}
