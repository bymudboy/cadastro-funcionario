package com.cadastro.cadastro.resources;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.cadastro.cadastro.dto.CadastroDTO;

import org.springframework.ui.Model;

@Controller

public class CadastroResource {

    @GetMapping("/")
public String mostrarFormulario() {
    return "cadastro"; // nome do seu arquivo cadastro.html
}

    private List<CadastroDTO> cadastros = new ArrayList<>();

    @PostMapping("cadastroPost")
    public String doPost(CadastroDTO dto, Model model) {

        cadastros.add(dto);
        model.addAttribute("cadastros", cadastros);

        return "lista";
    }
}