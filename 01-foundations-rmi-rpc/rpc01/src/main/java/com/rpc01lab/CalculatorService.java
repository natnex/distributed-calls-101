package com.rpc01lab;
import javax.jws.WebService;

@WebService(
    endpointInterface = "com.rpc01lab.CalculatorInterface"
)
public class CalculatorService implements CalculatorInterface {

    @Override 
    public int add(int a, int b){
        System.out.println("received value a:"+a+" b:"+b);
        return a+b;
    }

    @Override 
    public String sayMyName(String name){
        return ("Dj "+name);
    }
}
