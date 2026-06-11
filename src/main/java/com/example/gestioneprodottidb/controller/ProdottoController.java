package com.example.gestioneprodottidb.controller;

import com.example.gestioneprodottidb.entity.Prodotto;
import com.example.gestioneprodottidb.service.ProdottoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/prodotti")
public class ProdottoController {

    @Autowired
    private ProdottoService prodottoService;

    @GetMapping("/get-all")
    public List<Prodotto> getAll() {
        return prodottoService.getAll();
    }
    @GetMapping("/get/{id}")
    public ScopedValue<Object> getById(@PathVariable Long id) {
        return prodottoService.getById(id);
}
}
