package com.pbo2.tokoelektronikzeus.repository;

import com.pbo2.tokoelektronikzeus.model.Barang;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BarangRepository extends JpaRepository<Barang, String> {
    Barang findByKodeBarang(String kodeBarang);
}