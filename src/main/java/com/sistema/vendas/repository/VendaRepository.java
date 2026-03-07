package com.sistema.vendas.repository;

import com.sistema.vendas.model.Venda;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VendaRepository extends JpaRepository<Venda, Long> {

    @Query("SELECT v FROM Venda v ORDER BY v.id DESC")
    List<Venda> findRecentSales(Pageable pageable);
}
