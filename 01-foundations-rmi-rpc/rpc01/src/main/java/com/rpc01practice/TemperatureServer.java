package com.rpc01practice;
import javax.xml.ws.Endpoint;

public class TemperatureServer {
    public static void main(String[] args) {
        try {
            TemperatureService ts = new TemperatureService();
            String url = "http://localhost:8080/temprature";
            Endpoint.publish(url, ts);
            System.out.println("Gun Ready!");
            System.out.println("Url: "+ url);
            System.out.println("WSDL: "+url+"?wsdl");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
