package rmi01.rmi01practice;
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface CalculatorInterface extends Remote {
      int sub(int a, int b) throws RemoteException;
      String sayHello(String name) throws RemoteException;
}

