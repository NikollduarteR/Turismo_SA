package com.example.turismopi.controller.Cliente;

import com.example.turismopi.models.Cliente;
import com.example.turismopi.servicios.ClienteServicios.ClienteService;
import com.example.turismopi.servicios.ClienteServicios.ClienteServiceImpl;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.validator.FacesValidator;
import jakarta.faces.validator.Validator;
import jakarta.faces.validator.ValidatorException;

import java.util.Optional;

@FacesValidator("CorreoValidadorCliente")

public class CorreoValidadorCliente implements Validator {
    private ClienteService clienteService;
    public CorreoValidadorCliente() {
        // Inicializa el servicio en el constructor
        clienteService = new ClienteServiceImpl();
    }

    public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        String correo = (String) value;

        if (correo == null || correo.isEmpty() || !correo.contains("@")) {
            FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "El correo electrónico debe tener un @ ", null);
            throw new ValidatorException(message);
        }

        // Verifica si el correo ya existe en la base de datos
        Optional<Cliente> vendedorExistente = clienteService.validarCorreo(correo);

        if (vendedorExistente.isPresent()) {
            FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "El correo electrónico ya está en uso.", null);
            throw new ValidatorException(message);
        }

    }
}
