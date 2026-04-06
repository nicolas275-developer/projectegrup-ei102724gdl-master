package es.uji.ei1027.cursesmuntanya.controller;

import es.uji.ei1027.cursesmuntanya.dao.PuntoDeControlDao;
import es.uji.ei1027.cursesmuntanya.model.PuntoDeControl;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

public class PuntoDeControlValidator implements Validator {

    private PuntoDeControlDao puntoDeControlDao;

    public void setPuntoDeControlDao(PuntoDeControlDao puntoDeControlDao) {
        this.puntoDeControlDao = puntoDeControlDao;
    }

    @Override
    public boolean supports(Class<?> cls) {
        return PuntoDeControl.class.equals(cls);
    }

    @Override
    public void validate(Object obj, Errors errors){
        PuntoDeControl pc = (PuntoDeControl) obj;

        if (pc.getLatitud() < -90 || pc.getLatitud() > 90) {
            errors.rejectValue("latitud", "obligatorio", "Latitud incorrecta");
        }

        if (pc.getLongitud() < -180 || pc.getLongitud() > 180) {
            errors.rejectValue("latitud", "obligatorio", "Longitud incorrecta");
        }

        boolean exists = puntoDeControlDao.existsByCarreraAndNombre(pc.getIdCarrera(), pc.getNombre());
        if (exists) {
            errors.rejectValue("nombre", "duplicado", "Ya existe un punto de control con este nombre");
        }

    }
}