package rmi01.rmi01practice;
import java.rmi.registry.Registry;
import java.rmi.registry.LocateRegistry;

public class CalculatorServer {
    public static void main(String[] args) {
        try{
            CalculatorImplementation ci = new CalculatorImplementation();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("MathService", ci);
            System.out.println("Server Ready");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
} 