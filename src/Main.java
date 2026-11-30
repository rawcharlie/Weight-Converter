import java.util.Scanner;

public class Main
{
    public  static  void  main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        double weight;
        double newWeight;
        int choice;

        System.out.println("Welcome To Weight Convertor program");
        System.out.println("1. Convert lbs to kgs");
        System.out.println("2. Convert kgs to lbs");

        System.out.print("Enter your choice: ");
        choice = sc.nextInt();

        if (choice == 1)
        {
            System.out.println("Enter your weight in lbs: ");
            weight = sc.nextDouble() * 0.453592;
            System.out.printf("Weight in Kgs is: %.2f" ,weight);
        }
        else if (choice == 2)
        {
            System.out.println("Enter your weight in kgs: ");
            weight = sc.nextDouble() * 2.20462;
            System.out.printf("Weight in lbs is: %.2f" ,weight);
        }
        else
        {
            System.out.print("Invalid Choice");
        }
        sc.close();
    }
}
