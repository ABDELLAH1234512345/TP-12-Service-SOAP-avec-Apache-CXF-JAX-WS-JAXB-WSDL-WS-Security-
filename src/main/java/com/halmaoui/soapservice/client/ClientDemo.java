package com.halmaoui.soapservice.client;

import com.halmaoui.soapservice.api.HelloService;
import javax.xml.namespace.QName;
import jakarta.xml.ws.Service;
import java.net.URL;

/**
 * Professional demonstration client for the SOAP web service.
 * Performs authenticated-style calls to the service operations to verify
 * functionality.
 * 
 * @author Halmaoui Abdellah
 */
public class ClientDemo {

    /**
     * Main entry point for the professional client demonstration.
     * 
     * @param args command line arguments (not used)
     * @throws Exception if service resolution or communication fails
     */
    public static void main(String[] args) throws Exception {
        // Locate the remote service WSDL
        URL serviceWsdlLocation = new URL("http://localhost:8080/services/professional-hello?wsdl");

        // Define the service qualified name (QName) using the professional namespace
        QName serviceName = new QName("http://service.halmaoui.com/", "HelloService");

        // Resolve the service from the WSDL
        Service soapService = Service.create(serviceWsdlLocation, serviceName);

        // Obtain the proxy (port) to interact with the service
        HelloService serviceProxy = soapService.getPort(HelloService.class);

        // Execute the GetProfessionalGreeting operation
        System.out.println("Greeting Response: " + serviceProxy.getGreeting("Professional Client"));

        // Execute the GetPersonDetails operation and display the record details
        var personRecord = serviceProxy.fetchPersonById("HALM-101");
        System.out.println(
                "Person Record Fetched: " + personRecord.getFullName() + " (Age: " + personRecord.getPersonAge() + ")");
    }
}
