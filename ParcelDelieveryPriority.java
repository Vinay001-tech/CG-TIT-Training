import java.util.Scanner;
public class ParcelDelieveryPriority {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
    System.out.print("Is parcel fragile? (yes/no): ");
        String fragile = sc.next();

        System.out.print("Is parcel perishable? (yes/no): ");
        String perishable = sc.next();

        System.out.print("Is express delivery selected? (yes/no): ");
        String express = sc.next();

        System.out.print("Enter distance in km: ");
        int distance = sc.nextInt();

        int score = 0;

        
        if (fragile.equalsIgnoreCase("yes")) {
            score += 40;
        }

        if (perishable.equalsIgnoreCase("yes")) {
            score += 50;
        }

        if (express.equalsIgnoreCase("yes")) {
            score += 30;
        }

        if (distance > 200) {
            score += 20;
        }

        
        String tier;

        if (score >= 80) {
            tier = "Tier-1 Urgent";
        }
        else if (score >= 40) {
            tier = "Tier-2 Fast";
        }
        else {
            tier = "Tier-3 Standard";
        }

     
        System.out.println("Priority Score: " + score + " | Tier: " + tier);

        sc.close();
    }
}
