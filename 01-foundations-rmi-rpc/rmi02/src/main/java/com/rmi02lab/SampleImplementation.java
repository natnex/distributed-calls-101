package com.rmi02lab;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.sql.*;

public class SampleImplementation extends UnicastRemoteObject implements SampleInterface {
    public SampleImplementation() throws RemoteException{
        super();
    }
    
    @Override
    public int add(int a, int b) throws RemoteException{
        System.out.println("Server received: " + a + "+" + b);
        int result = a + b;
        System.out.println("Calculated: " + result);
        return result;
    }

    @Override
    public String sayMyName(String name) throws RemoteException{
        return ("Dj "+ name);
    }

    @Override 
    public String insert(String firstName, String lastName) throws RemoteException {
        String sql;
        sql = "INSERT INTO student" + "(firstName,secondName) VALUES (?,?)";
        try{
            Connection conn = Db.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, firstName);
            stmt.setString(2, lastName);
            int rows = stmt.executeUpdate();
            System.out.println("Inserted: "
                    + firstName + " " + lastName);
            return rows > 0 ? "true" : "False";      

        }catch(Exception e){
            e.printStackTrace();
        }
        return "";
    }

    @Override 
    public String delete(String name) throws RemoteException {
        String sql = "Delete From student where firstName = ? or secondName = ?";
        try(Connection conn = Db.getConnection();
            PreparedStatement pStatement = conn.prepareStatement(sql)){
            pStatement.setString(1, name);
            pStatement.setString(2, name);
            int result = pStatement.executeUpdate();
            pStatement.close();
            conn.close();
            return result>=1 ? "True" : "False";
        }catch(Exception e){
            e.printStackTrace();
            return "False";
        }
    }
}
