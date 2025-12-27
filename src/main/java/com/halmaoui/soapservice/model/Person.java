package com.halmaoui.soapservice.model;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * Represents a person entity within the professional SOAP service.
 * This class is designed to hold personal information and is XML-serializable.
 * 
 * @author Halmaoui Abdellah
 */
@XmlRootElement(name = "PersonData")
public class Person {
    private String personId;
    private String fullName;
    private int personAge;

    /**
     * Default constructor required for JAXB serialization.
     */
    public Person() {
    }

    /**
     * Constructs a new professional Person record.
     * 
     * @param personId  the unique identifier for the person
     * @param fullName  the full name of the person
     * @param personAge the age of the person
     */
    public Person(String personId, String fullName, int personAge) {
        this.personId = personId;
        this.fullName = fullName;
        this.personAge = personAge;
    }

    /**
     * Retrieves the person's unique identifier.
     * 
     * @return the unique ID
     */
    @XmlElement(name = "id")
    public String getPersonId() {
        return personId;
    }

    /**
     * Sets the person's unique identifier.
     * 
     * @param personId the unique ID to set
     */
    public void setPersonId(String personId) {
        this.personId = personId;
    }

    /**
     * Retrieves the professional full name of the person.
     * 
     * @return the full name
     */
    @XmlElement(name = "name")
    public String getFullName() {
        return fullName;
    }

    /**
     * Sets the professional full name of the person.
     * 
     * @param fullName the full name to set
     */
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    /**
     * Retrieves the age of the person.
     * 
     * @return the person's age
     */
    @XmlElement(name = "age")
    public int getPersonAge() {
        return personAge;
    }

    /**
     * Sets the age of the person.
     * 
     * @param personAge the age to set
     */
    public void setPersonAge(int personAge) {
        this.personAge = personAge;
    }
}
