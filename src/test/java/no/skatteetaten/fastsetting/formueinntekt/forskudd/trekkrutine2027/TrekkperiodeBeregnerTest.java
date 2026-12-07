package no.skatteetaten.fastsetting.formueinntekt.forskudd.trekkrutine2027;

import java.util.Arrays;

import org.junit.Assert;
import org.junit.Test;

public class TrekkperiodeBeregnerTest {

    private final FeriepengeInnstillinger innstillinger = new FeriepengeInnstillinger(
        Ukedager.maaneder(1).ukedager(),
        0.104
    );

    @Test
    public void faktorer_12_maaneders_tabell() {
        Assert.assertEquals(
            "periode måned",
            new TrekkperiodeBeregner.PeriodeFaktorer(12, 12),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.TREKK_12_MAANEDER, Periode.PERIODE_1_MAANED)
        );
        Assert.assertEquals(
            "periode uke",
            new TrekkperiodeBeregner.PeriodeFaktorer(52, 52),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.TREKK_12_MAANEDER, Periode.PERIODE_1_UKE)
        );
        Assert.assertEquals(
            "periode 2 uker",
            new TrekkperiodeBeregner.PeriodeFaktorer(26, 26),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.TREKK_12_MAANEDER, Periode.PERIODE_14_DAGER)
        );
        Assert.assertEquals(
            "periode dag",
            new TrekkperiodeBeregner.PeriodeFaktorer(260, 260),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.TREKK_12_MAANEDER, Periode.PERIODE_1_DAG)
        );
        Assert.assertEquals(
            "periode 2 dager",
            new TrekkperiodeBeregner.PeriodeFaktorer(130, 130),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.TREKK_12_MAANEDER, Periode.PERIODE_2_DAGER)
        );
        Assert.assertEquals(
            "periode 3 dager",
            new TrekkperiodeBeregner.PeriodeFaktorer(86.667, 86.667),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.TREKK_12_MAANEDER, Periode.PERIODE_3_DAGER)
        );
        Assert.assertEquals(
            "periode 4 dager",
            new TrekkperiodeBeregner.PeriodeFaktorer(65, 65),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.TREKK_12_MAANEDER, Periode.PERIODE_4_DAGER)
        );
    }


    @Test
    public void faktorer_normaltabell() {
        Assert.assertEquals(
            "periode måned",
            new TrekkperiodeBeregner.PeriodeFaktorer(12.144, 10.5),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.VANLIG_TREKKFRIE_FERIEPENGER_OG_HALV_SKATT_MAANED, Periode.PERIODE_1_MAANED)
        );
        Assert.assertEquals(
            "periode uke",
            new TrekkperiodeBeregner.PeriodeFaktorer(52.624, 45.5),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.VANLIG_TREKKFRIE_FERIEPENGER_OG_HALV_SKATT_MAANED, Periode.PERIODE_1_UKE)
        );
        Assert.assertEquals(
            "periode 2 uker",
            new TrekkperiodeBeregner.PeriodeFaktorer(26.312, 22.75),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.VANLIG_TREKKFRIE_FERIEPENGER_OG_HALV_SKATT_MAANED, Periode.PERIODE_14_DAGER)
        );
        Assert.assertEquals(
            "periode dag",
            new TrekkperiodeBeregner.PeriodeFaktorer(263.12, 227.5),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.VANLIG_TREKKFRIE_FERIEPENGER_OG_HALV_SKATT_MAANED, Periode.PERIODE_1_DAG)
        );
        Assert.assertEquals(
            "periode 2 dager",
            new TrekkperiodeBeregner.PeriodeFaktorer(131.56, 113.75),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.VANLIG_TREKKFRIE_FERIEPENGER_OG_HALV_SKATT_MAANED, Periode.PERIODE_2_DAGER)
        );
        Assert.assertEquals(
            "periode 3 dager",
            new TrekkperiodeBeregner.PeriodeFaktorer(87.707, 75.833),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.VANLIG_TREKKFRIE_FERIEPENGER_OG_HALV_SKATT_MAANED, Periode.PERIODE_3_DAGER)
        );
        Assert.assertEquals(
            "periode 4 dager",
            new TrekkperiodeBeregner.PeriodeFaktorer(65.78, 56.875),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.VANLIG_TREKKFRIE_FERIEPENGER_OG_HALV_SKATT_MAANED, Periode.PERIODE_4_DAGER)
        );
    }

    @Test
    public void faktorer_trekkfri_maanedsloenn_og_halvt_trekk_maaned() {
        Assert.assertEquals(
            "periode måned",
            new TrekkperiodeBeregner.PeriodeFaktorer(12, 10.5),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED, Periode.PERIODE_1_MAANED)
        );
        Assert.assertEquals(
            "periode uke",
            new TrekkperiodeBeregner.PeriodeFaktorer(52, 45.5),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED, Periode.PERIODE_1_UKE)
        );
        Assert.assertEquals(
            "periode 2 uker",
            new TrekkperiodeBeregner.PeriodeFaktorer(26, 22.75),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED, Periode.PERIODE_14_DAGER)
        );
        Assert.assertEquals(
            "periode dag",
            new TrekkperiodeBeregner.PeriodeFaktorer(260, 227.5),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED, Periode.PERIODE_1_DAG)
        );
        Assert.assertEquals(
            "periode 2 dager",
            new TrekkperiodeBeregner.PeriodeFaktorer(130, 113.75),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED, Periode.PERIODE_2_DAGER)
        );
        Assert.assertEquals(
            "periode 3 dager",
            new TrekkperiodeBeregner.PeriodeFaktorer(86.667, 75.833),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED, Periode.PERIODE_3_DAGER)
        );
        Assert.assertEquals(
            "periode 4 dager",
            new TrekkperiodeBeregner.PeriodeFaktorer(65, 56.875),
            TrekkperiodeBeregner.beregn(innstillinger, MaanederTrekk.TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED, Periode.PERIODE_4_DAGER)
        );
    }

    @Test
    public void konsistente_faktorer() {
        Arrays.stream(MaanederTrekk.values()).forEach(this::assertKonsistenteFaktorer);
    }

    private void assertKonsistenteFaktorer(MaanederTrekk maanederTrekk) {
        TrekkperiodeBeregner.PeriodeFaktorer maaned = TrekkperiodeBeregner.beregn(innstillinger, maanederTrekk, Periode.PERIODE_1_MAANED);
        TrekkperiodeBeregner.PeriodeFaktorer uke1 = TrekkperiodeBeregner.beregn(innstillinger, maanederTrekk, Periode.PERIODE_1_UKE);
        TrekkperiodeBeregner.PeriodeFaktorer dag1 = TrekkperiodeBeregner.beregn(innstillinger, maanederTrekk, Periode.PERIODE_1_DAG);

        assertForholdstall(maanederTrekk.name() + " maaned->uke", maaned, uke1, 52.0 / 12.0);
        assertForholdstall(maanederTrekk.name() + " uke->dag", uke1, dag1, 5);

        TrekkperiodeBeregner.PeriodeFaktorer uke2 = TrekkperiodeBeregner.beregn(innstillinger, maanederTrekk, Periode.PERIODE_14_DAGER);
        TrekkperiodeBeregner.PeriodeFaktorer dager2 = TrekkperiodeBeregner.beregn(innstillinger, maanederTrekk, Periode.PERIODE_2_DAGER);
        TrekkperiodeBeregner.PeriodeFaktorer dager3 = TrekkperiodeBeregner.beregn(innstillinger, maanederTrekk, Periode.PERIODE_3_DAGER);
        TrekkperiodeBeregner.PeriodeFaktorer dager4 = TrekkperiodeBeregner.beregn(innstillinger, maanederTrekk, Periode.PERIODE_4_DAGER);

        assertForholdstall(maanederTrekk.name() + " uke2->uke", uke2, uke1, 2);
        assertForholdstall(maanederTrekk.name() + " dager2->dag", dager2, dag1, 2);
        assertForholdstall(maanederTrekk.name() + " dager3->dag", dager3, dag1, 3);
        assertForholdstall(maanederTrekk.name() + " dager4->dag", dager4, dag1, 4);
    }

    private void assertForholdstall(String beskrivelse, TrekkperiodeBeregner.PeriodeFaktorer periode1, TrekkperiodeBeregner.PeriodeFaktorer periode2, double forventetForholdstall) {
        double f1 = periode2.tilAarsloennFaktor() / periode1.tilAarsloennFaktor();
        double f2 = periode2.antallPerioder() / periode1.antallPerioder();
        Assert.assertEquals(beskrivelse, f1, forventetForholdstall, 0.0001);
        Assert.assertEquals(beskrivelse, f2, forventetForholdstall, 0.0001);
        Assert.assertEquals(beskrivelse,periode1.tilAarsloennFaktor() / periode1.antallPerioder(), periode2.tilAarsloennFaktor() / periode2.antallPerioder(), 0.0001);
    }

}