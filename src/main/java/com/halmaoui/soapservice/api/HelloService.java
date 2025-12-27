package com.halmaoui.soapservice.api;

import com.halmaoui.soapservice.model.Person;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

/**
 * Professional SOAP Web Service interface for core operations.
 * Defines the service contract with a professional namespace.
 * 
 * @author Halmaoui Abdellah
 */
@WebService(targetNamespace = "http://service.halmaoui.com/")
public interface HelloService {

    /**
     * Performs a professional greeting operation.
     * 
     * @param clientName the name of the client to greet
     * @return a formatted professional greeting message
     */
    @WebMethod(operationName = "GetProfessionalGreeting")
    @WebResult(name = "greetingResponse")
    String getGreeting(@WebParam(name = "clientName") String clientName);

    /**
     * Retrieves specific person data based on a unique identifier.
     * 
     * @param personId the unique internal ID for the person record
     * @return the professional Person record found
     */
    @WebMethod(operationName = "GetPersonDetails")
    @WebResult(name = "personDetails")
    Person fetchPersonById(@WebParam(name = "personId") String personId);
}
