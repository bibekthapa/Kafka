package com.testkafka.dto;



public class UserDTO {
    private String applicationId;
    private String name;
    private String benefitType;

    // Constructors
    public UserDTO() {}

    public UserDTO(String applicationId, String name, String benefitType) {
        this.applicationId = applicationId;
        this.name = name;
        this.benefitType = benefitType;
    }

    // Getters and Setters
    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBenefitType() {
        return benefitType;
    }

    public void setBenefitType(String benefitType) {
        this.benefitType = benefitType;
    }
}

    

