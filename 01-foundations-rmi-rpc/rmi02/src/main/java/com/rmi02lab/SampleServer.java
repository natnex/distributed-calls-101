package com.rmi02lab;
import java.rmi.registry.Registry;
import java.rmi.registry.LocateRegistry;

public class SampleServer {
    public static void main(String[] args) {
        try{
           SampleImplementation si = new SampleImplementation();
           Registry registry = LocateRegistry.createRegistry(1099);
           registry.rebind("Services", si);
           System.out.println("Server Ready!");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
