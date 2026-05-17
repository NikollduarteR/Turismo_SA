package com.example.turismopi.repositories.compra;

import com.example.turismopi.models.Compra;
import com.example.turismopi.models.DetalleCompra;

import java.util.List;

public interface CompraRepository {

     List<Compra> listaComprasPaginacion(int pageSize, int pageNumber);

     List<DetalleCompra> listaDeDetalleCompra(int pageSize, int pageNumber, int IDCompra);

     int cantCompras();
     int cantDetalleCompra(int IDCompra);

     List<Compra> listaDeComprasByCliente(int pageSize, int pageNumber, String cedulaCliente);//listado de paginacion


    }
