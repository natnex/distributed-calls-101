package rmi01;
import java.rmi.registry.Registry;
import java.rmi.registry.LocateRegistry;

public class RMIServer {
    public static void main(String[] args){
        try {
            SampleImplementation obj = new SampleImplementation();
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("SampleInterface", obj);
            System.out.println("Server is ready");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
