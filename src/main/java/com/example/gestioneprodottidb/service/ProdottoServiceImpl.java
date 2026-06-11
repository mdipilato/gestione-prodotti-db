package com.example.gestioneprodottidb.service;

import com.example.gestioneprodottidb.entity.Prodotto;
import com.example.gestioneprodottidb.repository.ProdottoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdottoServiceImpl extends ProdottoService {
    @Autowired
    private ProdottoRepository prodottoRepository;

    @Override
    public List<Prodotto> getAll(){
        return prodottoRepository.findAll();
    }
}

