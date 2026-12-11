package com.rpc01practice;
import java.net.URL;
import javax.xml.namespace.QName;
import javax.xml.ws.Service;

public class TemperatureClient {
    public static void main(String[] args) {
        try {
            URL url = new URL("http://localhost:8080/temprature?wsdl");
            QName qName= new QName("http://rpc01practice.com/", "TempratureServiceService");
            Service service= Service.create(url, qName);
            TemperatureInterface proxy = service.getPort(TemperatureInterface.class);
            System.out.println("Given Celsius 30 coverted to F: "+ proxy.toFahrenheit(30.0));
            System.out.println("Given Fahrenheit 70 converted to C: "+ proxy.toCelsius(70.0));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
