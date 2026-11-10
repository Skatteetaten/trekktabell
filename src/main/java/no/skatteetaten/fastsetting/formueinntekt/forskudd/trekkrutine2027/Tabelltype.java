package no.skatteetaten.fastsetting.formueinntekt.forskudd.trekkrutine2027;

public enum Tabelltype {
    VANLIG,
    STANDARDFRADRAG,
    SJØ,
    FINNMARK,
    SPESIAL;

    public boolean standardfradrag() {
        return this == STANDARDFRADRAG || this == SJØ || this == FINNMARK;
    }

    boolean tiltakssone() {
        return this == FINNMARK;
    }

    boolean sjoemannsfradrag() {
        return this == SJØ;
    }
}
