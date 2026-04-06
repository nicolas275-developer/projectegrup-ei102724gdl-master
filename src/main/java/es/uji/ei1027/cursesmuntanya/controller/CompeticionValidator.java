package es.uji.ei1027.cursesmuntanya.controller;

import es.uji.ei1027.cursesmuntanya.model.Competicion;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import java.time.LocalDate;

public class CompeticionValidator implements Validator {

    @Override
    public boolean supports(Class<?> cls) {
        return Competicion.class.equals(cls);
    }

    @Override
    public void validate(Object obj, Errors errors){
        Competicion competicion = (Competicion) obj;

        if (competicion.getFechaInicioInscripciones().isAfter(competicion.getFechaFinInscripciones())){
            errors.rejectValue("fechaFinInscripciones", "obligatorio", "El fin de inscripciones debe ser más tarde o igual que el de inicio.");
        }

        if (competicion.getFechaFinInscripciones().isAfter(competicion.getFechaCelebracion())){
            errors.rejectValue("fechaCelebracion", "obligatorio", "La fecha de celebración debe ser más tarde o igual que la de fin de inscripciones.");
        }
        if (competicion.getFechaRecogidaDorsal() != null &&
                competicion.getFechaCelebracion() != null &&
                (competicion.getFechaFinInscripciones().isAfter(competicion.getFechaRecogidaDorsal()) ||
                competicion.getFechaFinInscripciones().isEqual(competicion.getFechaRecogidaDorsal()) ||
                competicion.getFechaRecogidaDorsal().isAfter(competicion.getFechaCelebracion()))) {
            errors.rejectValue("fechaRecogidaDorsal", "invalida",
                    "La fecha de recogida debe ser anterior o igual a la fecha de la competición");
        }

        if(competicion.getFechaInicioInscripciones().isBefore(LocalDate.now())){
            errors.rejectValue("fechaCelebracion", "obligatorio", "La fecha de inicio de inscripciones no puede ser anterior a la de hoy");
        }
    }
}