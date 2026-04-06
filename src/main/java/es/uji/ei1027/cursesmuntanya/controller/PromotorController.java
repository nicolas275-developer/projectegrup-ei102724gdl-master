package es.uji.ei1027.cursesmuntanya.controller;

import es.uji.ei1027.cursesmuntanya.dao.*;
import es.uji.ei1027.cursesmuntanya.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BeanPropertyBindingResult;
import org.springframework.validation.BindingResult;
import org.springframework.validation.DataBinder;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

@Controller
@RequestMapping("/promotor")
public class PromotorController {
    @Autowired
    private InscripcionDao inscripcionDao;
    @Autowired
    private CompeticionDao competicionDao;
    @Autowired
    private CarreraDao carreraDao;
    @Autowired
    private PuntoDeControlDao puntoDeControlDao;

    @Autowired
    private RegistroTiempoDao registroTiempoDao;

    @RequestMapping("/areaPromotor")
    public String areaPromotor(HttpSession session, Model model) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute("nombrePromotor", user.getUsername());

        List<String> imagenesCarrusel = Arrays.asList("/img/corredor.jpg", "/img/corredor2.jpg", "/img/corredor3.jpg", "/img/corredor4.jpg");
        model.addAttribute("imagenesCarrusel", imagenesCarrusel);
        return "promotor/areaPromotor";
    }


    @RequestMapping(value = {"/competicion/crear", "/competicion/{id}/modificar"}, method = RequestMethod.GET)
    public String mostrarFormularioCompeticion(@PathVariable(required = false) Integer id,
                                               HttpSession session, Model model) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Competicion competicion;
        if (id != null) {
            competicion = competicionDao.getCompeticion(id);
        } else {
            competicion = new Competicion();
            competicion.setCodigoPromotor(user.getUsername());
        }

        model.addAttribute("competicion", competicion);
        return "promotor/formCompeticion";
    }

    @RequestMapping(value = "/competicion", method = RequestMethod.POST)
    public String procesarCompeticion(@ModelAttribute("competicion") Competicion competicion, BindingResult br,
                                      HttpSession session, Model model) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        competicion.setCodigoPromotor(user.getUsername());

        CompeticionValidator cv = new CompeticionValidator();
        cv.validate(competicion, br);

        if (competicionDao.existeCompeticionNombre(competicion.getNombre(), competicion.getIdCompeticion())) {
            br.rejectValue("nombre", "duplicado", "Ya existe una competición con ese nombre.");
        }

        if (br.hasErrors()) {
            return "promotor/formCompeticion";
        }

        boolean esNueva = competicion.getIdCompeticion() == 0;

        if (esNueva) {
            competicionDao.addCompeticion(competicion);
        } else {
            competicionDao.updateCompeticion(competicion);
        }

        model.addAttribute("nombreCompeticion", competicion.getNombre());
        model.addAttribute("accion", esNueva ? "creada" : "modificada");

        return "promotor/confCompeticion";
    }




    @RequestMapping("/competicion/{tipo}")
    public String verCompeticionesFiltradas(
            @PathVariable String tipo,
            @RequestParam(required = false) String nombre,
            @RequestParam(required = false) String fechaDesde,
            @RequestParam(required = false) String fechaHasta,
            HttpSession session, Model model) {

        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        String codigo = user.getUsername();
        List<Competicion> competiciones = competicionDao.getCompeticionesPromotor(codigo);
        List<Competicion> datos = new ArrayList<>();

        LocalDate hoy = LocalDate.now();
        LocalDate fechaInicio = (fechaDesde != null && !fechaDesde.isEmpty()) ? LocalDate.parse(fechaDesde) : null;
        LocalDate fechaFin = (fechaHasta != null && !fechaHasta.isEmpty()) ? LocalDate.parse(fechaHasta) : null;

        boolean hayErrorFechas = (fechaInicio != null && fechaFin != null && fechaFin.isBefore(fechaInicio));
        if (hayErrorFechas) {
            model.addAttribute("errorFecha", "La fecha de fin no puede ser anterior a la fecha de inicio.");
        }

        for (Competicion c : competiciones) {
            LocalDate inicio = c.getFechaInicioInscripciones();
            LocalDate fin = c.getFechaFinInscripciones();
            LocalDate celebracion = c.getFechaCelebracion();

            switch (tipo.toLowerCase()) {
                case "proximas":
                    if (!inicio.isAfter(hoy)) continue;
                    break;
                case "progresos":
                    if (hoy.isBefore(inicio) || hoy.isAfter(fin)) continue;
                    break;
                case "pasadas":
                    if (!celebracion.isBefore(hoy) && !celebracion.isEqual(hoy)) continue;
                    break;
                default:
                    continue;
            }

            // Solo aplicar filtros si no hay error en fechas
            if (!hayErrorFechas) {
                if (nombre != null && !nombre.isEmpty()
                        && !c.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                    continue;
                }

                if (fechaInicio != null && celebracion.isBefore(fechaInicio)) continue;
                if (fechaFin != null && celebracion.isAfter(fechaFin)) continue;
            }

            datos.add(c);
        }

        Map<String, String> filtros = new HashMap<>();
        filtros.put("nombre", nombre != null ? nombre : "");
        filtros.put("fechaDesde", fechaDesde != null ? fechaDesde : "");
        filtros.put("fechaHasta", fechaHasta != null ? fechaHasta : "");

        model.addAttribute("tipo", tipo.toLowerCase());
        model.addAttribute("competiciones", datos);
        model.addAttribute("user", user.getUsername());
        model.addAttribute("filtros", filtros);
        model.addAttribute("hoy", hoy);

        return "promotor/verCompeticiones";
    }





    @RequestMapping("/competicion/{tipo}/{id}/verCarreras")
    public String verCarreras(HttpSession session, Model model,
                              @PathVariable String tipo,
                              @PathVariable int id) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<Carrera> lista = carreraDao.getCarrerasPorCompeticion(id);
        Competicion competicion = competicionDao.getCompeticion(id);

        model.addAttribute("carreras", lista);
        model.addAttribute("competicion", competicion);
        model.addAttribute("tipo", tipo.toLowerCase());
        return "promotor/verCarreras";
    }


    // Muestra el formulario para crear una carrera
    @RequestMapping("/competicion/{id}/anadir")
    public String anadirCarrera(HttpSession session, Model model, @PathVariable int id) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Carrera carrera = new Carrera();
        carrera.setIdCompeticion(id); // Asociamos la carrera a la competición

        model.addAttribute("carrera", carrera);
        return "promotor/formCarrera";
    }

    @PostMapping("/carrera")
    public String procesarCarreraCompleta(@ModelAttribute Carrera carrera, BindingResult br,
                                          HttpSession session,
                                          Model model) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        CarreraValidator cv = new CarreraValidator();
        cv.validate(carrera, br);

        if (carreraDao.existeCarreraRuta(carrera.getRuta(), carrera.getIdCarrera())) {
            br.rejectValue("ruta", "duplicado", "Ya existe una carrera con esa ruta.");
        }

        if(br.hasErrors()){
            return "promotor/formCarrera";
        }

        boolean esNueva = carrera.getIdCarrera() == 0;

        if (esNueva) {
            carreraDao.addCarrera(carrera);
            return "redirect:/promotor/carrera/" + carrera.getIdCarrera() + "/nuevosPuntos";
        } else {
            // Modificación de carrera
            carreraDao.updateCarrera(carrera);
            puntoDeControlDao.deleteByCarrera(carrera.getIdCarrera());

            model.addAttribute("accion", "modificada");
            model.addAttribute("carrera", carrera);
            return "promotor/confCarrera";
        }
    }



    @RequestMapping("carrera/{id}/modificar")
    public String editarCarrera(@PathVariable int id, HttpSession session, Model model) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Carrera carrera = carreraDao.getCarrera(id);
        model.addAttribute("carrera", carrera);

        return "promotor/formCarrera"; // Reutilizamos el mismo formulario
    }



    @GetMapping("/carrera/{id}/eliminar")
    public String eliminarCarrera(@PathVariable int id, Model model, HttpSession session) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Carrera carrera = carreraDao.getCarrera(id);
        Competicion competicion = competicionDao.getCompeticion(carrera.getIdCompeticion());
        model.addAttribute("competicion", competicion);
        model.addAttribute("carrera", carrera);

        return "promotor/confEliminarCarrera";
    }


    @PostMapping("/carrera/{id}/eliminar")
    public String eliminarCarrera(@PathVariable int id, HttpSession session, Model model) {

        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Carrera carrera = carreraDao.getCarrera(id);
        int idCompeticion = carrera.getIdCompeticion();

        List<Inscripcion> ins = inscripcionDao.getInscripcionesCarrera(id);
        if (ins != null && !ins.isEmpty()) {
            model.addAttribute("error", "No se puede eliminar la carrera porque tiene inscripciones asociadas.");
            model.addAttribute("carrera", carrera);
            model.addAttribute("competicion", competicionDao.getCompeticion(idCompeticion));
            return "promotor/confEliminarCarrera";
        }


        List<PuntoDeControl> puntos = puntoDeControlDao.getPuntosDeCarrera(id);
        if (puntos != null && !puntos.isEmpty()) {
            model.addAttribute("error", "No se puede eliminar la carrera porque tiene puntos de control asociados.");
            model.addAttribute("carrera", carrera);
            model.addAttribute("competicion", competicionDao.getCompeticion(idCompeticion));
            return "promotor/confEliminarCarrera";
        }

        carreraDao.deleteCarrera(id);

        model.addAttribute("mensajeExito", "La carrera se ha eliminado correctamente.");
        return "promotor/eliminacionExitosaCarrera";

    }


    @GetMapping("/competicion/{id}/eliminar")
    public String eliminarCompeticion(@PathVariable int id, Model model, HttpSession session) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Competicion competicion = competicionDao.getCompeticion(id);
        model.addAttribute("competicion", competicion);

        return "promotor/confEliminarCompeticion";
    }


    @PostMapping("/competicion/{id}/eliminar")
    public String eliminarCompeticion(@PathVariable int id, HttpSession session, Model model) {

        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<Carrera> carreras = carreraDao.getCarrerasPorCompeticion(id);
        if (carreras != null && !carreras.isEmpty()) {
            model.addAttribute("error", "No se puede eliminar la competición porque tiene carreras asociadas.");
            model.addAttribute("competicion", competicionDao.getCompeticion(id));
            return "promotor/confEliminarCompeticion";
        }

        competicionDao.deleteCompeticion(id);

        model.addAttribute("mensajeExito", "✅ La competición se ha eliminado correctamente.");
        return "promotor/eliminacionExitosaCompeticion";
    }


    @RequestMapping("/carrera/{tipo}/{id}/inscritos")
    public String carreraInscritos(@PathVariable String tipo, @PathVariable int id, HttpSession session, Model model) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<Participante> federados = inscripcionDao.getInscritos(id);
        Carrera c = carreraDao.getCarrera(id);

        model.addAttribute("tipo", tipo);
        model.addAttribute("federados", federados);
        model.addAttribute("carrera", c);
        return "/promotor/verInscritos";
    }

    @RequestMapping("/carrera/{tipo}/{id}/detalles")
    public String verDetallesCarrera(HttpSession session, Model model, @PathVariable String tipo, @PathVariable int id) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Carrera carrera = carreraDao.getCarrera(id);

        model.addAttribute("tipo", tipo);
        model.addAttribute("carrera", carrera);
        return "promotor/verDetallesCarrera";
    }

    @GetMapping("/carrera/{id}/nuevosPuntos")
    public String mostrarFormularioNuevosPuntos(@PathVariable int id, Model model, HttpSession session) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Carrera carrera = carreraDao.getCarrera(id);
        model.addAttribute("carrera", carrera);
        model.addAttribute("puntos", new ArrayList<PuntoDeControl>());

        return "promotor/crearPuntos";
    }


    @PostMapping("/carrera/{id}/nuevosPuntos")
    public String procesarPuntosNuevaCarrera(@PathVariable int id,
                                             @RequestParam(required = false) List<Double> latitudes,
                                             @RequestParam(required = false) List<Double> longitudes,
                                             @RequestParam(required = false) List<String> nombres,
                                             @RequestParam(required = false) String accion,
                                             @RequestParam(required = false) Integer eliminar,
                                             Model model,
                                             HttpSession session) {

        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        // Inicializar validador
        PuntoDeControlValidator pv = new PuntoDeControlValidator();
        pv.setPuntoDeControlDao(puntoDeControlDao); // Inyección manual

        Carrera carrera = carreraDao.getCarrera(id);
        int idCompeticion = carrera.getIdCompeticion();

        // Recuperar o crear lista de puntos en sesión
        List<PuntoDeControl> puntos = (List<PuntoDeControl>) session.getAttribute("puntosSession");
        if (puntos == null) {
            puntos = new ArrayList<>();
        }

        // Reconstrucción desde formulario
        if (latitudes != null && longitudes != null && nombres != null) {
            puntos.clear();
            for (int i = 0; i < latitudes.size(); i++) {
                PuntoDeControl p = new PuntoDeControl();
                p.setLatitud(latitudes.get(i));
                p.setLongitud(longitudes.get(i));
                p.setNombre(nombres.get(i));
                puntos.add(p);
            }
        }

        // === GUARDAR ===
        if ("guardar".equals(accion)) {
            List<String> erroresGlobales = new ArrayList<>();
            Set<String> nombresUnicos = new HashSet<>();

            for (int i = 0; i < puntos.size(); i++) {
                PuntoDeControl punto = puntos.get(i);

                // Validación individual
                DataBinder binder = new DataBinder(punto);
                binder.addValidators(pv);
                binder.validate();
                BindingResult result = binder.getBindingResult();

                String nombreMostrado = (punto.getNombre() != null && !punto.getNombre().isBlank())
                        ? punto.getNombre()
                        : "Punto " + (i + 1);

                if (result.hasErrors()) {
                    for (ObjectError error : result.getAllErrors()) {
                        erroresGlobales.add(nombreMostrado + ": " + error.getDefaultMessage());
                    }
                }

                // Validación de duplicados en la misma lista
                String normalizado = (punto.getNombre() != null) ? punto.getNombre().trim().toLowerCase() : "";
                if (!normalizado.isEmpty() && !nombresUnicos.add(normalizado)) {
                    erroresGlobales.add(nombreMostrado + ": ya existe otro punto con este nombre");
                }
            }

            if (!erroresGlobales.isEmpty()) {
                model.addAttribute("carrera", carrera);
                model.addAttribute("puntos", puntos);
                model.addAttribute("errores", erroresGlobales);
                session.setAttribute("puntosSession", puntos);
                return "promotor/crearPuntos";
            }

            puntoDeControlDao.deleteByCarrera(id);
            for (PuntoDeControl p : puntos) {
                p.setIdCarrera(id);
                puntoDeControlDao.addPuntoDeControl(p);
            }

            session.removeAttribute("puntosSession");
            return "redirect:/promotor/competicion/proximas/" + idCompeticion + "/verCarreras";
        }

        if ("añadir".equals(accion)) {
            puntos.add(new PuntoDeControl());
        }

        // === ELIMINAR PUNTO ===
        if (eliminar != null && eliminar >= 0 && eliminar < puntos.size()) {
            puntos.remove(eliminar.intValue());
        }

        session.setAttribute("puntosSession", puntos);
        model.addAttribute("carrera", carrera);
        model.addAttribute("puntos", puntos);

        return "promotor/crearPuntos";
    }


    @RequestMapping("/carrera/{tipo}/{id}/puntos")
    public String verPuntosCarrera(HttpSession session, Model model, @PathVariable String tipo, @PathVariable int id) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<PuntoDeControl> puntos = carreraDao.getPuntosDeControl(id);
        Carrera c = carreraDao.getCarrera(id);

        model.addAttribute("carrera", c);
        model.addAttribute("puntos", puntos);
        model.addAttribute("tipo", tipo);

        return "promotor/verPuntos";
    }


    @GetMapping("/carrera/{tipo}/{idCarrera}/modificarPuntos")
    public String mostrarFormularioModificar(@PathVariable String tipo,
                                             @PathVariable int idCarrera,
                                             Model model,
                                             HttpSession session) {

        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Carrera carrera = carreraDao.getCarrera(idCarrera);
        List<PuntoDeControl> puntos = carreraDao.getPuntosDeControl(idCarrera);

        session.setAttribute("puntosSession", puntos);

        model.addAttribute("carrera", carrera);
        model.addAttribute("puntos", puntos);
        model.addAttribute("tipo", tipo);
        model.addAttribute("modo", "editar");

        return "promotor/crearPuntos";
    }




    @RequestMapping("/carrera/{tipo}/{id}/tiempos")
    public String mostrarInscripciones(HttpSession session, Model model, @PathVariable String tipo, @PathVariable int id) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<Inscripcion> inscripciones = inscripcionDao.getInscripcionesCarrera(id);
        Carrera c = carreraDao.getCarrera(id);

        // Para cada inscripción verificamos si ya tiene tiempos
        Map<Integer, Boolean> tieneTiempos = new HashMap<>();
        Map<Integer, String> tiemposMeta = new HashMap<>();

        for (Inscripcion ins : inscripciones) {
            List<RegistroTiempo> registros = registroTiempoDao.getRegistrosPorInscripcion(ins.getIdInscripcion());
            boolean tiene = registros != null && !registros.isEmpty();
            tieneTiempos.put(ins.getIdInscripcion(), tiene);
            if (tiene && ins.getTiempoMeta() != null) {
                tiemposMeta.put(ins.getIdInscripcion(), ins.getTiempoMeta().toString());
            }
        }

        model.addAttribute("tipo", tipo);
        model.addAttribute("carrera", c);
        model.addAttribute("inscripciones", inscripciones);
        model.addAttribute("tieneTiempos", tieneTiempos);
        model.addAttribute("tiemposMeta", tiemposMeta);

        return "promotor/inscripciones";
    }


    @GetMapping("/carrera/{tipo}/{idCarrera}/tiempos/{idInscripcion}/tiempos")
    public String mostrarFormularioTiempos(@PathVariable String tipo, @PathVariable int idCarrera,
                                           @PathVariable int idInscripcion,
                                           HttpSession session,
                                           Model model) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        Carrera carrera = carreraDao.getCarrera(idCarrera);
        List<PuntoDeControl> puntos = carreraDao.getPuntosDeControl(idCarrera);

        // Inicializa campos esperados por la vista
        List<String> tiemposVacios = new ArrayList<>();
        List<String> comentariosVacios = new ArrayList<>();
        List<String> erroresVacios = new ArrayList<>();
        for (int i = 0; i < puntos.size(); i++) {
            tiemposVacios.add("");
            comentariosVacios.add("");
            erroresVacios.add(null);
        }

        model.addAttribute("carrera", carrera);
        model.addAttribute("puntos", puntos);
        model.addAttribute("idInscripcion", idInscripcion);
        model.addAttribute("tipo", tipo);

        model.addAttribute("tiempos", tiemposVacios);
        model.addAttribute("comentarios", comentariosVacios);
        model.addAttribute("erroresTiempos", erroresVacios);
        model.addAttribute("tiempoMeta", "");
        model.addAttribute("errorMeta", null);

        return "promotor/introducirTiempos";
    }


    @GetMapping("/carrera/{tipo}/{idCarrera}/tiempos/{idInscripcion}/editar")
    public String mostrarFormularioEditar(@PathVariable String tipo, @PathVariable int idCarrera,
                                          @PathVariable int idInscripcion,
                                          Model model,
                                          HttpSession session) {
        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<PuntoDeControl> puntos = carreraDao.getPuntosDeControl(idCarrera);
        List<RegistroTiempo> registros = registroTiempoDao.getRegistrosPorInscripcion(idInscripcion);
        Inscripcion inscripcion = inscripcionDao.getInscripcion(idInscripcion);
        Carrera carrera = carreraDao.getCarrera(idCarrera);

        List<String> erroresTiempos = new ArrayList<>();
        for (int i = 0; i < puntos.size(); i++) {
            erroresTiempos.add(null);
        }

        model.addAttribute("puntos", puntos);
        model.addAttribute("registros", registros);
        model.addAttribute("tiempoMeta", inscripcion.getTiempoMeta());
        model.addAttribute("carrera", carrera);
        model.addAttribute("idInscripcion", idInscripcion);
        model.addAttribute("tipo", tipo);
        model.addAttribute("erroresTiempos", erroresTiempos);
        model.addAttribute("errorMeta", null);

        return "promotor/editarTiempos";
    }




    @PostMapping("/carrera/{tipo}/{idCarrera}/tiempos/{idInscripcion}/guardar")
    public String guardarTiempos(
            @PathVariable String tipo,
            @PathVariable int idCarrera,
            @PathVariable int idInscripcion,
            @RequestParam("tiempos") List<String> tiemposStr,
            @RequestParam("comentarios") List<String> comentarios,
            @RequestParam("tiempoMeta") String tiempoMetaStr,
            Model model,
            HttpSession session) {

        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<PuntoDeControl> puntos = carreraDao.getPuntosDeControl(idCarrera);
        List<String> erroresTiempos = new ArrayList<>();
        boolean tieneErrores = false;

        List<LocalTime> tiempos = new ArrayList<>();

        for (int i = 0; i < tiemposStr.size(); i++) {
            String tiempoTexto = tiemposStr.get(i);
            try {
                LocalTime t = LocalTime.parse(tiempoTexto);
                if (t.equals(LocalTime.MIDNIGHT)) {
                    erroresTiempos.add("Debe ser > 00:00:00");
                    tieneErrores = true;
                } else if (i > 0 && !t.isAfter(tiempos.get(i - 1))) {
                    erroresTiempos.add("Debe ser mayor que el tiempo anterior");
                    tieneErrores = true;
                } else {
                    erroresTiempos.add(null);
                    tiempos.add(t);
                }
            } catch (Exception e) {
                erroresTiempos.add("Formato inválido (hh:mm:ss)");
                tieneErrores = true;
            }
        }

        LocalTime tiempoMeta = null;
        String errorMeta = null;
        try {
            tiempoMeta = LocalTime.parse(tiempoMetaStr);
            if (tiempoMeta.equals(LocalTime.MIDNIGHT)) {
                errorMeta = "Debe ser > 00:00:00";
                tieneErrores = true;
            } else if (!tiempos.isEmpty() && !tiempoMeta.isAfter(tiempos.get(tiempos.size() - 1))) {
                errorMeta = "Debe ser mayor que el último tiempo intermedio";
                tieneErrores = true;
            }
        } catch (Exception e) {
            errorMeta = "Formato inválido (hh:mm:ss)";
            tieneErrores = true;
        }

        if (tieneErrores) {
            Carrera carrera = carreraDao.getCarrera(idCarrera);
            model.addAttribute("carrera", carrera);
            model.addAttribute("puntos", puntos);
            model.addAttribute("idInscripcion", idInscripcion);
            model.addAttribute("tipo", tipo);
            model.addAttribute("erroresTiempos", erroresTiempos);
            model.addAttribute("errorMeta", errorMeta);
            model.addAttribute("comentarios", comentarios);
            model.addAttribute("tiempos", tiemposStr);

            return "promotor/introducirTiempos";
        }

        for (int i = 0; i < puntos.size(); i++) {
            RegistroTiempo rt = new RegistroTiempo();
            rt.setIdInscripcion(idInscripcion);
            rt.setIdPuntoDeControl(puntos.get(i).getIdPuntoDeControl());
            rt.setTiempo(tiempos.get(i));
            rt.setComentarios(comentarios.get(i));
            rt.setIdCarrera(idCarrera);

            registroTiempoDao.addRegistroTiempo(rt);
        }

        Inscripcion ins = inscripcionDao.getInscripcion(idInscripcion);
        Inscripcion nueva = new Inscripcion();
        nueva.setIdInscripcion(idInscripcion);
        nueva.setNumFederado(ins.getNumFederado());
        nueva.setIdCarrera(ins.getIdCarrera());
        nueva.setAnyo(ins.getAnyo());
        nueva.setTiempoMeta(tiempoMeta);
        nueva.setFechaInscripcion(ins.getFechaInscripcion());

        inscripcionDao.updateInscripcion(nueva);

        return "redirect:/promotor/carrera/" + tipo + "/" + idCarrera + "/tiempos";
    }



    @PostMapping("/carrera/{tipo}/{idCarrera}/tiempos/{idInscripcion}/editar")
    public String editarTiempos(@PathVariable String tipo, @PathVariable int idCarrera,
                                @PathVariable int idInscripcion,
                                @RequestParam("tiempos") List<String> tiemposStr,
                                @RequestParam("comentarios") List<String> comentarios,
                                @RequestParam("tiempoMeta") String tiempoMetaStr,
                                Model model,
                                HttpSession session) {

        UserDetails user = (UserDetails) session.getAttribute("user");
        if (user == null) return "redirect:/login";

        List<RegistroTiempo> registros = registroTiempoDao.getRegistrosPorInscripcion(idInscripcion);
        List<LocalTime> tiempos = new ArrayList<>();
        List<String> erroresTiempos = new ArrayList<>();
        boolean tieneErrores = false;

        for (int i = 0; i < tiemposStr.size(); i++) {
            String tStr = tiemposStr.get(i);
            try {
                LocalTime t = LocalTime.parse(tStr);
                if (t.equals(LocalTime.MIDNIGHT)) {
                    erroresTiempos.add("Debe ser > 00:00:00");
                    tieneErrores = true;
                } else if (i > 0 && !t.isAfter(tiempos.get(i - 1))) {
                    erroresTiempos.add("Debe ser mayor que el anterior");
                    tieneErrores = true;
                } else {
                    erroresTiempos.add(null);
                    tiempos.add(t);
                }
            } catch (Exception e) {
                erroresTiempos.add("Formato inválido (hh:mm:ss)");
                tieneErrores = true;
            }
        }

        LocalTime tiempoMeta = null;
        String errorMeta = null;
        try {
            tiempoMeta = LocalTime.parse(tiempoMetaStr);
            if (tiempoMeta.equals(LocalTime.MIDNIGHT)) {
                errorMeta = "Debe ser > 00:00:00";
                tieneErrores = true;
            } else if (!tiempos.isEmpty() && !tiempoMeta.isAfter(tiempos.get(tiempos.size() - 1))) {
                errorMeta = "Debe ser mayor que el último tiempo";
                tieneErrores = true;
            }
        } catch (Exception e) {
            errorMeta = "Formato inválido (hh:mm:ss)";
            tieneErrores = true;
        }

        if (tieneErrores) {
            List<PuntoDeControl> puntos = carreraDao.getPuntosDeControl(idCarrera);
            Carrera carrera = carreraDao.getCarrera(idCarrera);

            model.addAttribute("puntos", puntos);
            model.addAttribute("registros", registros);
            model.addAttribute("comentarios", comentarios);
            model.addAttribute("tiempoMeta", tiempoMetaStr);
            model.addAttribute("carrera", carrera);
            model.addAttribute("idInscripcion", idInscripcion);
            model.addAttribute("tipo", tipo);
            model.addAttribute("erroresTiempos", erroresTiempos);
            model.addAttribute("errorMeta", errorMeta);

            return "promotor/editarTiempos";
        }

        for (int i = 0; i < registros.size(); i++) {
            RegistroTiempo rt = registros.get(i);
            rt.setTiempo(tiempos.get(i));
            rt.setComentarios(comentarios.get(i));
            registroTiempoDao.updateRegistroTiempo(rt);
        }

        Inscripcion ins = inscripcionDao.getInscripcion(idInscripcion);
        ins.setTiempoMeta(tiempoMeta);
        inscripcionDao.updateInscripcion(ins);

        return "redirect:/promotor/carrera/" + tipo + "/" + idCarrera + "/tiempos";
    }


    @RequestMapping("/carrera/{tipo}/{idCarrera}/resultados")
    public String verResultadosCarrera(@PathVariable int idCarrera, Model model) {
        List<Map<String, Object>> clasificacion = inscripcionDao.getResultadosCarrera(idCarrera);
        int idCompeticion = carreraDao.getCarrera(idCarrera).getIdCompeticion();
        model.addAttribute("idCompeticion", idCompeticion);
        model.addAttribute("clasificacion", clasificacion);
        return "promotor/resultadosCarrera";
    }

}
