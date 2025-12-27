package com.halmaoui.soapservice.impl;

import com.halmaoui.soapservice.api.HelloService;
import com.halmaoui.soapservice.model.Person;
import jakarta.jws.WebService;

/**
 * Professional implementation of the HelloService SOAP interface.
 * Provides the business logic for professional greeting and data retrieval.
 * 
 * @author Halmaoui Abdellah
 */
@WebService(endpointInterface = "com.halmaoui.soapservice.api.HelloService")
public class HelloServiceImpl implements HelloService {

    /**
     * Generates a professional greeting message.
     * Defaults to "Valued Partner" if the provided name is null or empty.
     * 
     * @param clientName the name to include in the greeting
     * @return the professional greeting string
     */
    @Override
    public String getGreeting(String clientName) {
        String displayName = (clientName == null || clientName.trim().isEmpty()) ? "Valued Partner" : clientName;
        return "Professional Greetings, " + displayName + ". Welcome to our secure SOAP service.";
    }

    /**
     * Fetches person data for a given ID using professional mock data.
     * 
     * @param personId the identifier for the person record
     * @return a Person instance with mock data
     */
    @Override
    public Person fetchPersonById(String personId) {
        // Mock implementation for demonstration purposes
        return new Person(personId, "Professional Consultant", 30);
    }
}
