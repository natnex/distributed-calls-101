package com.rpc01lab;
import javax.xml.ws.Endpoint;

public class CalculatorServer {
    public static void main(String[] args) {
        CalculatorService calculatorService = new CalculatorService();
        String url = "http://localhost:8080/calculator";
        Endpoint.publish(url, calculatorService);
        System.out.println("wsup blud!");
        System.out.println("we in hood: "+url);
        System.out.println("WSDL: "+url+"?wsdl");
    }
}
