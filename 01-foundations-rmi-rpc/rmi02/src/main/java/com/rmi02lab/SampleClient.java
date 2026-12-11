package com.rmi02lab;
import java.rmi.registry.Registry;
import java.util.Scanner;
import java.rmi.registry.LocateRegistry;

public class SampleClient {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)){
        Registry registry = LocateRegistry.getRegistry("localhost", 1099);
        SampleInterface stud = (SampleInterface) registry.lookup("Services");
        while(true){
             System.out.println("\n--- RMI Client ---");
                System.out.println("1. Add numbers");
                System.out.println("2. Say hello");
                System.out.println("3. Insert student");
                System.out.println("4. Delete student");
                System.out.println("5. Exit");
                System.out.print("Choose: ");

                String ch = scanner.nextLine();

                switch (ch) {
                    case "1":
                        System.out.println("enter first num");
                        int a = scanner.nextInt();
                        System.out.println("enter second num");
                        int b = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Result:" + stud.add(a, b));
                        break;
                    case "2":
                        System.out.println("Name?");
                        String name = scanner.nextLine();
                        System.out.println(stud.sayMyName(name));
                        break;
                    case "3":
                        System.out.println("enter student first name");
                        String f1= scanner.nextLine();
                        System.out.println("enter second name");
                        String f2 = scanner.nextLine();
                        String result= stud.insert(f1, f2);
                        if("true".equals(result)){
                            System.out.println("student added!");
                        }else{
                            System.out.println("Failed to add student!");
                        }
                        break;
                    case "4":
                        System.out.println("f or l Name to be deleted?");
                        String dName = scanner.nextLine();
                        String dRowr = stud.delete(dName);
                        if(dRowr.equals("True")){
                            System.out.println("deleted");
                        }else{
                            System.out.println("failed to delete");
                        }
                        break;
                    case "5":
                        return;           
                    default:
                        System.err.println("invalid input..!");
                }
        }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
