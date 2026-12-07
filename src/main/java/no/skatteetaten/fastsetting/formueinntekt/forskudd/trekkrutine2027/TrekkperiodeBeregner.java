package no.skatteetaten.fastsetting.formueinntekt.forskudd.trekkrutine2027;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class TrekkperiodeBeregner {


    // Faktorene rundes at til 3 desimaler for at lønnsystem som vedlikeholder sin versjon av trekkrutinen i annet språk enn java,
    // skal kunne putte disse faktorene i tabeller.

    public record PeriodeFaktorer(double tilAarsloennFaktor, double antallPerioder) {}

    public static PeriodeFaktorer beregn(
        FeriepengeInnstillinger feriepengeInnstillinger,
        MaanederTrekk maanederTrekk,
        Periode periode
    ) {
        Ukedager antallUkedagerAar = antallUkedagerAar(feriepengeInnstillinger.antallFeriedager(), maanederTrekk);
        Ukedager antallDagerPeriode = antallUkedagerPeriode(periode);
        double andelFeriepenger = switch (maanederTrekk) {
            case TREKK_12_MAANEDER ->  0.0;
            case VANLIG_TREKKFRIE_FERIEPENGER_OG_HALV_SKATT_MAANED -> feriepengeInnstillinger.andelFeriepenger();
            case TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED -> 1.0 / 11; // dvs samme månedslønn trekkfri måned som vanlig månedslønn
        };

        boolean harHalvtTrekkMaaned = maanederTrekk != MaanederTrekk.TREKK_12_MAANEDER;

        double tilAarsloennFaktor = antallUkedagerAar.divider(antallDagerPeriode) * (1.0 + andelFeriepenger);
        Ukedager korrigeringHalvtTrekkDager = Ukedager.maaneder(harHalvtTrekkMaaned ? 0.5 : 0);
        double antallPerioder = antallUkedagerAar.minus(korrigeringHalvtTrekkDager).divider(antallDagerPeriode);
        return new PeriodeFaktorer(rundAvTil3Desimaler(tilAarsloennFaktor), rundAvTil3Desimaler(antallPerioder));
    }

    private static double rundAvTil3Desimaler(double verdi) {
        return BigDecimal.valueOf(verdi).setScale(3, RoundingMode.HALF_UP).doubleValue();
    }

    private static Ukedager antallUkedagerAar(double antallFeriedager, MaanederTrekk maanederTrekk) {
        Ukedager antallTrekkfrieDager = switch (maanederTrekk) {
            case VANLIG_TREKKFRIE_FERIEPENGER_OG_HALV_SKATT_MAANED -> Ukedager.ukedager(antallFeriedager);
            case TREKK_12_MAANEDER -> Ukedager.ukedager(0);
            case TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED -> Ukedager.maaneder(1);
        };
        return Ukedager.aar(1).minus(antallTrekkfrieDager);
    }

    private static Ukedager antallUkedagerPeriode(Periode periode) {
        return switch (periode) {
            case PERIODE_1_MAANED -> Ukedager.maaneder(1);
            case PERIODE_14_DAGER -> Ukedager.uker(2);
            case PERIODE_1_UKE -> Ukedager.uker(1);
            case PERIODE_4_DAGER -> Ukedager.ukedager(4);
            case PERIODE_3_DAGER -> Ukedager.ukedager(3);
            case PERIODE_2_DAGER -> Ukedager.ukedager(2);
            case PERIODE_1_DAG -> Ukedager.ukedager(1);
        };
    }
}
