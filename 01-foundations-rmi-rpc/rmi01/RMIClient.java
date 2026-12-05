package rmi01;
import java.rmi.registry.Registry;
import java.rmi.registry.LocateRegistry;
import java.util.Scanner;

public class RMIClient{
    public static void main(String[] args){
        try {
            Scanner sc= new Scanner(System.in);
            int a, b;
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            SampleInterface stub = (SampleInterface) registry.lookup("SampleInterface");
            System.out.print("Enter first number: ");
            a = sc.nextInt();
            System.out.print("Enter second number: ");
            b = sc.nextInt();
            System.out.println("Result of add: " + stub.add(a, b));
            System.out.println("Greeting: " + stub.sayHello("NaMak"));
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}