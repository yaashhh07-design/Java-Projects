import java.util.Scanner;

public class FruitShop
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        // Fruit Prices
        final double APPLE = 120;
        final double BANANA = 60;
        final double ORANGE = 100;
        final double MANGO = 150;
        final double GRAPES = 90;
        final double PINEAPPLE = 80;
        final double WATERMELON = 50;
        final double PAPAYA = 70;
        final double GUAVA = 90;
        final double POMEGRANATE = 180;
        final double STRAWBERRY = 250;
        final double KIWI = 40;
        final double DRAGONFRUIT = 220;
        final double PEAR = 140;
        final double MUSKMELON = 60;
        final double SAPOTA = 85;
        final double LITCHI = 160;
        final double CHERRY = 350;
        final double COCONUT = 45;
        final double SWEETLIME = 110;

        final double GST = 0.05;

        int fruitNo;
        double quantity;
        double price = 0;
        double amount;
        double total = 0;
        double gstAmount;
        double discount = 0;
        double finalAmount;

        String fruitName = "";
        char choice = 'Y';

        System.out.println("==============================================================");
        System.out.println("                    FRUIT MAX SHOP");
        System.out.println("              Fresh Fruits | Healthy Life");
        System.out.println("==============================================================");
        System.out.println("Address : 25, Market Road, Chennai");
        System.out.println("Phone   : +91-9876543210");
        System.out.println("GST No. : 33ABCDE1234F1Z5");
        System.out.println("==============================================================");

        System.out.print("Enter Customer Name : ");
        String customerName = sc.nextLine();

        System.out.print("Enter Mobile Number : ");
        String mobile = sc.nextLine();

        System.out.println("\n==============================================================");
        System.out.println("                      FRUIT MENU");
        System.out.println("==============================================================");
        System.out.println(" 1. Apple          Rs.120/kg");
        System.out.println(" 2. Banana         Rs.60/dozen");
        System.out.println(" 3. Orange         Rs.100/kg");
        System.out.println(" 4. Mango          Rs.150/kg");
        System.out.println(" 5. Grapes         Rs.90/kg");
        System.out.println(" 6. Pineapple      Rs.80/piece");
        System.out.println(" 7. Watermelon     Rs.50/piece");
        System.out.println(" 8. Papaya         Rs.70/piece");
        System.out.println(" 9. Guava          Rs.90/kg");
        System.out.println("10. Pomegranate    Rs.180/kg");
        System.out.println("11. Strawberry     Rs.250/kg");
        System.out.println("12. Kiwi           Rs.40/piece");
        System.out.println("13. Dragon Fruit   Rs.220/kg");
        System.out.println("14. Pear           Rs.140/kg");
        System.out.println("15. Muskmelon      Rs.60/piece");
        System.out.println("16. Sapota         Rs.85/kg");
        System.out.println("17. Litchi         Rs.160/kg");
        System.out.println("18. Cherry         Rs.350/kg");
        System.out.println("19. Coconut        Rs.45/piece");
        System.out.println("20. Sweet Lime     Rs.110/kg");
        System.out.println("==============================================================");

        while(choice=='Y' || choice=='y')
        {
            System.out.print("\nEnter Fruit Number : ");
            fruitNo = sc.nextInt();

            switch(fruitNo)
            {
                case 1:
                    fruitName="Apple";
                    price=APPLE;
                    break;

                case 2:
                    fruitName="Banana";
                    price=BANANA;
                    break;

                case 3:
                    fruitName="Orange";
                    price=ORANGE;
                    break;

                case 4:
                    fruitName="Mango";
                    price=MANGO;
                    break;

                case 5:
                    fruitName="Grapes";
                    price=GRAPES;
                    break;

                case 6:
                    fruitName="Pineapple";
                    price=PINEAPPLE;
                    break;

                case 7:
                    fruitName="Watermelon";
                    price=WATERMELON;
                    break;

                case 8:
                    fruitName="Papaya";
                    price=PAPAYA;
                    break;

                case 9:
                    fruitName="Guava";
                    price=GUAVA;
                    break;

                case 10:
                    fruitName="Pomegranate";
                    price=POMEGRANATE;
                    break;

                case 11:
                    fruitName="Strawberry";
                    price=STRAWBERRY;
                    break;

                case 12:
                    fruitName="Kiwi";
                    price=KIWI;
                    break;

                case 13:
                    fruitName="Dragon Fruit";
                    price=DRAGONFRUIT;
                    break;

                case 14:
                    fruitName="Pear";
                    price=PEAR;
                    break;

                case 15:
                    fruitName="Muskmelon";
                    price=MUSKMELON;
                    break;

                case 16:
                    fruitName="Sapota";
                    price=SAPOTA;
                    break;

                case 17:
                    fruitName="Litchi";
                    price=LITCHI;
                    break;

                case 18:
                    fruitName="Cherry";
                    price=CHERRY;
                    break;

                case 19:
                    fruitName="Coconut";
                    price=COCONUT;
                    break;

                case 20:
                    fruitName="Sweet Lime";
                    price=SWEETLIME;
                    break;

                default:
                    System.out.println("Invalid Fruit Number!");
                    continue;
            }

            System.out.print("Enter Quantity : ");
            quantity = sc.nextDouble();

            amount = quantity * price;
            total = total + amount;

            System.out.println("\n---------------- ITEM DETAILS ----------------");
            System.out.println("Fruit Name   : " + fruitName);
            System.out.println("Rate         : Rs." + price);
            System.out.println("Quantity     : " + quantity);
            System.out.printf("Item Amount  : Rs.%.2f\n", amount);
            System.out.printf("Running Total: Rs.%.2f\n", total);

            System.out.print("\nDo you want to buy another fruit (Y/N)? ");
            choice = sc.next().charAt(0);
        }
		
		
		//GST CALCULATION
        gstAmount = total * GST;
        total = total + gstAmount;

        System.out.println("\n==============================================================");
        System.out.println("                     BILL SUMMARY");
        System.out.println("==============================================================");
        System.out.printf("Amount Before GST : Rs.%.2f\n", (total - gstAmount));
        System.out.printf("GST (5%%)          : Rs.%.2f\n", gstAmount);
        System.out.printf("Total Amount      : Rs.%.2f\n", total);


        //COUPON SECTION
        System.out.println("\n==============================================================");
        System.out.println("                  AVAILABLE COUPON CODES");
        System.out.println("==============================================================");
        System.out.println("--------------------------------------------------------------");
        System.out.println("Coupon Code     Discount      Eligibility");
        System.out.println("--------------------------------------------------------------");
        System.out.println("SAVE20          20% OFF       Purchase Above Rs.1850");
        System.out.println("SAVE10          10% OFF       Purchase Above Rs.500");
        System.out.println("FRUIT5           5% OFF       Applicable For Everyone");
        System.out.println("--------------------------------------------------------------");

        System.out.print("\nDo you have a Coupon Code (Yes/No)? ");
        String answer = sc.next();

        if(answer.equalsIgnoreCase("Yes"))
        {
            System.out.print("Enter Coupon Code : ");
            String coupon = sc.next();

            if(coupon.equalsIgnoreCase("SAVE20") && total >= 1850)
            {
                discount = total * 0.20;
                System.out.println("\nCoupon Applied Successfully.");
                System.out.printf("Discount Received : Rs.%.2f\n", discount);
            }
            else if(coupon.equalsIgnoreCase("SAVE10") && total >= 500)
            {
                discount = total * 0.10;
                System.out.println("\nCoupon Applied Successfully.");
                System.out.printf("Discount Received : Rs.%.2f\n", discount);
            }
            else if(coupon.equalsIgnoreCase("FRUIT5"))
            {
                discount = total * 0.05;
                System.out.println("\nCoupon Applied Successfully.");
                System.out.printf("Discount Received : Rs.%.2f\n", discount);
            }
            else
            {
                System.out.println("\nInvalid Coupon Code or Minimum Purchase Not Met.");
            }
        }
        else
        {
            System.out.println("No Coupon Applied.");
        }

        finalAmount = total - discount;


        //PAYMENT SECTION
        System.out.println("\n==============================================================");
        System.out.println("                  PAYMENT METHOD");
        System.out.println("==============================================================");
        System.out.println("1. Cash");
        System.out.println("2. UPI");
        System.out.println("3. Debit Card");
        System.out.println("4. Credit Card");
        System.out.println("==============================================================");

        System.out.print("Select Payment Method : ");
        int payment = sc.nextInt();

        switch(payment)
        {
            case 1:
                System.out.println("\nPayment Successful.");
                System.out.println("Payment Mode : CASH");
                break;

            case 2:
                System.out.println("\nPayment Successful.");
                System.out.println("Payment Mode : UPI");
                break;

            case 3:
                System.out.println("\nPayment Successful.");
                System.out.println("Payment Mode : DEBIT CARD");
                break;

            case 4:
                System.out.println("\nPayment Successful.");
                System.out.println("Payment Mode : CREDIT CARD");
                break;

            default:
                System.out.println("\nInvalid Choice!");
                System.out.println("Payment Mode : CASH");
        }
		
		
		//REWARD POINTS
        int points = (int)(finalAmount / 100);

        System.out.println("\n==============================================================");
        System.out.println("                   REWARD POINTS");
        System.out.println("==============================================================");
        System.out.println("Reward Points Earned : " + points);

        if(points >= 20)
        {
            System.out.println("Congratulations! You earned a FREE Fruit Basket Coupon.");
        }
        else if(points >= 10)
        {
            System.out.println("Congratulations! You earned a FREE Fruit Juice Coupon.");
        }
        else
        {
            System.out.println("Shop More To Earn Exciting Rewards!");
        }


        //FREE GIFT
        String gift;

        if(finalAmount >= 2000)
        {
            gift = "Premium Fruit Basket";
        }
        else if(finalAmount >= 1000)
        {
            gift = "Fresh Fruit Juice";
        }
        else if(finalAmount >= 500)
        {
            gift = "Chocolate";
        }
        else
        {
            gift = "No Free Gift";
        }

        System.out.println("\n==============================================================");
        System.out.println("                     FREE GIFT");
        System.out.println("==============================================================");
        System.out.println("Gift : " + gift);


        //CUSTOMER RATING
        System.out.println("\n==============================================================");
        System.out.println("                  CUSTOMER FEEDBACK");
        System.out.println("==============================================================");

        System.out.print("Rate Our Shop (1-5) : ");
        int rating = sc.nextInt();

        switch(rating)
        {
            case 5:
                System.out.println("★★★★★ Excellent! Thank You.");
                break;

            case 4:
                System.out.println("★★★★ Very Good! Thank You.");
                break;

            case 3:
                System.out.println("★★★ Good! We'll Improve.");
                break;

            case 2:
                System.out.println("★★ Sorry! We'll Serve Better Next Time.");
                break;

            case 1:
                System.out.println("★ Thank You For Your Valuable Feedback.");
                break;

            default:
                System.out.println("Invalid Rating.");
        }


        //FINAL BILL
        System.out.println("\n==============================================================");
        System.out.println("                    FRUIT MAX SHOP");
        System.out.println("==============================================================");
        System.out.println("Customer Name : " + customerName);
        System.out.println("Mobile Number : " + mobile);
        System.out.println("--------------------------------------------------------------");
        System.out.printf("Gross Amount  : Rs.%.2f\n", total);
        System.out.printf("Discount      : Rs.%.2f\n", discount);
        System.out.printf("Net Amount    : Rs.%.2f\n", finalAmount);
        System.out.println("Reward Points : " + points);
        System.out.println("Free Gift     : " + gift);
        System.out.println("--------------------------------------------------------------");
        System.out.println("Thank You For Shopping With FRUIT MAX SHOP");
        System.out.println("Visit Again!");
        System.out.println("==============================================================");
        sc.close();
    }
}