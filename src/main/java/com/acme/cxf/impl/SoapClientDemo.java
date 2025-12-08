package com.acme.cxf.impl;

import javax.xml.namespace.QName;

import com.acme.cxf.api.HelloService;

import jakarta.xml.ws.Service;
import java.net.URL;

public class SoapClientDemo {
    public static void main(String[] args) throws Exception {

        // URL du WSDL
        URL wsdlUrl = new URL("http://localhost:8080/services/greeting?wsdl");

        // QName : (namespace, nom du service)
        QName serviceQName = new QName("http://api.soap.example.com/", "GreetingService");

        // Création du service
        Service service = Service.create(wsdlUrl, serviceQName);
        HelloService port = service.getPort(HelloService.class);

        // Appel 1 : envoyer un message de salutation
        System.out.println("Appel SendGreeting...");
        System.out.println(port.sendGreeting("JavaClient"));

        // Appel 2 : récupérer un utilisateur
        System.out.println("\nAppel GetUser...");
        System.out.println("Nom trouvé : " + port.getUserById("U-123").getUsername());
    }
}
