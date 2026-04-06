package es.uji.ei1027.cursesmuntanya.model;

public class Promotor {
    private String idPromotor;

    public Promotor() {
    }

    public Promotor(String idPromotor) {
        this.idPromotor = idPromotor;
    }

    public String getIdPromotor() {
        return idPromotor;
    }

    public void setIdPromotor(String idPromotor) {
        this.idPromotor = idPromotor;
    }

    @Override
    public String toString() {
        return "Promotor{" +
                "idPromotor='" + idPromotor + '\'' +
                '}';
    }
}
