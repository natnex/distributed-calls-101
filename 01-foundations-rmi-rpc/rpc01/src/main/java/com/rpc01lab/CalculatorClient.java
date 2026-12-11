package com.rpc01lab;
import java.net.URL;
import javax.xml.namespace.QName;
import javax.xml.ws.Service;

public class CalculatorClient {
    public static void main(String[] args) {
        try {
            URL url = new URL("http://localhost:8080/calculator?wsdl");
            QName qName = new QName("http://rpc01lab.com/","CalculatorServiceService");
            Service service=Service.create(url,qName);
            CalculatorInterface proxy = service.getPort(CalculatorInterface.class);
            System.out.println("Sum: "+ proxy.add(20, 5));
            System.out.println(proxy.sayMyName("NaMak"));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
