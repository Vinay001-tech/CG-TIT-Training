
import java.util.Scanner;

public class nextDate {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int day, month, year;
        int days = 0;

       
        day = sc.nextInt();
        month = sc.nextInt();
        year = sc.nextInt();

        
    boolean leap = (year % 400 == 0) ||
                       (year % 4 == 0 && year % 100 != 0);

        
    switch (month) {

            case 1: case 3: case 5: case 7:
            case 8: case 10: case 12:
                days = 31;
                break;

            case 4: case 6: case 9: case 11:
                days = 30;
                break;

            case 2:
                if (leap) {
                    days = 29;
                } else {
                    days = 28;
                }
                break;

            default:
                System.out.println("Invalid Month");
                return;
        }

        
  if (day < days) {
            day++;
        } else {
            day = 1;
            month++;

            if (month > 12) {
                month = 1;
                year++;
            }
        }

        
        System.out.printf("Next Date: %02d-%02d-%d",
                          day, month, year);

        sc.close();
    }
}