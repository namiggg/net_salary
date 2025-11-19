import java.util.Scanner;

public class salary {
    public static void main(String[] args) {
        System.out.println("meblegi daxil edin: ");
        Scanner sc = new Scanner(System.in);
        double gross_salary = sc.nextDouble();
        System.out.println("vergi faizini daxil edin: ");
        double percent = sc.nextDouble();
        double vergi = gross_salary*percent/100;
        System.out.println("Gross Maas: "+gross_salary);
        System.out.println("Vergi: "+vergi);
        System.out.println("Size catan xalis maas: " + (gross_salary-vergi));
    }
}