package model;

public enum FactorForma {
    ATX("ATX"),
    EATX("EATX"),
    MICROATX("MicroATX"),
    MINIITX("Mini-ITX"),
    SFF("Slim Form Factor");

    private final String etiqueta;

    FactorForma(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}