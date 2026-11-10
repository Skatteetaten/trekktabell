package no.skatteetaten.fastsetting.formueinntekt.forskudd.trekkrutine2027;

import org.junit.Assert;
import org.junit.Test;

import java.util.Arrays;

public class TrekkperiodeBeregner2026Test {

    // Parametre valgt for å gi samme innstillinger som i dag
    private final FeriepengeInnstillinger innstillinger2026 = new FeriepengeInnstillinger(
        Ukedager.maaneder(1).ukedager(),
        0.102
    );

    @Test
    public void faktorer_maaned_normaltabell() {
        TrekkperiodeBeregner.PeriodeFaktorer faktorer = TrekkperiodeBeregner.beregn(innstillinger2026, MaanederTrekk.VANLIG_TREKKFRIE_FERIEPENGER_OG_HALV_SKATT_MAANED, Periode.PERIODE_1_MAANED);

        // Like som tidligere hvis vi runder av til samme antall gjeldende siffer
        // tidligere faktor 12.12
        Assert.assertEquals(1212, Math.round(faktorer.tilAarsloennFaktor()*100));
        // tidligere faktor 10.5
        Assert.assertEquals(1050 , Math.round(faktorer.antallPerioder()*100));
    }

    @Test
    public void faktorer_uke_normaltabell() {
        TrekkperiodeBeregner.PeriodeFaktorer faktorer = TrekkperiodeBeregner.beregn(innstillinger2026, MaanederTrekk.VANLIG_TREKKFRIE_FERIEPENGER_OG_HALV_SKATT_MAANED, Periode.PERIODE_1_UKE);
        // ikke helt like faktorer som tidligere
        // tidligere faktor 52.52
        Assert.assertEquals(5253, Math.round(faktorer.tilAarsloennFaktor()*100));
        // tidligere faktor 46.00
        Assert.assertEquals(4550 , Math.round(faktorer.antallPerioder()*100));
    }

    @Test
    public void faktorer_dag_normaltabell() {
        TrekkperiodeBeregner.PeriodeFaktorer faktorer = TrekkperiodeBeregner.beregn(innstillinger2026, MaanederTrekk.VANLIG_TREKKFRIE_FERIEPENGER_OG_HALV_SKATT_MAANED, Periode.PERIODE_1_DAG);
        // Betydelige forskjeller i faktorer
        // tidligere faktor 242.40
        Assert.assertEquals(26264, Math.round(faktorer.tilAarsloennFaktor()*100));
        // tidligere faktor (240d*46d)/52d = 212.31
        Assert.assertEquals(22750, Math.round(faktorer.antallPerioder()*100));
    }

    @Test
    public void faktorer_12_maaneders_trekk() {
        TrekkperiodeBeregner.PeriodeFaktorer maaned = TrekkperiodeBeregner.beregn(innstillinger2026, MaanederTrekk.TREKK_12_MAANEDER, Periode.PERIODE_1_MAANED);
        Assert.assertEquals(12.0, maaned.tilAarsloennFaktor(), 0.0001);
        Assert.assertEquals(12.0 , maaned.antallPerioder(), 0.0001);
        TrekkperiodeBeregner.PeriodeFaktorer uke = TrekkperiodeBeregner.beregn(innstillinger2026, MaanederTrekk.TREKK_12_MAANEDER, Periode.PERIODE_1_UKE);
        Assert.assertEquals(52.0, uke.tilAarsloennFaktor(), 0.0001);
        Assert.assertEquals(52.0, uke.antallPerioder(), 0.0001);
        TrekkperiodeBeregner.PeriodeFaktorer dag = TrekkperiodeBeregner.beregn(innstillinger2026, MaanederTrekk.TREKK_12_MAANEDER, Periode.PERIODE_1_DAG);
        Assert.assertEquals(260, dag.tilAarsloennFaktor(), 0.0001);
        Assert.assertEquals(260, dag.antallPerioder(), 0.0001);
    }

