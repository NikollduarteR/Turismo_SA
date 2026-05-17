package com.example.turismopi.controller.Vendedor;

import com.example.turismopi.models.Vendedor;
import com.example.turismopi.servicios.VendedorServicios.VendedorService;
import com.example.turismopi.servicios.VendedorServicios.VendedorServiceImpl;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;

import java.util.Optional;

@FacesValidator("correoValidador")

public class CorreoValidador implements Validator {
    private VendedorService vendedorService;
    public CorreoValidador() {
        // Inicializa el servicio en el constructor
        vendedorService = new VendedorServiceImpl();
    }

    public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        String correo = (String) value;

        if (correo == null || correo.isEmpty() || !correo.contains("@")) {
            FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "El correo electrónico debe tener un @ ", null);
            throw new ValidatorException(message);
        }

        // Verifica si el correo ya existe en la base de datos
        Optional<Vendedor> vendedorExistente = vendedorService.validarCorreo(correo);

        if (vendedorExistente.isPresent()) {
            FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "El correo electrónico ya está en uso.", null);
            throw new ValidatorException(message);
        }

    }
}
