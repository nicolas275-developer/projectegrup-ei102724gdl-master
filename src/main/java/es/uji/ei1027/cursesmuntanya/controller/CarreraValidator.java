package es.uji.ei1027.cursesmuntanya.controller;

import es.uji.ei1027.cursesmuntanya.dao.InscripcionDao;
import es.uji.ei1027.cursesmuntanya.dao.PuntoDeControlDao;
import es.uji.ei1027.cursesmuntanya.model.Carrera;
import es.uji.ei1027.cursesmuntanya.model.Inscripcion;
import es.uji.ei1027.cursesmuntanya.model.PuntoDeControl;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import java.util.List;

public class CarreraValidator implements Validator {

    private PuntoDeControlDao pc;
    private InscripcionDao inscripcion;


    @Override
    public boolean supports(Class<?> cls) {
        return Carrera.class.equals(cls);
    }

    @Override
    public void validate(Object obj, Errors errors){
        String s = "obligatorio";
        Carrera carrera = (Carrera) obj;


        if (carrera.getRuta().isEmpty()){
            errors.rejectValue("ruta", s,"La carrera necesita una ruta.");
        }
        if (carrera.getDistancia() <= 0){
            errors.rejectValue("distancia", s, "Distancia mínima: 100m.");
        }
        if (carrera.getElevacion() < 0){
            errors.rejectValue("elevacion", s, "La carrera necesita una elevacion.");
        }

        if (carrera.getEdadMinima() <= 0){
            errors.rejectValue("edadMinima", s, "Edad minima: 1 año.");
        }

    }
}
