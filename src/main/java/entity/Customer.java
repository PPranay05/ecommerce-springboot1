package com.ecommerce.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import java.io.Serializable;

@Schema(description = "Customer entity")
public class Customer implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "Auto-generated customer ID", example = "1")
    private Long id;

    @Schema(description = "Full name of the customer", example = "Pranay Kumar")
    private String name;

    @Schema(description = "Customer email", example = "pranay@gmail.com")
    private String email;

    @Schema(description = "Customer phone number", example = "9999999999")
    private String phone;

    @Schema(description = "Customer address", example = "Hyderabad, Telangana")
    private String address;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}