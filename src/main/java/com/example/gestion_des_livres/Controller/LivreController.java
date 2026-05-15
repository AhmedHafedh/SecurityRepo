package com.example.gestion_des_livres.Controller;

import com.example.gestion_des_livres.Repository.LivreRepository;
import com.example.gestion_des_livres.model.Livre;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller("/")
@AllArgsConstructor
public class LivreController {

    final LivreRepository livreRepository;

    @GetMapping("/livres")
    public String getAllbooks(Model model){
        List<Livre> livres = livreRepository.findAll();
        model.addAttribute("Livres", livres);
        return "index";
    }
    @GetMapping("/login")
    public String login(){
        return "login";
    }

}
