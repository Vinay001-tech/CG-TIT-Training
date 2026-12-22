import java.util.Scanner;
public class ArrivalTimeCalculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter departure time (hour minute): ");
        int hour = sc.nextInt();
        int minute = sc.nextInt();
        System.out.print("Travel Duration : ");
        int duration = sc.nextInt();

        int totalMinutes = (hour * 60) + minute;

        totalMinutes = totalMinutes + duration;

        int daysAhead = totalMinutes / 1440;

        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;

        int arrivalMinute = remainingMinutes % 60;


        System.out.printf("Arrival Time: %02d:%02d (+%d day)%n",
                arrivalHour, arrivalMinute, daysAhead);
    }
}
