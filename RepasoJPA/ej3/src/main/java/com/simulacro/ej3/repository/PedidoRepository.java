package com.simulacro.ej3.repository;

import com.simulacro.ej3.model.Estado;
import com.simulacro.ej3.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findByEstado(Estado estado);

}
