package com.example.turismopi.servicios.Compra;


import com.example.turismopi.models.Compra;
import com.example.turismopi.models.DetalleCompra;
import com.example.turismopi.repositories.compra.CompraRepository;
import com.example.turismopi.repositories.compra.CompraRepositoryImpl;

import java.util.List;

public class CompraServiceImpl implements CompraService{


    private CompraRepository compraRepository;
    public CompraServiceImpl() { compraRepository = new CompraRepositoryImpl();}


    @Override
    public List<Compra> listaComprasPaginacion(int pageSize, int pageNumber) {
        return compraRepository.listaComprasPaginacion(pageSize,pageNumber);
    }

    @Override
    public List<DetalleCompra> listaDeDetalleCompra(int pageSize, int pageNumber, int IDCompra) {
        return compraRepository.listaDeDetalleCompra(pageSize,pageNumber,IDCompra);
    }

    @Override
    public int cantCompras() {
        return compraRepository.cantCompras();
    }

    @Override
    public int cantDetalleCompra(int IDCompra) {
        return compraRepository.cantDetalleCompra(IDCompra);
    }

    @Override
    public List<Compra> listaDeComprasByCliente(int pageSize, int pageNumber, String cedulaCliente) {
        return compraRepository.listaDeComprasByCliente(pageSize,pageNumber,cedulaCliente);
    }
}
