package com.cadastro.cadastro.resources;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.cadastro.cadastro.dto.CadastroDTO;

@Controller
public class CadastroResource {

    private List<CadastroDTO> cadastros = new ArrayList<>();

    // Exibe o formulário inicial de cadastro
    @GetMapping("/")
    public String mostrarFormulario() {
        return "cadastro"; // nome do arquivo cadastro.html
    }

    // Exibe a lista de cadastros
    @GetMapping("/lista")
    public String mostrarLista(Model model) {
        model.addAttribute("cadastros", cadastros);
        return "lista"; // nome do arquivo lista.html
    }

    // Recebe os dados do formulário e adiciona à lista
    @PostMapping("/cadastroPost")
    public String doPost(CadastroDTO dto, Model model) {
        cadastros.add(dto);
        model.addAttribute("cadastros", cadastros);
        return "lista";
    }

    // Limpa todos os cadastros e redireciona para lista limpa
    @GetMapping("/limpar")
    public String limparViaGet() {
        cadastros.clear();
        return "redirect:/lista";
    }
}
