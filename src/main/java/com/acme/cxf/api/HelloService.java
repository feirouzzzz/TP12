package com.acme.cxf.api;

import org.apache.catalina.User;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

@WebService(targetNamespace = "http://api.soap.example.com/")
public interface HelloService {

    @WebMethod(operationName = "SendGreeting")
    @WebResult(name = "message")
    String sendGreeting(@WebParam(name = "username") String username);

    @WebMethod(operationName = "GetUser")
    @WebResult(name = "user")
    User getUserById(@WebParam(name = "userId") String userId);
}