    @Test
    public void faktorer_standardfradrag_10_5_maaaneders_trekk() {
        TrekkperiodeBeregner.PeriodeFaktorer maaned = TrekkperiodeBeregner.beregn(innstillinger2026, MaanederTrekk.TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED, Periode.PERIODE_1_MAANED);
        Assert.assertEquals(12.0, maaned.tilAarsloennFaktor(), 0.0001);
        Assert.assertEquals(10.5 , maaned.antallPerioder(), 0.0001);
        TrekkperiodeBeregner.PeriodeFaktorer uke = TrekkperiodeBeregner.beregn(innstillinger2026, MaanederTrekk.TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED, Periode.PERIODE_1_UKE);
        Assert.assertEquals(52.0, uke.tilAarsloennFaktor(), 0.0001);
        Assert.assertEquals(45.5, uke.antallPerioder(), 0.0001); // 46 i dag
        TrekkperiodeBeregner.PeriodeFaktorer dag = TrekkperiodeBeregner.beregn(innstillinger2026, MaanederTrekk.TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED, Periode.PERIODE_1_DAG);
        Assert.assertEquals(260, dag.tilAarsloennFaktor(), 0.0001);
        Assert.assertEquals(227.5, dag.antallPerioder(), 0.0001); // 319.375 i dag (365d*10.5d)/12d
    }

    @Test
    public void konsistente_faktorer() {
        Arrays.stream(Tabellnummer.values()).forEach(this::assertKonsistenteFaktorer);
    }

    private void assertKonsistenteFaktorer(Tabellnummer tabell) {
        TrekkperiodeBeregner.PeriodeFaktorer maaned = TrekkperiodeBeregner.beregn(innstillinger2026, tabell.maanederTrekk(), Periode.PERIODE_1_MAANED);
        TrekkperiodeBeregner.PeriodeFaktorer uke1 = TrekkperiodeBeregner.beregn(innstillinger2026, tabell.maanederTrekk(), Periode.PERIODE_1_UKE);
        TrekkperiodeBeregner.PeriodeFaktorer dag1 = TrekkperiodeBeregner.beregn(innstillinger2026, tabell.maanederTrekk(), Periode.PERIODE_1_DAG);

        assertForholdstall(tabell.name() + " maaned->uke", maaned, uke1, 52.0 / 12.0);
        assertForholdstall(tabell.name() + " uke->dag", uke1, dag1, 5);

        TrekkperiodeBeregner.PeriodeFaktorer uke2 = TrekkperiodeBeregner.beregn(innstillinger2026, tabell.maanederTrekk(), Periode.PERIODE_14_DAGER);
        TrekkperiodeBeregner.PeriodeFaktorer dager2 = TrekkperiodeBeregner.beregn(innstillinger2026, tabell.maanederTrekk(), Periode.PERIODE_2_DAGER);
        TrekkperiodeBeregner.PeriodeFaktorer dager3 = TrekkperiodeBeregner.beregn(innstillinger2026, tabell.maanederTrekk(), Periode.PERIODE_3_DAGER);
        TrekkperiodeBeregner.PeriodeFaktorer dager4 = TrekkperiodeBeregner.beregn(innstillinger2026, tabell.maanederTrekk(), Periode.PERIODE_4_DAGER);

        assertForholdstall(tabell.name() + " uke2->uke", uke2, uke1, 2);
        assertForholdstall(tabell.name() + " dager2->dag", dager2, dag1, 2);
        assertForholdstall(tabell.name() + " dager3->dag", dager3, dag1, 3);
        assertForholdstall(tabell.name() + " dager4->dag", dager4, dag1, 4);
    }

    private void assertForholdstall(String beskrivelse, TrekkperiodeBeregner.PeriodeFaktorer periode1, TrekkperiodeBeregner.PeriodeFaktorer periode2, double forventetForholdstall) {
        double f1 = periode2.tilAarsloennFaktor() / periode1.tilAarsloennFaktor();
        double f2 = periode2.antallPerioder() / periode1.antallPerioder();
        Assert.assertEquals(beskrivelse, f1, forventetForholdstall, 0.0001);
        Assert.assertEquals(beskrivelse, f2, forventetForholdstall, 0.0001);
        Assert.assertEquals(beskrivelse,periode1.tilAarsloennFaktor() / periode1.antallPerioder(), periode2.tilAarsloennFaktor() / periode2.antallPerioder(), 0.0001);
    }

}