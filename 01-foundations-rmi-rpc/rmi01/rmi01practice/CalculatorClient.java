package rmi01.rmi01practice;
import java.rmi.registry.Registry;
import java.rmi.registry.LocateRegistry;

public class CalculatorClient {
    public static void main(String[] args) {
        try{
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            CalculatorInterface stub = (CalculatorInterface) registry.lookup("MathService");
            System.out.println(stub.sub(30, 20));
            System.out.println(stub.sayHello("Namak"));
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}