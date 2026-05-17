package com.example.turismopi.controller.Login;

import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.Locale;

@Named("languageBean")
@SessionScoped
public class LenguageBean  implements Serializable {
    private  String localeCode = "es";

    public String getLocaleCode() {
        return localeCode;
    }

    public void setLocaleCode(String localeCode) {
        this.localeCode = localeCode;
    }

    public void changeLocale(ValueChangeEvent event) {
        Locale newLocale = new Locale(event.getNewValue().toString());
        FacesContext.getCurrentInstance().getViewRoot().setLocale(newLocale);
    }
}
