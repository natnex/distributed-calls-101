package com.rpc01lab;
import javax.jws.WebService;
import javax.jws.WebMethod;
import javax.jws.WebParam;

@WebService 
public interface CalculatorInterface {
    
    @WebMethod 
    int add(@WebParam(name = "a") int a,
            @WebParam(name = "b") int b);

    @WebMethod         
    String sayMyName(@WebParam (name = "name") String name);         
}
