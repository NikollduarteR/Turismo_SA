package com.example.turismopi.repositories.cliente;

import com.example.turismopi.models.Cliente;
import com.example.turismopi.models.Vendedor;

import java.util.List;
import java.util.Optional;

public interface ClienteRepository {


     int cantClientes();
     List<Cliente> listaDeClientes(int pageSize, int pageNumber);

     void CambiarEStadoDelCliente(String cedula,boolean cambioDeEstado);

     Cliente getClienteById(String cedula);
     void ModificarCliente(Cliente c);

     void saveCliente(Cliente cliente, Vendedor vendedor);
     Optional<Cliente> ValidarCedula(String cedula);
     Optional<Cliente> validarCorreo(String correo);



     }
