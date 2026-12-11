package com.simulacro.ej3.service;

import com.simulacro.ej3.dto.PedidoRequestDto;
import com.simulacro.ej3.dto.PedidoResponseDto;
import com.simulacro.ej3.exception.ExcesoStockException;
import com.simulacro.ej3.exception.RecursoNoEncontradoException;
import com.simulacro.ej3.model.Estado;
import com.simulacro.ej3.model.Pedido;
import com.simulacro.ej3.model.Producto;
import com.simulacro.ej3.repository.PedidoRepository;
import com.simulacro.ej3.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProductoRepository productoRepository;

    // Registrar pedido
    public PedidoResponseDto registrarPedido(PedidoRequestDto dto){

        Producto producto = productoRepository.findById(dto.getProductoId())
                .orElseThrow(()-> new RecursoNoEncontradoException("El producto no existe"));

        if(producto.getStock() + dto.getCantidad() > 10000){
            throw new ExcesoStockException("La cantidad pedida junto al stock no puede ser mayor a 10000 unidades");
        }

        BigDecimal coste = producto.getPrecio().multiply(BigDecimal.valueOf(dto.getCantidad()));

        if (producto.getCategoria().getRequiereRefrigeracion()){
            coste = coste.multiply(new BigDecimal(1.15));
        }

        Pedido pedido = new Pedido();
        pedido.setProducto(producto);
        pedido.setCantidad(dto.getCantidad());
        pedido.setCoste(coste);
        pedido.setFecha(LocalDateTime.now());
        pedido.setEstado(Estado.SOLICITADO);

        PedidoResponseDto respuesta = new PedidoResponseDto(
                pedido.getId(),
                pedido.getProducto().getNombre(),
                pedido.getCantidad(),
                pedido.getCoste(),
                pedido.getEstado(),
                pedido.getFecha()
        );

        pedidoRepository.save(pedido);
        return respuesta;
    }



}
