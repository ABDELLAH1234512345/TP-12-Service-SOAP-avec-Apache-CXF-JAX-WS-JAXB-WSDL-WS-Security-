package com.halmaoui.soapservice;

import com.halmaoui.soapservice.impl.HelloServiceImpl;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;

/**
 * Main Server entry point for the professional SOAP service.
 * Configures and bootstraps the web service using the Apache CXF framework.
 * 
 * @author Halmaoui Abdellah
 */
public class Server {

    /**
     * Bootstraps the SOAP service on a local server.
     * 
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {
        // Define the professional service endpoint address
        String serviceEndpointAddress = "http://localhost:8080/services/professional-hello";

        // Initialize the JAX-WS Server Factory
        JaxWsServerFactoryBean serverFactory = new JaxWsServerFactoryBean();
        serverFactory.setServiceClass(HelloServiceImpl.class);
        serverFactory.setAddress(serviceEndpointAddress);

        // Launch the professional web service
        serverFactory.create();

        // Output the WSDL URL for verification and client consumption
        System.out.println("Professional SOAP Service is active.");
        System.out.println("WSDL available at: " + serviceEndpointAddress + "?wsdl");
    }
}
