package com.example.controller;

import java.util.ArrayList;

import com.example.models.Libros;
import com.example.models.Usuario;
import com.example.models.Visita;
import com.example.models.BRate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Main_Controller {

    @GetMapping("/")
    public String raiz(Model model){

        model.addAttribute("msg", "Привет");

        // Usuario
        Libros usuario = new Libros();
        usuario.setUsuario("José José");
        model.addAttribute("usuarioNom", usuario.getUsuario());

        // Cuadro azul → Libros
        ArrayList<Libros> listaDeLibros = new ArrayList<>();

        listaDeLibros.add(new Libros("El Sueño de un hombre ridículo"));
        listaDeLibros.add(new Libros("Rayuela"));
        listaDeLibros.add(new Libros("Los demonios"));
        listaDeLibros.add(new Libros("La muerte feliz"));
        listaDeLibros.add(new Libros("Divina comedia"));
        listaDeLibros.add(new Libros("Memorias del subsuelo"));

        model.addAttribute("ordenes", listaDeLibros);

        // Cuadro verde
        ArrayList<BRate> lista = new ArrayList<>();

        lista.add(new BRate("Afuera"));
        lista.add(new BRate("Nada"));
        lista.add(new BRate("_X_X_"));
        lista.add(new BRate("Espera"));
        lista.add(new BRate("______"));
        lista.add(new BRate("Afuera"));

        int positivos = 0;

        for (BRate b : lista) {
            if ("Afuera".equalsIgnoreCase(b.getEstado())) {
                positivos++;
            }
        }

        int porcentajeFinal = (int) Math.round((positivos * 100.0) / lista.size());

        model.addAttribute("brate", porcentajeFinal);
        model.addAttribute("listaBRate", lista);

        // Cuadro amarillo
        ArrayList<Usuario> listaUsers = new ArrayList<>();
        listaUsers.add(new Usuario("José"));
        listaUsers.add(new Usuario("Julio"));
        listaUsers.add(new Usuario("Juana"));
        listaUsers.add(new Usuario("Johnny"));

        model.addAttribute("listaUsers", listaUsers);

        // Cuadro rojo → ahora 5 apartados editables
        ArrayList<Visita> listaVisitors = new ArrayList<>();

        listaVisitors.add(new Visita("Liz"));
        listaVisitors.add(new Visita("Carlos"));
        listaVisitors.add(new Visita("Karla"));
        listaVisitors.add(new Visita("Johannes"));
        listaVisitors.add(new Visita("Humberto"));

        model.addAttribute("listaVisitors", listaVisitors);

        return "index";
    }
}
