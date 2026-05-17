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

@FacesValidator("cedulaValidadorCliente")

public class CedulaValidadorCliente implements Validator{
    private ClienteService clienteService;
    private Cliente clienteobj;

    public CedulaValidadorCliente() {
        // Inicializa el servicio en el constructor
        clienteService = new ClienteServiceImpl();
    }

    public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {
        String cedula = String.valueOf(value);
        Optional<Cliente> cliente = clienteService.ValidarCedula(cedula);

        if (cliente.isPresent()) {
            String deshabilitado = "La cedula ya existe.";
            clienteobj = clienteService.getClienteById(cedula);

            if (clienteobj.isEstado() == false) {
                deshabilitado = "La cedula ya existe. Además, este vendedor se encuentra deshabilitado.";
            }

            // Agregar un mensaje a la cola de mensajes de Faces
            FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, deshabilitado, null);
            context.addMessage(component.getClientId(), message);


        }
    }
}

