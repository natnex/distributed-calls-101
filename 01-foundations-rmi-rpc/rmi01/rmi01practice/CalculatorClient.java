package rmi01.rmi01practice;
import java.rmi.registry.Registry;
import java.rmi.registry.LocateRegistry;

/**
 * CalculatorClient El guapo 2026
 */
public class CalculatorClient {
    public static void main(String[] args) {
        try{
        Registry registry = LocateRegistry.getRegistry("localhost", 1099);
        CalculatorInterface stub = (CalculatorInterface) registry.lookup("CalService");
        System.out.println(stub.add(10, 20));
         System.out.println(stub.sub(20, 10));
          System.out.println(stub.mul(30, 2));
           System.out.println(stub.div(30.0f, 20.0f));
            System.out.println(stub.sayMyNameBaby("Khalid"));
        }catch(Exception e){
            e.printStackTrace();
        }
    }    
}