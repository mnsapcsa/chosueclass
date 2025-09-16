import java.util.Scanner;


//part2


        public class CoffeeRegister {
            public static void main(String[] args) {
                Scanner scanner = new Scanner(System.in);

                System.out.println("LatteCount:");
                int latteCount = scanner.nextInt();
                System.out.println("LattePrice:");

                int lattePrice = scanner.nextInt();
                System.out.println("tip:");

                int tip = scanner.nextInt();

                double total = latteCount * lattePrice + tip;

                System.out.println("Total: $" + total);


                //part4

                System.out.println("\n --- Experiment 1: Integer Division ---");
                System.out.print("How many coolies?");
                double cookies = scanner.nextInt();
                System.out.print("How many kids?");
                int kids = scanner.nextInt();

                double cookiesPerKid = cookies / kids;
                System.out.println("Each kid gets:" + cookiesPerKid + " cookies");

                // experiment 2

                System.out.println("\n --- Experiment 2: Bonus Points ---");
                int loyaltyPoints = 10;

                System.out.println("Points: " + loyaltyPoints);

                loyaltyPoints *= 2;
                System.out.println("After promo:" + loyaltyPoints);


//part 5

                double itemPrice = 3.99;
                int quantity = 2;
                double subtotal = itemPrice * quantity;

                int roundedPrice = (int) subtotal;
                System.out.println("Rounded total:" + roundedPrice);

                // part 6
                System.out.println("\n --- Part 6: Type Conversion ---");
                int x = 5;
                double y = x;
                System.out.println("Assign int to double: int 5 → double " + y + " (automatic widening, no warning)");

                double a = 5.9;
                int b = (int) a;
                System.out.println("Assign double to int: double 5.9 → int " + b + " (fraction lost, explicit cast required)");


//bonus

                //boolean isMember = true;
                double finalTotal = total;
                finalTotal *= 0.9;
                System.out.println("Final (with discount): $" + finalTotal);
            }


        }


        /*
        Part 6

        1.When I store a double in an int, the decimal part is cut off,
        so I lose precision.
        2. 5/2 gives because Java does integer division and drops the remainder. To get 2.5, one number has to be a double.
         3.Explicit casting is used when data might be lost (like double to int). Automatic casting happens when going from smaller to larger types (like int to double).
        4.++x vs x++ can cause bugs in loops or counters, like starting at 0 instead of 1 and messing up indexing.
        5.I was surprised that Java cuts off decimals without warning and that integer division just throws away the remainder.
        */
    }
}

