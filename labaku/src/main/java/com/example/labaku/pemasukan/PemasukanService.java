/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.labaku.pemasukan;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PemasukanService {

    private final PemasukanRepository pemasukanRepository;

    public PemasukanService(PemasukanRepository pemasukanRepository) {
        this.pemasukanRepository = pemasukanRepository;
    }

    public List<Pemasukan> getAllPemasukan() {
        return pemasukanRepository.findAllByOrderByIdPemasukanAsc();
    }

    public Pemasukan savePemasukan(Pemasukan pemasukan) {
        return pemasukanRepository.save(pemasukan);
    }

    public boolean deletePemasukan(int idPemasukan) {
        if (pemasukanRepository.existsById(idPemasukan)) {
            pemasukanRepository.deleteById(idPemasukan);
            return true;
        }
        return false;
    }
}
