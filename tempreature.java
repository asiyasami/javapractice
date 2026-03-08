import java.util.Scanner;
public class tempreature {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter temp in celsius=");
        int celsius=sc.nextInt();
        double fahrenheit=((9.0/5)*celsius)+32;
        System.out.println("Temperature in Fahrenheit = " + fahrenheit);
    }

    
}
