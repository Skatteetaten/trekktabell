package no.skatteetaten.fastsetting.formueinntekt.forskudd.trekkrutine2027;

public class Skatteberegning {

    static long beregnSkatt(SkatteberegningInnstillinger innstillinger, long personInntektAar) {
        return beregnSkattAvAlminneligInntekt(innstillinger, personInntektAar)
            + beregnTrinnskatt(personInntektAar)
            + beregnTrygdeavgift(innstillinger, personInntektAar);
    }

    private static long beregnSkattAvAlminneligInntekt(SkatteberegningInnstillinger innstillinger, long personInntektAar) {
        long alminneligInntektAar = Math.max(
            personInntektAar - beregnSumFradrag(innstillinger, personInntektAar),
            0
        );
        double aktuellSats = innstillinger.tiltakssone()
            ? Konstanter.SKATT_ALMINNELIG_INNTEKT_TILTAKSSONE
            : Konstanter.SKATT_ALMINNELIG_INNTEKT_VANLIG;
        return Math.round(alminneligInntektAar * aktuellSats);
    }

    private static long beregnTrinnskatt(double personInntektAar) {
        if (personInntektAar < Konstanter.TRINN1) {
            return 0L;
        }

        if (personInntektAar < Konstanter.TRINN2) {
            return beregnTrinnskattHvisInntektUnderTrinn2(personInntektAar);
        }

        if (personInntektAar < Konstanter.TRINN3) {
            return beregnTrinnskattHvisInntektUnderTrinn3(personInntektAar);
        }

        if (personInntektAar < Konstanter.TRINN4) {
            return beregnTrinnskattHvisInntektUnderTrinn4(personInntektAar);
        }

        if (personInntektAar < Konstanter.TRINN5) {
            return beregnTrinnskattHvisInntektUnderTrinn5(personInntektAar);
        }
        return beregnTrinnskattHvisInntektOverTrinn5(personInntektAar);
    }

    private static long beregnTrinnskattHvisInntektUnderTrinn2(double personInntektAar) {
        return Math.round((personInntektAar - Konstanter.TRINN1) * Konstanter.PROSENT_TRINN1);
    }

    private static long beregnTrinnskattHvisInntektUnderTrinn3(double personInntektAar) {
        return Math.round(((Konstanter.TRINN2 - Konstanter.TRINN1) * Konstanter.PROSENT_TRINN1)
                + ((personInntektAar - Konstanter.TRINN2) * Konstanter.PROSENT_TRINN2));
    }

    private static long beregnTrinnskattHvisInntektUnderTrinn4(double personInntektAar) {
        return Math.round(((Konstanter.TRINN2 - Konstanter.TRINN1) * Konstanter.PROSENT_TRINN1)
                + ((Konstanter.TRINN3 - Konstanter.TRINN2) * Konstanter.PROSENT_TRINN2)
                + ((personInntektAar - Konstanter.TRINN3) * Konstanter.PROSENT_TRINN3));
    }

    private static long beregnTrinnskattHvisInntektUnderTrinn5(double personInntektAar) {
        return Math.round(((Konstanter.TRINN2 - Konstanter.TRINN1) * Konstanter.PROSENT_TRINN1)
            + ((Konstanter.TRINN3 - Konstanter.TRINN2) * Konstanter.PROSENT_TRINN2)
            + ((Konstanter.TRINN4 - Konstanter.TRINN3) * Konstanter.PROSENT_TRINN3)
            + ((personInntektAar - Konstanter.TRINN4) * Konstanter.PROSENT_TRINN4));
    }

    private static long beregnTrinnskattHvisInntektOverTrinn5(double personInntektAar) {
        return Math.round(((Konstanter.TRINN2 - Konstanter.TRINN1) * Konstanter.PROSENT_TRINN1)
                + ((Konstanter.TRINN3 - Konstanter.TRINN2) * Konstanter.PROSENT_TRINN2)
                + ((Konstanter.TRINN4 - Konstanter.TRINN3) * Konstanter.PROSENT_TRINN3)
                + ((Konstanter.TRINN5 - Konstanter.TRINN4) * Konstanter.PROSENT_TRINN4)
                + ((personInntektAar - Konstanter.TRINN5) * Konstanter.PROSENT_TRINN5));
    }

    static long beregnTrygdeavgift(SkatteberegningInnstillinger innstillinger, double personInntektAar) {
        if (personInntektAar < Konstanter.AVG_FRI_TRYGDEAVGIFT) {
            return 0L;
        }

        double aktuellSatsTrygdeavgift = switch (innstillinger.trygdeavgiftsplikt()) {
            case NORMAL -> Konstanter.HOY_TRYGDEAVG_PROSENT;
            case LAV -> Konstanter.LAV_TRYGDEAVG_PROSENT;
            case INGEN -> 0.0;
        };

        return Math.round(Math.min(
            personInntektAar * aktuellSatsTrygdeavgift,
            Math.max(personInntektAar -  Konstanter.AVG_FRI_TRYGDEAVGIFT, 0) * Konstanter.TRYGDE_PROSENT
        ));
    }

    static long beregnSumFradrag(SkatteberegningInnstillinger innstillinger, long personInntektAar) {
        return beregnMinsteFradrag(innstillinger, personInntektAar)
            + innstillinger.tabellFradrag()
            + beregnStandardFradrag(innstillinger, personInntektAar)
            + beregnSjoFradrag(innstillinger, personInntektAar)
            + (innstillinger.tiltakssone() ? Konstanter.PERSONFRADRAG_FINNMARK : Konstanter.PERSONFRADRAG);
    }

    static long beregnMinsteFradrag(SkatteberegningInnstillinger innstillinger, long personInntektAar) {
        return innstillinger.sjoemannsfradrag()
            ? beregnMinstefradragSjo(personInntektAar)
            : beregnMinstefradragVanlig(personInntektAar);
    }

    public static long beregnMinstefradragVanlig(long personInntektAar) {
        return Math.min(
            Math.round(personInntektAar * Konstanter.ANV_MINSTE_FRAD_PROSENT),
            Konstanter.MAX_ANV_MINSTE_FRADRAG
        );
    }

    public static long beregnMinstefradragSjo(long personInntektAar) {
        return Math.min(
            Math.round(personInntektAar * Konstanter.MINSTE_FRAD_PROSENT),
            Konstanter.MAX_MINSTE_FRADRAG
        );
    }

    static long beregnStandardFradrag(SkatteberegningInnstillinger innstillinger, long personInntektAar) {
        if (!innstillinger.standardfradrag()) {
            return 0L;
        }

        return Math.min(
            Math.round(personInntektAar * Konstanter.STFRADRAG_PROSENT),
            Konstanter.MAX_STFRADRAG
        );
    }

    static long beregnSjoFradrag(SkatteberegningInnstillinger innstillinger, long personInntektAar) {
        if  (!innstillinger.sjoemannsfradrag()) {
            return 0L;
        }

        return Math.min(
            Math.round(personInntektAar * Konstanter.SJO_PROSENT),
            Konstanter.MAX_SJO_FRADRAG
        );
    }

}
