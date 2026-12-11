package rmi01.rmi01practice;
import java.rmi.registry.Registry;
import java.rmi.registry.LocateRegistry;

/**
 * CalculatorServer El guapo 2026
 */
public class CalculatorServer {
    public static void main(String[] args) {        
        try {
        CalculatorImplementation ci = new CalculatorImplementation();
        Registry registry = LocateRegistry.createRegistry(1099);
        registry.rebind("CalService", ci);
        System.out.println("U SmArT, U LoYel...U grateful. I appreciate that! Go buy your momma a house. Go buy your whole family houses. Put this money in your savings account. Go spend some money for no reason. Come back and ask for more");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}