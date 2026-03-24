
package com.baozi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.baozi.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
