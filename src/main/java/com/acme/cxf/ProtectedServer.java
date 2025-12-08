package com.acme.cxf;

import org.apache.cxf.endpoint.Server;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;
import org.apache.cxf.ws.security.wss4j.WSS4JInInterceptor;

import com.acme.cxf.impl.SoapClientDemo;

import java.util.HashMap;
import java.util.Map;

public class ProtectedServer {
    public static void main(String[] args) {

        // 1. Configuration de l’intercepteur WSS4J (réception)
        Map<String, Object> securityProps = new HashMap<>();

        // On exige l’usage d’un UsernameToken
        securityProps.put("action", "UsernameToken");

        // Le mot de passe est transmis en clair (démo)
        securityProps.put("passwordType", "PasswordText");

        // Callback chargé de vérifier les identifiants
        // Ici on valide l’utilisateur "demoUser" avec le mot de passe "mypassword"
        securityProps.put(
                "passwordCallbackRef",
               new UsernameTokenCallback(Map.of("demoUser", "mypassword")));

        WSS4JInInterceptor securityInterceptor = new WSS4JInInterceptor(securityProps);

        // 2. Publication du service SOAP
        JaxWsServerFactoryBean serverFactory = new JaxWsServerFactoryBean();
        serverFactory.setServiceClass(SoapClientDemo.class);
        serverFactory.setAddress("http://localhost:8080/api/greeting-secure");

        Server server = serverFactory.create();

        // 3. Attacher l’intercepteur au endpoint
        server.getEndpoint().getInInterceptors().add(securityInterceptor);

        System.out.println("🔐 Serveur sécurisé actif !");
        System.out.println("WSDL sécurisé : http://localhost:8080/api/greeting-secure?wsdl");
    }
}
