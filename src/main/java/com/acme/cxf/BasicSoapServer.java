package com.acme.cxf;

import org.apache.cxf.jaxws.JaxWsServerFactoryBean;
import com.acme.cxf.api.HelloService;

public class BasicSoapServer {
    public static void main(String[] args) {

        String endpointUrl = "http://localhost:8080/api/greeting";

        // Fabrique permettant de publier un service JAX-WS avec CXF
        JaxWsServerFactoryBean serviceFactory = new JaxWsServerFactoryBean();
        serviceFactory.setServiceClass(HelloService.class);
        serviceFactory.setAddress(endpointUrl);

        serviceFactory.create();

        System.out.println("🚀 Serveur SOAP (mode simple) lancé avec succès.");
        System.out.println("WSDL exposé sur : " + endpointUrl + "?wsdl");
    }
}
