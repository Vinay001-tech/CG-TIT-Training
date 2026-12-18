import java.util.Scanner;

public class cargoCharges {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        char z , pr , hz ;
        double wg , r=0 , b_charge, total;
        double heavyfee = 0 , hzfee=0;

        z = sc.next().charAt(0);
        pr = sc.next().charAt(0);
        hz = sc.next().charAt(0);
        wg = sc.nextDouble();
       

        if(z =='N'){
            r = 12;
        }
        else if (z == 'S'){
            r = 15;
        }
        else if (z == 'E'){
            r = 18;
        }
        else if (z == 'W'){
            r = 14;
        }
        b_charge = wg*r;

        if(wg > 50){
            heavyfee = b_charge*0.10;
        }
        if(hz == 'Y' || hz =='y'){
            hzfee = 500;
        }
        

        total = b_charge +heavyfee+hzfee;

        if(pr =='Y' || pr == 'y'){
            total = total  *1.25;
        }

        System.out.printf("Zone Base Charge  : %.2f%n", b_charge);
        System.out.printf("Heavy Fee (10%%)   : %.2f%n", heavyfee);
        System.out.printf("Hazard Escort Fee : %.2f%n", hzfee);
        System.out.printf("Priority Total    : %.2f%n", total);
    }
}
