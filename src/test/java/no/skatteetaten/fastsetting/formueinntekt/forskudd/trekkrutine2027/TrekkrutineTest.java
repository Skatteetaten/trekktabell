package no.skatteetaten.fastsetting.formueinntekt.forskudd.trekkrutine2027;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.io.FileWriter;
import java.math.BigDecimal;
import java.util.Map;

import org.junit.Ignore;
import org.junit.Test;

public class TrekkrutineTest {

    @Test
    public void skal_returnere_0_ved_trekkgrunnlag_lik_0() {
        long beregnetTrekk = Trekkrutine.beregnTabelltrekk(Tabellnummer.TABELL_8000, Periode.PERIODE_1_MAANED, 0L);
        assertEquals(0L, beregnetTrekk);
    }

    @Test
    public void trekket_skal_vaere_mindre_eller_lik_trekkgrunnlag2() {
        for (Tabellnummer tabellnummer : Tabellnummer.values()) {
            for (Periode periode : Periode.values()) {
                for (long trekkgrunnlag = 10L; trekkgrunnlag < 1000L; trekkgrunnlag += 166) {
                    long beregnetTrekk = Trekkrutine.beregnTabelltrekk(tabellnummer, periode, trekkgrunnlag);
                    assertTrue(trekkgrunnlag >= beregnetTrekk);
                }
            }
        }
    }

    @Test
    public void skal_ikke_ha_trygdeavgift() {
        for (Tabellnummer tabellnummer : Tabellnummer.values()) {
            for (double inntekt = 10d; inntekt < 1000000L; inntekt += 16666) {
                if (tabellnummer.trygdeavgiftsplikt() == Trygdeavgiftsplikt.INGEN) {
                    long trygdeavgift = Skatteberegning.beregnTrygdeavgift(tabellnummer, inntekt);
                    assertEquals(0L, trygdeavgift);
                }
            }
        }
    }

    @Test
    public void kontrollerHeleTabellenAlle() {
        for (Tabellnummer tabellnummer : Tabellnummer.values()) {
            for (Periode periode : Periode.values()) {
                HeleTabellen heleTabellen = Trekkrutine.beregnHeleTabellen(tabellnummer, periode);
                assertTrue(heleTabellen.alleTrekk().size() > 100);
                assertTrue(heleTabellen.overskytendeProsent().doubleValue() > 30);
            }
        }
    }

    @Test
    public void kontrollerAtMaxEttTrekkgrunnlagMed0ITrekkVedHeleTabellen() {
        for (Tabellnummer tabellnummer : Tabellnummer.values()) {
            for (Periode periode : Periode.values()) {
                HeleTabellen heleTabellen = Trekkrutine.beregnHeleTabellen(tabellnummer, periode);
                final long antallMed0 = heleTabellen.alleTrekk().values().stream().filter(trekk -> trekk == 0).count();
                assertTrue(antallMed0 < 2);
            }
        }
    }

    @Test
    public void merFradragGirSnillereTrekkTest() {
        Tabellnummer forrigeTabellnummer = null;
        for (Tabellnummer tabellnummer : Tabellnummer.values()) {
            if (tabellnummer.name().startsWith("TABELL_8")) {
                if (forrigeTabellnummer != null) {
                    long trekk1 = Trekkrutine.beregnTabelltrekk(forrigeTabellnummer, Periode.PERIODE_1_MAANED, 80000);
                    long trekk2 = Trekkrutine.beregnTabelltrekk(tabellnummer, Periode.PERIODE_1_MAANED, 80000);
                    assertTrue(trekk1 > trekk2);
                }
                forrigeTabellnummer = tabellnummer;
            }
        }
    }

    @Test
    public void merTilleggGirMerTrekkTest() {
        Tabellnummer forrigeTabellnummer = null;
        for (Tabellnummer tabellnummer : Tabellnummer.values()) {
            if (tabellnummer.name().startsWith("TABELL_9")) {
                if (forrigeTabellnummer != null) {
                    long trekk1 = Trekkrutine.beregnTabelltrekk(forrigeTabellnummer, Periode.PERIODE_1_MAANED, 80000);
                    long trekk2 = Trekkrutine.beregnTabelltrekk(tabellnummer, Periode.PERIODE_1_MAANED, 80000);
                    assertTrue(trekk1 < trekk2);
                }
                forrigeTabellnummer = tabellnummer;
            }
        }
    }

    @Test
    public void finnNyOverskytendeProsentTest() {
        for (Tabellnummer tabellnummer : Tabellnummer.values()) {
            BigDecimal overskytendeProsentForTabell = Trekkrutine.finnOverskytendeProsentForTabell(tabellnummer);
            assertTrue(overskytendeProsentForTabell.doubleValue() > 35);
            System.out.println("Tabell " + tabellnummer.name() + " - overskytende prosent = " + overskytendeProsentForTabell);
        }
    }

