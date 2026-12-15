import java.util.Scanner;

public class RentalDemo 
{

    public static void main(String[] args) 
    {
        Scanner input = new Scanner(System.in);

        Rental first = new Rental();
        Rental second = new Rental();
        Rental third = new Rental();

        getRentalData(input, first, 1);
        getRentalData(input, second, 2);
        getRentalData(input, third, 3);

        System.out.println();
        displayRental(first);
        displayRental(second);
        displayRental(third);

        System.out.println();
        compareRentals(first, second);
        compareRentals(first, third);
        compareRentals(second, third);

        input.close();
    }

    public static void getRentalData(Scanner input, Rental rental, int number) 
    {
        System.out.print("Enter contract number for rental " + number + " >> ");
        rental.setContractNumber(input.nextLine());
        System.out.print("Enter rental time in minutes for rental " + number + " >> ");
        rental.setHoursAndMinutes(Integer.parseInt(input.nextLine().trim()));
    }

    public static void displayRental(Rental rental) 
    {
        System.out.println("Contract number " + rental.getContractNumber()
                + ", time: " + rental.getHours() + " hours and "
                + rental.getExtraMinutes() + " minutes"
                + ", price: $" + rental.getPrice());
    }

    public static int totalMinutes(Rental rental) 
    {
        return rental.getHours() * Rental.MINUTES_IN_HOUR + rental.getExtraMinutes();
    }

    public static Rental getLongerRental(Rental one, Rental two) 
    {
        if (totalMinutes(one) >= totalMinutes(two)) {
            return one;
        } else {
            return two;
        }
    }

    public static void compareRentals(Rental one, Rental two) 
    {
        Rental longer = getLongerRental(one, two);
        System.out.println("Contract " + one.getContractNumber() + ": "
                + one.getHours() + " hours and " + one.getExtraMinutes() + " minutes");
        System.out.println("Contract " + two.getContractNumber() + ": "
                + two.getHours() + " hours and " + two.getExtraMinutes() + " minutes");
        System.out.println("The longer rental is contract " + longer.getContractNumber());
        System.out.println();
    }
}