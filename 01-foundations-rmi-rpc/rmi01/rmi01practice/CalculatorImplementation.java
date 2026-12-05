package rmi01.rmi01practice;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class CalculatorImplementation extends UnicastRemoteObject implements CalculatorInterface {
    public CalculatorImplementation() throws RemoteException {
        super();
    }

    @Override 
    public int sub(int a, int b) throws RemoteException {
        return a-b;
    }

    @Override 
    public String sayHello(String name) throws RemoteException {
        return ("My name:" + name);
    }
}