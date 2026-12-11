package com.rpc01practice;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;

@WebService 
public interface TemperatureInterface {
    @WebMethod 
    double toFahrenheit(@WebParam (name = "celsius") double celsius);
    @WebMethod 
    double toCelsius(@WebParam (name ="fahrenheit") double fahrenheit);
}
