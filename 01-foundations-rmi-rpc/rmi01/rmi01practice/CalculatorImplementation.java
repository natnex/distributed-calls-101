package rmi01.rmi01practice;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

/**
 * CalculatorImplementation El guapo 2026
 */
public class CalculatorImplementation extends UnicastRemoteObject implements CalculatorInterface {
    public CalculatorImplementation() throws RemoteException {
        super();
    }

    @Override 
    public int add(int a, int b) throws RemoteException {
        return a+b;
    }

    @Override
     public int sub(int a, int b) throws RemoteException {
        return a-b;
    }

    @Override
     public int mul(int a, int b) throws RemoteException {
        return a*b;
    }

    @Override
     public float div(float a, float b) throws RemoteException, ArithmeticException {
        return a/b;
    }

    @Override
    public String sayMyNameBaby(String name) throws RemoteException {
        return ("Dj " + name);
    }
    
}