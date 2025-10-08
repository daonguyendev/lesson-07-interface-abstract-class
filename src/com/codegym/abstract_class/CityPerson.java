package com.codegym.abstract_class;

public abstract class CityPerson extends Person {
    public Boolean isSpeakEnglish;

    public CityPerson(String organization, Boolean isSpeakEnglish) {
        super(organization);
        this.isSpeakEnglish = isSpeakEnglish;
    }
}
