package no.skatteetaten.fastsetting.formueinntekt.forskudd.trekkrutine2027;

public interface SkatteberegningInnstillinger {
    boolean standardfradrag();
    boolean tiltakssone();
    boolean sjoemannsfradrag();
    long tabellFradrag();
    Trygdeavgiftsplikt trygdeavgiftsplikt();
}
