package com.rmi02lab;
import java.rmi.Remote;
import java.rmi.RemoteException;
public interface SampleInterface extends Remote {
    int add(int a, int b) throws RemoteException;
    String sayMyName(String name) throws RemoteException;
    String insert(String firstName, String lastName) throws RemoteException;
    String delete(String name) throws RemoteException;
}
