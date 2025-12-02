package com.ninjaone.dundie_awards.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

@Entity
@Table(name = "employees")
@Schema(description = "Employee model for the organization")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique employee ID", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private long id;

    @Column(name = "first_name")
    @Schema(description = "Employee's first name", example = "Michael", required = true)
    private String firstName;

    @Column(name = "last_name")
    @Schema(description = "Employee's last name", example = "Scott", required = true)
    private String lastName;

    @Column(name = "dundie_awards")
    @Schema(description = "Number of Dundie awards received", example = "3")
    // TODO - dundieAwards could be null, initialize it to 0
    private Integer dundieAwards;

    // TODO - Fetch is not configured
    @ManyToOne
    @Schema(description = "Organization to which the employee belongs")
    private Organization organization;

    public Employee() {

    }

    public Employee(String firstName, String lastName, Organization organization) {
        super();
        this.firstName = firstName;
        this.lastName = lastName;
        this.organization = organization;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Organization getOrganization() {
        return organization;
    }

    public void setOrganization(Organization organization) {
        this.organization = organization;
    }

    public void setDundieAwards(int dundieAwards) {
        this.dundieAwards = dundieAwards;
    }

    public Integer getDundieAwards() {
        return dundieAwards;
    }
}