    @Test
    @Ignore
    public void trekktabellerTilManuellKontroll() throws Exception {
        FileWriter fw = new FileWriter("alleTabellerFraJava.txt");

        for (Tabellnummer tabellnr : Tabellnummer.values()) {
            for (Periode periode : Periode.values()) {

                HeleTabellen heleTabellen = Trekkrutine.beregnHeleTabellen(tabellnr, periode);

                fw.write("TABELLNR: " + tabellnr.name() + " - PERIODE: " + periode.name() + "\n");
                Map<Long, Long> alleTrekk = heleTabellen.alleTrekk();

                for (Long grl : alleTrekk.keySet()) {
                    Long trekk = alleTrekk.get(grl);
                    fw.write(grl + " " + trekk + "\n");
                }

                int grl = periode.maxTrekkgrunnlag + 2000;
                long trekk = Trekkrutine.beregnTabelltrekk(tabellnr, periode, grl);
                fw.write(grl + " " + trekk + "\n");
            }
        }
        fw.close();
    }

    @Test
    @Ignore
    public void trekktabellerTilFilPaaGammeltFormat() throws Exception {
        FileWriter fw = new FileWriter("trekkTabellerPaaGammeltFormat.txt");
        int teller = 0;

        for (Tabellnummer tabellnr : Tabellnummer.values()) {
            for (Periode periode : Periode.values()) {

                HeleTabellen heleTabellen = Trekkrutine.beregnHeleTabellen(tabellnr, periode);
                char per = finnPeriode(periode);

                Map<Long, Long> alleTrekk = heleTabellen.alleTrekk();

                for (Long grl : alleTrekk.keySet()) {
                    Long trekk = alleTrekk.get(grl);
                    fw.write(
                        "1" + tabellnr.name().substring(7, 11) + per + 0 + String.format("%06d", grl) + String
                            .format("%06d", trekk) + "\n");
                    teller++;
                }
            }
        }

        fw.close();

        System.out.println("Skrevet til fil : " + teller);
    }


    @Test
    @Ignore
    public void trekktabellerTilSkatteetatenNo() throws Exception {
        FileWriter fw = new FileWriter("alleTabelleneIEnFilTilSkatteetatenNo.txt");
        int teller = 0;

        for (Tabellnummer tabellnr : Tabellnummer.values()) {
            if (aktuellTabell(tabellnr)) {
                for (Periode periode : Periode.values()) {
                    if (aktuellPeriode(tabellnr, periode)) {
                        HeleTabellen heleTabellen = Trekkrutine.beregnHeleTabellen(tabellnr, periode);
                        char per = finnPeriode(periode);

                        Map<Long, Long> alleTrekk = heleTabellen.alleTrekk();

                        for (Long grl : alleTrekk.keySet()) {
                            Long trekk = alleTrekk.get(grl);
                            fw.write(
                                tabellnr.name().substring(7, 11) + per + 0 + String.format("%06d", grl) + String
                                    .format("%06d", trekk) + "\r\n");
                            teller++;
                        }
                    }
                }
            }
        }

        fw.close();

        System.out.println("Skrevet til fil : " + teller);
    }

    @Test
    public void sjekkDagstabellerVsUkestabeller() {
        TrekkrutineImpl trekkrutine = new TrekkrutineImpl(
            new FeriepengeInnstillinger(Ukedager.maaneder(1).ukedager(), 0.102),
            false
        );

        Tabellnummer tabell = Tabellnummer.TABELL_8000;
        long trekk1 = trekkrutine.beregnTabelltrekk(tabell, Periode.PERIODE_1_DAG, 5000);
        long trekk2 = trekkrutine.beregnTabelltrekk(tabell, Periode.PERIODE_2_DAGER, 5000 * 2);
        long trekk3 = trekkrutine.beregnTabelltrekk(tabell, Periode.PERIODE_3_DAGER, 5000 * 3);
        long trekk4 = trekkrutine.beregnTabelltrekk(tabell, Periode.PERIODE_4_DAGER, 5000 * 4);
        long trekk5 = trekkrutine.beregnTabelltrekk(tabell, Periode.PERIODE_1_UKE, 5000 * 5);

        assertTrue(Math.abs(trekk1 - trekk2/2.0) <= 1);
        assertTrue(Math.abs(trekk1 - trekk3/3.0) <= 1);
        assertTrue(Math.abs(trekk1 - trekk4/4.0) <= 1);
        assertTrue(Math.abs(trekk1 - trekk5/5.0) <= 1);
    }

    private char finnPeriode(Periode periode) {
        return switch (periode) {
            case PERIODE_1_MAANED -> '1';
            case PERIODE_14_DAGER -> '2';
            case PERIODE_1_UKE -> '3';
            case PERIODE_4_DAGER -> '4';
            case PERIODE_3_DAGER -> '5';
            case PERIODE_2_DAGER -> '6';
            case PERIODE_1_DAG -> '7';
        };
    }

    private boolean aktuellTabell(Tabellnummer tabellnummer) {
        return true;
    }
    private boolean aktuellPeriode(Tabellnummer tabellnummer, Periode periode) {
        if (tabellnummer.sjoemannsfradrag()) {
            return periode == Periode.PERIODE_1_MAANED || periode == Periode.PERIODE_14_DAGER ||
                periode == Periode.PERIODE_1_UKE;
        }
        return true;
    }
}
