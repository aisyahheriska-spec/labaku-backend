/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.labaku.pemasukan;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pemasukan")
public class PemasukanController {

    private final PemasukanService pemasukanService;

    public PemasukanController(PemasukanService pemasukanService) {
        this.pemasukanService = pemasukanService;
    }

    @GetMapping
    public ResponseEntity<List<Pemasukan>> getAll() {
        List<Pemasukan> list = pemasukanService.getAllPemasukan();
        return ResponseEntity.ok(list);
    }

    @PostMapping
    public ResponseEntity<Pemasukan> save(@RequestBody Pemasukan pemasukan) {
        Pemasukan saved = pemasukanService.savePemasukan(pemasukan);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") int idPemasukan) {
        boolean deleted = pemasukanService.deletePemasukan(idPemasukan);
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
