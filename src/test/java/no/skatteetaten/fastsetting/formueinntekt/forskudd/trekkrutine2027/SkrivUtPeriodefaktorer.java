package no.skatteetaten.fastsetting.formueinntekt.forskudd.trekkrutine2027;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class SkrivUtPeriodefaktorer {

    void main() {
        FeriepengeInnstillinger innstillinger2027 = new FeriepengeInnstillinger(Ukedager.maaneder(1).ukedager(), 0.104);


        Stream.of(
            MaanederTrekk.VANLIG_TREKKFRIE_FERIEPENGER_OG_HALV_SKATT_MAANED,
            MaanederTrekk.TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED,
            MaanederTrekk.TREKK_12_MAANEDER
        ).forEach(maanederTrekk -> {

            List<String> aktuelleTabeller = Arrays.stream(Tabellnummer.values())
                .filter(tabellnummer -> tabellnummer.maanederTrekk() == maanederTrekk)
                .map( tabellnummer -> tabellnummer.name().replace("TABELL_", ""))
                .toList();

            System.out.println(maanederTrekk + " tabeller: " + aktuelleTabeller);

            System.out.println("Periodefaktorer " + maanederTrekk);
            System.out.println("| Periode | inntektsperiode | trekkperiode |");
            System.out.println("| -------- | ------ | ------ |");

                Arrays.stream(Periode.values()).forEach(periode -> {
                TrekkperiodeBeregner.PeriodeFaktorer pf = TrekkperiodeBeregner.beregn(
                    innstillinger2027,
                    maanederTrekk,
                    periode
                );
                System.out.println("| " + periode.toString().replace("PERIODE_", "") + " | " + pf.tilAarsloennFaktor() + " | " + pf.antallPerioder() + " |");
            });

        });
    }
}
