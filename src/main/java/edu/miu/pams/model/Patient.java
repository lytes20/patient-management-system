package edu.miu.pams.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.time.LocalDate;
import java.time.Period;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"patientId", "firstName", "lastName", "phoneNumber",
                    "email", "mailingAddress", "dateOfBirth", "age"})
public class Patient {

    private int patientId;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;
    private String mailingAddress;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate dateOfBirth;

    public Patient(int patientId, String firstName, String lastName,
                   String phoneNumber, String email, String mailingAddress,
                   LocalDate dateOfBirth) {
        this.patientId = patientId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.mailingAddress = mailingAddress;
        this.dateOfBirth = dateOfBirth;
    }

    public int getPatientId()         { return patientId; }
    public String getFirstName()      { return firstName; }
    public String getLastName()       { return lastName; }
    public String getPhoneNumber()    { return phoneNumber; }
    public String getEmail()          { return email; }
    public String getMailingAddress() { return mailingAddress; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }

    // Computed — not stored; serialized by Jackson via this getter
    public int getAge() {
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }
}
