package no.skatteetaten.fastsetting.formueinntekt.forskudd.trekkrutine2027;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.Map;

public class Trekkrutine {

    // feriepengeinnstillinger optimalisert for fastlønnede med 12% feriepenger
    // Siden fastlønnede trekker skatt for 11 måneder, men trekkes litt i ferie så har de i praksis mindre enn 12% trekkfritt
    // forskjellen mellom 11 måneder og 47 uker er 2/3 uke.
    // Effektiv andel feriepenger, (eller andel trekkfritt) blir derfor(Vi regner i uker):
    // (47 *0.12 - 2/3) / (52 * 11/12) = 373 / 3575 = 10.4 (avrundet)

    private static final FeriepengeInnstillinger STANDARD_FERIE = new FeriepengeInnstillinger(Ukedager.maaneder(1).ukedager(), 0.104);
    private static final TrekkrutineImpl TREKKRUTINE = new TrekkrutineImpl(STANDARD_FERIE, true);

    public static long beregnTabelltrekk(Tabellnummer tabellnummer, Periode periode, long trekkgrunnlag) {
        return TREKKRUTINE.beregnTabelltrekk(tabellnummer, periode, trekkgrunnlag);
    }

    public static HeleTabellen beregnHeleTabellen(Tabellnummer tabellnummer, Periode periode) {
        Map<Long, Long> alleTrekk = new LinkedHashMap<>();

        for (long grunnlag = 0; grunnlag <= periode.maxTrekkgrunnlag; grunnlag += periode.avrunding) {
            long trekk = beregnTabelltrekk(tabellnummer, periode, grunnlag);
            if (trekk > 0) {
                if (alleTrekk.isEmpty()) {
                    if ((grunnlag - periode.avrunding) > 0) {
                        alleTrekk.put(grunnlag - periode.avrunding, 0L);
                    }
                }
                alleTrekk.put(grunnlag, trekk);
            }
        }
        return new HeleTabellen(alleTrekk, finnOverskytendeProsentForTabell(tabellnummer));
    }

    public static BigDecimal finnOverskytendeProsentForTabell(Tabellnummer tabellnummer) {
        long trekkLav = beregnTabelltrekk(tabellnummer, Periode.PERIODE_1_MAANED,  300000);
        long trekkHoy = beregnTabelltrekk(tabellnummer, Periode.PERIODE_1_MAANED, 1300000);
        return  BigDecimal.valueOf(((double)trekkHoy - (double)trekkLav) / 10000).setScale(3, RoundingMode.HALF_UP);
    }
}
