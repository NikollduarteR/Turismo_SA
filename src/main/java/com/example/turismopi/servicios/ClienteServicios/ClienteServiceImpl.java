package com.example.turismopi.servicios.ClienteServicios;


import com.example.turismopi.models.Cliente;
import com.example.turismopi.models.Vendedor;
import com.example.turismopi.repositories.cliente.ClienteRepository;
import com.example.turismopi.repositories.cliente.ClienteRepositoryImpl;
import com.example.turismopi.repositories.vendedor.VendedorRepository;
import com.example.turismopi.repositories.vendedor.VendedorRepositoryImpl;

import java.util.List;
import java.util.Optional;

public class ClienteServiceImpl implements ClienteService{

    private ClienteRepository clienteRepository;
    public ClienteServiceImpl() { clienteRepository = new ClienteRepositoryImpl();}


    @Override
    public int cantClientes() {
        return clienteRepository.cantClientes();
    }

    @Override
    public List<Cliente> listaDeClientes(int pageSize, int pageNumber) {
        return clienteRepository.listaDeClientes(pageSize,pageNumber);
    }

    @Override
    public void CambiarEStadoDelCliente(String cedula, boolean cambioDeEstado) {
        clienteRepository.CambiarEStadoDelCliente(cedula,cambioDeEstado);
    }
    @Override
    public Cliente getClienteById(String cedula) {
        return clienteRepository.getClienteById(cedula);
    }

    @Override
    public void ModificarCliente(Cliente c) {
        clienteRepository.ModificarCliente(c);
    }

    @Override
    public void saveCliente(Cliente cliente, Vendedor vendedor) {
        clienteRepository.saveCliente(cliente,vendedor);
    }

    @Override
    public Optional<Cliente> ValidarCedula(String cedula) {
        return clienteRepository.ValidarCedula(cedula);
    }

    public Optional<Cliente> validarCorreo(String correo){
        return clienteRepository.validarCorreo(correo);
    }

}
