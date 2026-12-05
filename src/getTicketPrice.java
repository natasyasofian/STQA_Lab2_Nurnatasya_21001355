
public class getTicketPrice {

    // Method under test
    public String getTicketPrice(int age, boolean isStudent) {

        if (age < 0) {
            return "Invalid age";
        } else if (age < 5) {
            return "Free";
        } else if (isStudent) {
            return "$8 (student)";
        } else if (age >= 60) {
            return "$6 (senior)";
        } else {
            return "$12 (regular)";
        }
    }

    // Main method to test the program
    public static void main(String[] args) {

        getTicketPrice ticket = new getTicketPrice();

        System.out.println("STQA LAB 3 - WHITE-BOX TESTING");
        System.out.println("--------------------------------");

        System.out.println("TC01: " +
            ticket.getTicketPrice(-1, false));

        System.out.println("TC02: " +
            ticket.getTicketPrice(3, false));

        System.out.println("TC03: " +
            ticket.getTicketPrice(20, true));

        System.out.println("TC04: " +
            ticket.getTicketPrice(30, false));

        System.out.println("TC05: " +
            ticket.getTicketPrice(60, false));
    }
}

