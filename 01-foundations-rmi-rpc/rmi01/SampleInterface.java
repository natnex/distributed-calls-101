package rmi01;
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface SampleInterface extends Remote {
    int add(int a, int b) throws RemoteException;
    String sayHello(String name) throws RemoteException;
} 