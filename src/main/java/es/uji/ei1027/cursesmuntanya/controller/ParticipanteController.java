package es.uji.ei1027.cursesmuntanya.controller;

import es.uji.ei1027.cursesmuntanya.dao.*;
import es.uji.ei1027.cursesmuntanya.model.*;
import es.uji.ei1027.cursesmuntanya.service.EmailService;
import es.uji.ei1027.cursesmuntanya.utils.PdfGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;


@Controller
@RequestMapping("/participante")
public class ParticipanteController {
    @Autowired
    private EmailService emailService;
    @Autowired
    private ParticipanteDao participanteDao;
    @Autowired
    private InscripcionDao inscripcionDao;
    @Autowired
    private CompeticionDao competicionDao;
    @Autowired
    private CarreraDao  carreraDao;
    @Autowired
    private FichaClubDao fichaClubDao;

    @RequestMapping("/areaAtleta")
    public String areaAtleta(HttpSession session, Model model) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("nombreUsuario", user.getUsername());
        List<String> imagenesCarrusel = Arrays.asList("/img/corredor.jpg", "/img/corredor2.jpg", "/img/corredor3.jpg", "/img/corredor4.jpg");
        model.addAttribute("imagenesCarrusel", imagenesCarrusel);
        return "participante/areaAtleta";
    }



    // Lista todas las competiciones separando entre competiciones activas para inscripción
    // Y competiciones a las cuales no nos podemos inscribir pero son futuras
    @RequestMapping(value = "/competiciones", method = RequestMethod.GET)
    public String verCompeticionesDisponibles(@RequestParam(required = false) String nombre,
                                              @RequestParam(required = false) String fechaDesde,
                                              @RequestParam(required = false) String fechaHasta,
                                              HttpSession session,
                                              Model model) {
        UserDetails user = (UserDetails) session.getAttribute("user");


        LocalDate fechaInicio = (fechaDesde != null && !fechaDesde.isEmpty()) ? LocalDate.parse(fechaDesde) : null;
        LocalDate fechaFin = (fechaHasta != null && !fechaHasta.isEmpty()) ? LocalDate.parse(fechaHasta) : null;
        boolean hayErrorFechas = (fechaInicio != null && fechaFin != null && fechaFin.isBefore(fechaInicio));
        if (hayErrorFechas) {
            model.addAttribute("errorFecha", "La fecha de fin no puede ser anterior a la fecha de inicio.");
        }

        List<Competicion> todas = competicionDao.getCompeticionesActivas();
        List<Competicion> abiertas = new ArrayList<>();
        List<Competicion> cerradas = new ArrayList<>();
        LocalDate hoy = LocalDate.now();

        for (Competicion c : todas) {

            if (!hayErrorFechas) {
                if (nombre != null && !nombre.isEmpty() &&
                        !c.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                    continue;
                }

                if (fechaInicio != null && c.getFechaCelebracion().isBefore(fechaInicio)) {
                    continue;
                }

                if (fechaFin != null && c.getFechaCelebracion().isAfter(fechaFin)) {
                    continue;
                }
            }

            if (!hoy.isBefore(c.getFechaInicioInscripciones()) && !hoy.isAfter(c.getFechaFinInscripciones())) {
                abiertas.add(c);
            } else {
                cerradas.add(c);
            }
        }

        Map<String, String> filtros = new HashMap<>();
        filtros.put("nombre", nombre != null ? nombre : "");
        filtros.put("fechaDesde", fechaDesde != null ? fechaDesde : "");
        filtros.put("fechaHasta", fechaHasta != null ? fechaHasta : "");

        model.addAttribute("abiertas", abiertas);
        model.addAttribute("cerradas", cerradas);
        model.addAttribute("filtros", filtros);
        model.addAttribute("user", user);

        return "participante/verCompeticiones";
    }



    @RequestMapping("/competicion/{id}")
    public String verDetalleCompeticion(@PathVariable int id, Model model) {
        Competicion comp = competicionDao.getCompeticion(id);
        List<Carrera> carreras = carreraDao.getCarrerasPorCompeticion(id);

        boolean puedeInscribirse = !LocalDate.now().isBefore(comp.getFechaInicioInscripciones()) &&
                !LocalDate.now().isAfter(comp.getFechaFinInscripciones());

        model.addAttribute("competicion", comp);
        model.addAttribute("carreras", carreras);
        model.addAttribute("puedeInscribirse", puedeInscribirse);

        return "participante/verDetalleCompeticion";
    }



    // Muestra el formulario de inscripción para una carrera concreta.
    // Crea una nueva instancia de Inscripcion con los datos del usuario actual.

    @RequestMapping(value = "/inscripcion/{idCarrera}", method = RequestMethod.GET)
    public String mostrarFormulario(@PathVariable int idCarrera, HttpSession session, Model model) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setIdCarrera(idCarrera);
        inscripcion.setNumFederado(user.getUsername());

        Participante participante = participanteDao.getParticipante(user.getNumFederado());
        Carrera carrera = carreraDao.getCarrera(idCarrera);
        Competicion competicion = competicionDao.getCompeticion(carrera.getIdCompeticion());

        // Datos comunes a ambas vistas
        model.addAttribute("carrera", carrera);
        model.addAttribute("carreraNombre", carrera.getRuta());
        model.addAttribute("competicion", competicion);
        model.addAttribute("idCompeticion", carrera.getIdCompeticion());
        model.addAttribute("usuarioLogueado", true);
        model.addAttribute("esAtleta", true);
        model.addAttribute("yaInscrito", false);
        model.addAttribute("puedeInscribirse", true);

        try {
            Genero generoParticipante = participante.getGenero();
            if (carrera.getGenero() != Genero.mixto &&
                    generoParticipante != carrera.getGenero()) {
                model.addAttribute("error", "El género del participante no coincide con el género de la carrera.");
                return "participante/verDetalleCarrera";
            }
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", "Género del participante inválido.");
            return "participante/verDetalleCarrera";
        }

        if (carrera.getEdadMinima() > participante.getEdad()) {
            model.addAttribute("error", "La edad del participante no cumple con el mínimo requerido.");
            return "participante/verDetalleCarrera";
        }

        model.addAttribute("inscripcion", inscripcion);
        return "participante/formInscripcion";
    }


    @RequestMapping(value = "/inscripcion", method = RequestMethod.POST)
    public String procesarInscripcion(@ModelAttribute("inscripcion") Inscripcion inscripcion,
                                      HttpSession session, Model model) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";
        inscripcion.setNumFederado(user.getNumFederado());
        inscripcion.setFechaInscripcion(LocalDate.now());

        FichaClub fichaClub = fichaClubDao.getFichaClubByNumFederado(user.getNumFederado());
        if (fichaClub == null) {
            model.addAttribute("error", "No se encontró ficha de club para el usuario.");
            return "error";
        }
        inscripcion.setAnyo(fichaClub.getAnyo());
        Carrera carrera = carreraDao.getCarrera(inscripcion.getIdCarrera());
        int ultimoDorsal = inscripcionDao.getUltimoDorsalParaCarrera(carrera.getIdCarrera());
        int dorsal = ultimoDorsal+1;
        inscripcion.setDorsal(dorsal);
        try {
            inscripcionDao.addInscripcion(inscripcion);
        } catch (Exception e) {

        }
        Inscripcion inscripcionGuardada = inscripcionDao.getUltimaInscripcionPorFederado(user.getNumFederado());
        Participante participante = participanteDao.getParticipante(user.getNumFederado());

        Competicion competicion = competicionDao.getCompeticion(carrera.getIdCompeticion());
        model.addAttribute("nombreCarrera", carrera.getRuta());
        model.addAttribute("idInscripcion", inscripcionGuardada.getIdInscripcion());
        model.addAttribute("inscripcion", inscripcionGuardada);
        model.addAttribute("fecha", competicion.getFechaRecogidaDorsal());
        model.addAttribute("hora", competicion.getHoraRecogidaDorsal());

        try {
            byte[] pdf = PdfGenerator.generarConfirmacionInscripcion(
                    inscripcionGuardada, carrera, competicion, participante,
                    competicion.getFechaRecogidaDorsal(), competicion.getHoraRecogidaDorsal());

            System.out.println("PDF generado. Tamaño: " + (pdf != null ? pdf.length : 0));
            System.out.println("Enviando correo a: " + participante.getEmail());

            emailService.enviarConfirmacionInscripcion(
                    participante.getEmail(), pdf, "confirmacion_inscripcion.pdf");

            System.out.println("Correo enviado correctamente.");
        } catch (Exception e) {
            System.err.println("Error al enviar el correo:");
            e.printStackTrace();  // Aquí se mostrará el error real
        }

        return "participante/confirmacion";

    }

    @RequestMapping("/confirmacion")
    public String mostrarConfirmacion() {
        return "participante/confirmacion";
    }

    // Muestra una lista de futuras competiciones en las que el usuario está inscrito.
    @RequestMapping("/proximas")
    public String verProximasCompeticiones(
            HttpSession session,
            Model model,
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String fechaDesde,
            @RequestParam(required = false) String fechaHasta
    ) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        String ficha = user.getNumFederado();
        List<Inscripcion> inscripciones = inscripcionDao.getInscripcionesPorFederado(ficha);
        List<Map<String, Object>> datos = new ArrayList<>();

        LocalDate fechaInicio = (fechaDesde != null && !fechaDesde.isEmpty()) ? LocalDate.parse(fechaDesde) : null;
        LocalDate fechaFin = (fechaHasta != null && !fechaHasta.isEmpty()) ? LocalDate.parse(fechaHasta) : null;

        boolean hayErrorFechas = (fechaInicio != null && fechaFin != null && fechaFin.isBefore(fechaInicio));
        if (hayErrorFechas) {
            model.addAttribute("errorFecha", "La fecha de fin no puede ser anterior a la fecha de inicio.");
        }

        for (Inscripcion inscripcion : inscripciones) {
            Carrera carrera = carreraDao.getCarrera(inscripcion.getIdCarrera());
            Competicion competicion = competicionDao.getCompeticion(carrera.getIdCompeticion());
            LocalDate fechaCelebracion = competicion.getFechaCelebracion();

            // Solo futuras competiciones
            if (!fechaCelebracion.isAfter(LocalDate.now())) continue;

            // Solo aplicar filtros si NO hay error
            if (!hayErrorFechas) {
                if (nombre != null && !nombre.isEmpty() &&
                        !carrera.getRuta().toLowerCase().contains(nombre.toLowerCase())) {
                    continue;
                }

                if (fechaInicio != null && fechaCelebracion.isBefore(fechaInicio)) {
                    continue;
                }

                if (fechaFin != null && fechaCelebracion.isAfter(fechaFin)) {
                    continue;
                }
            }

            Map<String, Object> info = new HashMap<>();
            info.put("inscripcion", inscripcion);
            info.put("nombreCarrera", carrera.getRuta());
            info.put("fecha", fechaCelebracion);
            datos.add(info);
        }

        Map<String, String> filtros = new HashMap<>();
        filtros.put("nombre", nombre != null ? nombre : "");
        filtros.put("fechaDesde", fechaDesde != null ? fechaDesde : "");
        filtros.put("fechaHasta", fechaHasta != null ? fechaHasta : "");

        model.addAttribute("datosInscripciones", datos);
        model.addAttribute("filtros", filtros);

        return "participante/proximasCompeticiones";
    }




    // Elimina la inscripción correspondiente al ID recibido.
    // Luego redirige al listado de próximas competiciones.

    @GetMapping("/eliminarInscripcion/{id}")
    public String eliminarInscripcion(@PathVariable int id, Model model, HttpSession session) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Inscripcion inscripcion = inscripcionDao.getInscripcion(id);
        Carrera carrera = carreraDao.getCarrera(inscripcion.getIdCarrera());
        Competicion competicion = competicionDao.getCompeticion(carrera.getIdCompeticion());

        model.addAttribute("inscripcion", inscripcion);
        model.addAttribute("carrera", carrera);
        model.addAttribute("competicion", competicion);

        return "participante/confEliminarInscripcion";
    }


    @PostMapping("/eliminarInscripcion/{id}")
    public String eliminarInscripcion(@PathVariable int id, HttpSession session) {

        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        inscripcionDao.deleteInscripcion(id);

        return "redirect:/participante/eliminacionExitosa";
    }

    // Muestra los resultados personales del usuario (sin posición).
    // Calcula la posición de cada carrera manualmente en Java y la añade al modelo.
    @RequestMapping(value = "/resultados", method = RequestMethod.GET)
    public String verMisResultados(
            HttpSession session,
            Model model,
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String fechaDesde,
            @RequestParam(required = false) String fechaHasta,
            @RequestParam(required = false) String orden
    ) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<Map<String, Object>> resultados = inscripcionDao.getMisResultadosSinPosicion(user.getNumFederado());

        LocalDate fechaInicio = (fechaDesde != null && !fechaDesde.isEmpty()) ? LocalDate.parse(fechaDesde) : null;
        LocalDate fechaFin = (fechaHasta != null && !fechaHasta.isEmpty()) ? LocalDate.parse(fechaHasta) : null;

        boolean hayErrorFechas = (fechaInicio != null && fechaFin != null && fechaFin.isBefore(fechaInicio));
        if (hayErrorFechas) {
            model.addAttribute("errorFecha", "La fecha de fin no puede ser anterior a la fecha de inicio.");
        }

        // Solo aplicar filtros si no hay error en las fechas
        if (!hayErrorFechas) {
            resultados.removeIf(r -> {
                LocalDate fecha = (LocalDate) r.get("fecha");
                String nombreCarrera = (String) r.get("nombreCarrera");

                if (nombre != null && !nombre.isEmpty() &&
                        !nombreCarrera.toLowerCase().contains(nombre.toLowerCase())) {
                    return true;
                }
                if (fechaInicio != null && fecha.isBefore(fechaInicio)) {
                    return true;
                }
                if (fechaFin != null && fecha.isAfter(fechaFin)) {
                    return true;
                }
                return false;
            });
        }

        // Calcular posiciones
        for (Map<String, Object> resultado : resultados) {
            int idCarrera = (int) resultado.get("idCarrera");
            String tiempoMeta = (String) resultado.get("tiempoMeta");
            int posicion = inscripcionDao.getPosicionDelUsuarioEnCarrera(idCarrera, tiempoMeta);
            resultado.put("posicion", posicion);
        }

        // Ordenar resultados
        if ("fecha".equals(orden)) {
            resultados.sort((a, b) -> ((LocalDate) a.get("fecha")).compareTo((LocalDate) b.get("fecha")));
        } else if ("tiempo".equals(orden)) {
            resultados.sort((a, b) -> {
                String t1 = (String) a.get("tiempoMeta");
                String t2 = (String) b.get("tiempoMeta");
                return t1.compareTo(t2); // Suponiendo formato HH:mm:ss
            });
        }

        // Mantener filtros en el formulario
        Map<String, String> filtros = new HashMap<>();
        filtros.put("nombre", nombre != null ? nombre : "");
        filtros.put("fechaDesde", fechaDesde != null ? fechaDesde : "");
        filtros.put("fechaHasta", fechaHasta != null ? fechaHasta : "");
        filtros.put("orden", orden != null ? orden : "");

        model.addAttribute("resultados", resultados);
        model.addAttribute("filtros", filtros);

        return "participante/carrerasPasadas";
    }



    // Muestra los pasos (puntos de control) que registró el usuario durante una carrera.
    // Usa el ID de inscripción para recuperar los datos.


    @RequestMapping("/verPasos/{idInscripcion}")
    public String verPasos(@PathVariable int idInscripcion, Model model) {
        List<Map<String, Object>> registros = inscripcionDao.getRegistroPasosPorInscripcion(idInscripcion);
        model.addAttribute("registros", registros);
        return "participante/verPasos";
    }

    // Muestra los detalles técnicos de una carrera individual.
    // También verifica si el usuario ya está inscrito y si la inscripción sigue abierta.

    @RequestMapping("/carrera/{idCarrera}")
    public String verDetalleCarrera(@PathVariable int idCarrera, HttpSession session, Model model) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        Carrera carrera = carreraDao.getCarrera(idCarrera);
        Competicion competicion = competicionDao.getCompeticion(carrera.getIdCompeticion());

        boolean yaInscrito = false;
        boolean puedeInscribirse = false;

        if (user != null && "atleta".equalsIgnoreCase(user.getRol())) {
            yaInscrito = inscripcionDao.getInscripcionesPorFederado(user.getNumFederado()).stream()
                    .anyMatch(i -> i.getIdCarrera() == idCarrera);

            puedeInscribirse = !LocalDate.now().isBefore(competicion.getFechaInicioInscripciones()) &&
                    !LocalDate.now().isAfter(competicion.getFechaFinInscripciones());
        }

        model.addAttribute("carrera", carrera);
        model.addAttribute("yaInscrito", yaInscrito);
        model.addAttribute("puedeInscribirse", puedeInscribirse);
        model.addAttribute("usuarioLogueado", user != null);
        model.addAttribute("esAtleta", user != null && "atleta".equalsIgnoreCase(user.getRol()));
        model.addAttribute("idCompeticion", competicion.getIdCompeticion());
        model.addAttribute("competicion", competicion);
        return "participante/verDetalleCarrera";
    }


    // Muestra una tabla con todas las carreras finalizadas que tienen resultados disponibles.
    @RequestMapping("/resultadosGenerales")
    public String verCompeticionesFinalizadasConResultados(HttpSession session, Model model) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        model.addAttribute("user", user);
        return "participante/resultadosGenerales"; // esta será la vista con los 2 botones
    }

    @RequestMapping("/resultadosCompeticion/{idCompeticion}")
    public String verResultadosPorCompeticion(@PathVariable int idCompeticion, Model model) {
        Competicion competicion = competicionDao.getCompeticion(idCompeticion);
        List<Carrera> carreras = carreraDao.getCarrerasPorCompeticion(idCompeticion);

        List<Carrera> carrerasConResultados = new ArrayList<>();
        LocalDate hoy = LocalDate.now();

        for (Carrera carrera : carreras) {
            boolean tieneResultados = inscripcionDao.carreraTieneResultados(carrera.getIdCarrera());
            boolean esPasada = competicion.getFechaCelebracion().isBefore(hoy);

            if (tieneResultados && esPasada) {
                carrerasConResultados.add(carrera);
            }
        }

        model.addAttribute("competicion", competicion);
        model.addAttribute("carreras", carrerasConResultados);

        return "participante/resultadosCarrerasPorCompeticion";
    }




    @RequestMapping("/resultadosCarrera/{idCarrera}")
    public String verResultadosCarrera(@PathVariable int idCarrera, Model model) {
        List<Map<String, Object>> clasificacion = inscripcionDao.getResultadosCarrera(idCarrera);
        model.addAttribute("clasificacion", clasificacion);
        return "participante/resultadosCarrera";
    }

    @RequestMapping("/listaParticipantes/{idCarrera}")
    public String verListaParticipantes(@PathVariable int idCarrera, Model model) {
        List<Map<String, Object>> lista = participanteDao.getParticipantesCarrera(idCarrera);
        model.addAttribute("lista", lista);
        return "participante/listaParticipantes";
    }

    @RequestMapping("/descargarPDF/{idInscripcion}")
    public ResponseEntity<byte[]> descargarPDF(@PathVariable int idInscripcion) throws Exception {
        // 1. Obtener inscripción
        Inscripcion inscripcion = inscripcionDao.getInscripcion(idInscripcion);
        if (inscripcion == null) {
            return ResponseEntity.notFound().build();
        }

        // 2. Obtener carrera, competición y participante
        Carrera carrera = carreraDao.getCarrera(inscripcion.getIdCarrera());
        Competicion competicion = competicionDao.getCompeticion(carrera.getIdCompeticion());
        Participante participante = participanteDao.getParticipante(inscripcion.getNumFederado());
        LocalDate fecha= competicion.getFechaRecogidaDorsal();
        LocalTime hora = competicion.getHoraRecogidaDorsal();

        // 3. Generar el PDF
        byte[] pdf = PdfGenerator.generarConfirmacionInscripcion(
                inscripcion,
                carrera,
                competicion,
                participante,
                fecha,
                hora
        );

        // 4. Preparar la respuesta para descargar el archivo
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", "comprobante_inscripcion.pdf");

        return new ResponseEntity<>(pdf, headers, HttpStatus.OK);
    }

    @RequestMapping(value = "/pagoSimulado", method = RequestMethod.POST)
    public String simularPago(@ModelAttribute("inscripcion") Inscripcion inscripcion, Model model) {
        Carrera carrera = carreraDao.getCarrera(inscripcion.getIdCarrera());
        Competicion competicion = competicionDao.getCompeticion(carrera.getIdCompeticion());

        model.addAttribute("inscripcion", inscripcion);
        model.addAttribute("carrera", carrera.getRuta());             // Pasamos el objeto completo
        model.addAttribute("competicion", competicion.getNombre()); // También el objeto completo
        model.addAttribute("fechaCelebracion", competicion.getFechaCelebracion());
        return "participante/pagoSimulado";
    }
    @GetMapping("/eliminacionExitosa")
    public String mostrarMensajeEliminacionExitosa() {
        return "participante/eliminacionExitosa";
    }

    @GetMapping("/resultados/en-vivo")
    public String verCompeticionesEnVivo(HttpSession session, Model model) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        List<Competicion> enVivo = competicionDao.getCompeticionesEnVivo();
        model.addAttribute("competiciones", enVivo);
        model.addAttribute("user", user);
        return "participante/resultadosEnVivo";
    }


    @GetMapping("/resultados/pasados")
    public String verCompeticionesPasadas(HttpSession session, Model model) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        List<Competicion> pasadas = competicionDao.getCompeticionesFinalizadasConResultados(); // ya lo tienes
        model.addAttribute("competiciones", pasadas);
        model.addAttribute("user", user);
        return "participante/resultadosPasados";
    }

    @RequestMapping("/resultadosEnVivo/{idCompeticion}")
    public String verResultadosEnVivo(@PathVariable int idCompeticion, Model model) {
        Competicion competicion = competicionDao.getCompeticion(idCompeticion);
        List<Carrera> carreras = carreraDao.getCarrerasPorCompeticion(idCompeticion);

        List<Carrera> carrerasHoy = new ArrayList<>();
        LocalDate hoy = LocalDate.now();

        for (Carrera carrera : carreras) {
            if (competicion.getFechaCelebracion().isEqual(hoy)) {
                carrerasHoy.add(carrera);
            }
        }

        model.addAttribute("competicion", competicion);
        model.addAttribute("carreras", carrerasHoy);

        return "participante/enVivo";
    }




}

