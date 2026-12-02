package no.skatteetaten.fastsetting.formueinntekt.forskudd.trekkrutine2027;

public class Konstanter {

    private static double prosent(double d) {
        return d / 100.0;
    }

    static final long
            PERSONFRADRAG = 121_155L, // Personfradrag
            PERSONFRADRAG_FINNMARK = 166_155, // Personfradrag + finnmarksfradrag
            TRINN1 = 235_150L,
            TRINN2 = 331_050L,
            TRINN3 = 754_050L,
            TRINN4 = 1_019_300L,
            TRINN5 = 1_525_900L,
            AVG_FRI_TRYGDEAVGIFT = 99_650L,
            MAX_STFRADRAG = 40_000L,
            MAX_ANV_MINSTE_FRADRAG = 87_604L, // Lønn 99 550 * 0.88
            MAX_MINSTE_FRADRAG = 99_550L,
            MAX_SJO_FRADRAG = 88_600L;

    static final double
            PROSENT_TRINN1 = prosent(1.7),
            PROSENT_TRINN2 = prosent(4.0),
            PROSENT_TRINN3 = prosent(13.7),
            PROSENT_TRINN4 = prosent(16.9),
            PROSENT_TRINN5 = prosent(17.9),
            SKATT_ALMINNELIG_INNTEKT_VANLIG = prosent(22.0),
            SKATT_ALMINNELIG_INNTEKT_TILTAKSSONE = prosent(18.5),
            TRYGDE_PROSENT = prosent(25.0),
            LAV_TRYGDEAVG_PROSENT = prosent(5.1),
            HOY_TRYGDEAVG_PROSENT = prosent(7.5),
            ANV_MINSTE_FRAD_PROSENT = prosent(40.48),
            MINSTE_FRAD_PROSENT = prosent(46.0),
            STFRADRAG_PROSENT = prosent(10.0),
            SJO_PROSENT = prosent(30.0);

}
