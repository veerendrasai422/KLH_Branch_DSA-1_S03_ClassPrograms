import java.util.scanner;
public class PowerOfThree{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        long power = 1;

        for(int i;i<=n;i++){
            power = power * 3;
        }

        System.out.println("3 raised to the power of " + n + " is: " + power);
        sc.close();
    }
}