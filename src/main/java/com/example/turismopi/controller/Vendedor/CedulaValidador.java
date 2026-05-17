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


@FacesValidator("cedulaValidador")

public class CedulaValidador implements Validator {


    private VendedorService vendedorService;
    private Vendedor vendedorobj;

    public CedulaValidador() {
        // Inicializa el servicio en el constructor
        vendedorService = new VendedorServiceImpl();
    }

    public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {

        String cedula = String.valueOf(value);
        Optional<Vendedor> vendedor = vendedorService.ValidarCedula(cedula);
        String deshabilitado = "";

        if (vendedor.isPresent()) {

            deshabilitado = "La cedula ya existe.";

            vendedorobj = vendedorService.getVendedorById(cedula);

            if (vendedorobj.isEstado() == false) {
                deshabilitado ="La cedula ya existe. Ademas, este vendedor se encuentra deshabilitado .";
            }
          //  throw new ValidatorException(new FacesMessage("La cédula ya Existe"+ deshabilitado));
            FacesMessage message = new FacesMessage(deshabilitado + vendedorobj.isEstado());
            throw new ValidatorException(message);
        }

    }
}


/*@FacesValidator("cedulaValidador")

public class CedulaValidador implements Validator{

    private VendedorService vendedorService;

    public CedulaValidador() {
        // Inicializa el servicio en el constructor
        vendedorService = new VendedorServiceImpl();
    }

    public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {

        String cedula = String.valueOf(value);
        Optional<Vendedor> vendedor = vendedorService.ValidarCedula(cedula);


        if (vendedor.isPresent()) {
            throw new ValidatorException(new FacesMessage("La cédula no es válida."));

        }
    }
}*/

   /* public void validate(FacesContext context, UIComponent component, Object value) throws ValidatorException {

        vendedorService = new VendedorServiceImpl();
        vendedorList = vendedorService.list();

        if (value == null) {
            return;
        }

        boolean exist = false;


        for (int i = 0; i < vendedorList.size(); i++) {
            if (vendedorList.get(i).getCedula().equals(value)) {
                exist = true;
            }
        }

        if (exist) {
            FacesMessage message = new FacesMessage("La cedula ya existe.");
            throw new ValidatorException(message);
        }

    }*/


