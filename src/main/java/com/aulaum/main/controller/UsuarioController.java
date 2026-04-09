/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.aulaum.main.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 *
 * @author Aluno
 */
@Controller
public class UsuarioController {

    @GetMapping("/perfil")
    public String perfil(Model model) {
        model.addAttribute("nome", "Fabio Ferrari");
        model.addAttribute("curso", "Técnico em Desenvolvimento");
        model.addAttribute("linguagemFavorita", "JAVA");
        return "perfil";
    }
}
