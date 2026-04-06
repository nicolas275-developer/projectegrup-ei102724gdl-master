package es.uji.ei1027.cursesmuntanya.controller;

import es.uji.ei1027.cursesmuntanya.dao.CompeticionDao;
import es.uji.ei1027.cursesmuntanya.model.Competicion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class IndexController {

    @Autowired
    private CompeticionDao competicionDao;

    @RequestMapping("/")
    public String mostrarIndice(Model model) {
        List<Competicion> todas = competicionDao.getCompeticionesActivas();


        LocalDate hoy = LocalDate.now();
        List<Competicion> abiertas = todas.stream()
                .filter(c -> !hoy.isBefore(c.getFechaInicioInscripciones()) && !hoy.isAfter(c.getFechaFinInscripciones()))
                .sorted(Comparator.comparing(Competicion::getFechaCelebracion))
                .limit(3)
                .collect(Collectors.toList());

        model.addAttribute("primerasTres", abiertas);

        List<String> imagenesCarrusel = Arrays.asList("/img/corredor.jpg", "/img/corredor2.jpg", "/img/corredor3.jpg", "/img/corredor4.jpg");
        model.addAttribute("imagenesCarrusel", imagenesCarrusel);

        return "index";

    }
}