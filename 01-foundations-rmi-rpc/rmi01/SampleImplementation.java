package rmi01;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class SampleImplementation extends UnicastRemoteObject implements SampleInterface {
    public SampleImplementation() throws RemoteException {
        super();
    }
    
    @Override 
    public int add(int a, int b) throws RemoteException {
        System.out.print("Server received: "+ a + "+" + b);
        int result = a + b;
        System.out.println("\n Calculated: "+ result);
        return result;
    }

    @Override 
    public String sayHello(String name) throws RemoteException {
        return "Hello, " + name + "!";
    }
}