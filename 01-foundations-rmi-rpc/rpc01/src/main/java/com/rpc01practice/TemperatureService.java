package com.rpc01practice;
import javax.jws.WebService;

@WebService(
    endpointInterface = "com.rpc01practice.TempratureInterface"
)

public class TemperatureService implements TemperatureInterface{

    @Override 
    public double toCelsius(double fahrenheit){
         return (fahrenheit - 32) * 5.0/9.0;
    }

    @Override 
    public double toFahrenheit(double celsius){
        return celsius * 9.0/5.0 + 32;
    }
}
