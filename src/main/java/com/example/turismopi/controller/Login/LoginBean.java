package com.example.turismopi.controller.Login;

import com.example.turismopi.models.Vendedor;
import com.example.turismopi.repositories.Login.loginRepositoryImpl;
import com.example.turismopi.servicios.Login.loginService;
import com.example.turismopi.servicios.Login.loginServiceImlp;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.ExternalContext;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;


@Named("loginBean")
@SessionScoped
public class LoginBean implements Serializable {

    private String username;
    private String password;
    private Vendedor vendedor;
    private loginService loginService;


    public LoginBean() {
        loginService = new loginServiceImlp();
        vendedor= new Vendedor();
    }

   /* public String login2() {


        if (isValidUser(username, password)) {

            HttpSession session = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(true);
            session.setAttribute("usuario", username);
            return "home"; // redirige a la página de inicio
        } else {

            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Credenciales incorrectas"));

            return "login";
        }
    }*/


    public String login() {

        if (isValidUser(username, password)) {
            return "/turismo/home?faces-redirect=true";
        } else {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Credenciales incorrectas","Credenciales incorrectas"));
            return null;
        }
    }


    // Método de logout
    public String logout() {
        ExternalContext externalContext = FacesContext.getCurrentInstance().getExternalContext();
        HttpSession session = (HttpSession) externalContext.getSession(false);
        session.invalidate();
        return "/login?faces-redirect=true";
    }

    private boolean isValidUser(String username, String password) {

        Boolean PersonaValidad = false;

        Optional<Vendedor> resultado = loginService.ValidarLogin(username, password);

        System.out.println("este es el vendedor obtenido " + resultado);

        if (resultado.isPresent()) {

            if ( resultado.get().isEstado() != false){

                System.out.println(resultado.isPresent() + " resultado bd");
                FacesContext.getCurrentInstance().getExternalContext().getSessionMap().put("user",resultado);
                vendedor= resultado.get();
                PersonaValidad= true;
            }

        }

        System.out.println("persona valida " + PersonaValidad);

        return PersonaValidad;
    }


    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Vendedor getVendedor() {
        return vendedor;
    }

    public void setVendedor(Vendedor vendedor) {
        this.vendedor = vendedor;
    }
}
