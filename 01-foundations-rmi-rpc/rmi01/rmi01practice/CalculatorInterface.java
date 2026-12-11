package rmi01.rmi01practice;
import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * CalculatorInterface El guapo 2026 
 */
public interface CalculatorInterface extends Remote {
      int add(int a, int b) throws RemoteException;
      int sub(int a, int b) throws RemoteException;
      int mul(int a, int b) throws RemoteException;
      float div(float a, float b) throws RemoteException;
      String sayMyNameBaby(String name) throws RemoteException;
}
