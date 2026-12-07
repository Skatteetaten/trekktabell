package no.skatteetaten.fastsetting.formueinntekt.forskudd.trekkrutine2027;

public enum Tabellnummer implements SkatteberegningInnstillinger {
    TABELL_8000(0L),
    TABELL_8010(10000L),
    TABELL_8020(20000L),
    TABELL_8030(30000L),
    TABELL_8040(40000L),
    TABELL_8050(50000L),
    TABELL_8060(60000L),
    TABELL_8070(70000L),
    TABELL_8080(80000L),
    TABELL_8090(90000L),
    TABELL_8100(100000L),
    TABELL_8110(110000L),
    TABELL_8120(120000L),
    TABELL_8130(130000L),
    TABELL_8140(140000L),
    TABELL_8150(150000L),
    TABELL_8160(160000L),
    TABELL_8170(170000L),
    TABELL_8180(180000L),
    TABELL_8190(190000L),
    TABELL_8200(200000L),
    TABELL_8210(210000L),
    TABELL_8220(220000L),
    TABELL_8230(230000L),
    TABELL_8240(240000L),
    TABELL_8250(250000L),
    TABELL_8260(260000L),
    TABELL_8270(270000L),
    TABELL_8280(280000L),
    TABELL_8290(290000L),
    TABELL_8300(300000L),
    TABELL_8310(310000L),
    TABELL_8320(320000L),
    TABELL_8330(330000L),
    TABELL_8340(340000L),
    TABELL_8350(350000L),
    TABELL_8360(360000L),
    TABELL_8370(370000L),
    TABELL_8380(380000L),
    TABELL_8390(390000L),
    TABELL_8400(400000L),

    TABELL_9010(-10000L),
    TABELL_9020(-20000L),
    TABELL_9030(-30000L),
    TABELL_9040(-40000L),
    TABELL_9050(-50000L),
    TABELL_9060(-60000L),
    TABELL_9070(-70000L),
    TABELL_9080(-80000L),
    TABELL_9090(-90000L),
    TABELL_9100(-100000L),
    TABELL_9110(-110000L),
    TABELL_9120(-120000L),
    TABELL_9130(-130000L),
    TABELL_9140(-140000L),
    TABELL_9150(-150000L),
    TABELL_9160(-160000L),
    TABELL_9170(-170000L),
    TABELL_9180(-180000L),
    TABELL_9190(-190000L),
    TABELL_9200(-200000L),
    TABELL_9210(-210000L),
    TABELL_9220(-220000L),
    TABELL_9230(-230000L),
    TABELL_9240(-240000L),
    TABELL_9250(-250000L),
    TABELL_9260(-260000L),
    TABELL_9270(-270000L),
    TABELL_9280(-280000L),
    TABELL_9290(-290000L),
    TABELL_9300(-300000L),
    TABELL_9310(-310000L),
    TABELL_9320(-320000L),
    TABELL_9330(-330000L),
    TABELL_9340(-340000L),
    TABELL_9350(-350000L),
    TABELL_9360(-360000L),
    TABELL_9370(-370000L),
    TABELL_9380(-380000L),
    TABELL_9390(-390000L),
    TABELL_9400(-400000L),

    //Spesialtabeller
    TABELL_7300(Tabelltype.STANDARDFRADRAG, 0L, Trygdeavgiftsplikt.NORMAL, MaanederTrekk.TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED),
    TABELL_7350(Tabelltype.STANDARDFRADRAG, 0L, Trygdeavgiftsplikt.NORMAL, MaanederTrekk.TREKK_12_MAANEDER),
    TABELL_7500(Tabelltype.STANDARDFRADRAG, 0L, Trygdeavgiftsplikt.INGEN, MaanederTrekk.TREKK_12_MAANEDER),
    TABELL_7550(Tabelltype.STANDARDFRADRAG, 0L, Trygdeavgiftsplikt.INGEN, MaanederTrekk.TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED),
    TABELL_7700(Tabelltype.STANDARDFRADRAG, 0L, Trygdeavgiftsplikt.LAV, MaanederTrekk.TREKK_12_MAANEDER),

    TABELL_6300(Tabelltype.FINNMARK, 0L, Trygdeavgiftsplikt.NORMAL, MaanederTrekk.TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED),
    TABELL_6350(Tabelltype.FINNMARK, 0L, Trygdeavgiftsplikt.NORMAL, MaanederTrekk.TREKK_12_MAANEDER),
    TABELL_6500(Tabelltype.FINNMARK, 0L, Trygdeavgiftsplikt.INGEN, MaanederTrekk.TREKK_12_MAANEDER),
    TABELL_6550(Tabelltype.FINNMARK, 0L, Trygdeavgiftsplikt.INGEN, MaanederTrekk.TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED),
    TABELL_6700(Tabelltype.FINNMARK, 0L, Trygdeavgiftsplikt.LAV, MaanederTrekk.TREKK_12_MAANEDER),

    TABELL_0100(Tabelltype.SJØ, 0L, Trygdeavgiftsplikt.INGEN, MaanederTrekk.TREKK_12_MAANEDER),
    TABELL_0101(Tabelltype.SJØ, 0L, Trygdeavgiftsplikt.NORMAL, MaanederTrekk.TREKK_12_MAANEDER),

    TABELL_7150(Tabelltype.SPESIAL, 0L, Trygdeavgiftsplikt.NORMAL, MaanederTrekk.TREKK_12_MAANEDER),
    TABELL_7160(Tabelltype.SPESIAL, 0L, Trygdeavgiftsplikt.INGEN, MaanederTrekk.TREKK_12_MAANEDER),
    TABELL_7170(Tabelltype.SPESIAL, 0L, Trygdeavgiftsplikt.INGEN, MaanederTrekk.TREKKFRI_MAANEDSLOENN_OG_HALV_SKATT_MAANED);

    private final Tabelltype tabelltype;
    private final long tabellFradrag;
    private final MaanederTrekk maanederTrekk;
    private final Trygdeavgiftsplikt trygdeavgiftsplikt;

    Tabellnummer(long tabellFradrag) {
        this(Tabelltype.VANLIG, tabellFradrag, Trygdeavgiftsplikt.NORMAL, MaanederTrekk.VANLIG_TREKKFRIE_FERIEPENGER_OG_HALV_SKATT_MAANED);
    }

    /*
       Når argument nr 2 er et positivt tall, er det et tabellfradrag; når negativt er det et tabelltillegg.
     */

    Tabellnummer(Tabelltype tabelltype, long tabellFradrag, Trygdeavgiftsplikt trygdeavgiftsplikt, MaanederTrekk maanederTrekk) {
        this.tabelltype = tabelltype;
        this.tabellFradrag = tabellFradrag;
        this.maanederTrekk = maanederTrekk;
        this.trygdeavgiftsplikt = trygdeavgiftsplikt;
    }

    @Override
    public boolean standardfradrag() {
        return tabelltype.standardfradrag();
    }

    @Override
    public boolean tiltakssone() {
        return tabelltype.tiltakssone();
    }

    @Override
    public boolean sjoemannsfradrag() {
        return tabelltype.sjoemannsfradrag();
    }

    @Override
    public long tabellFradrag() {
        return tabellFradrag;
    }

    public MaanederTrekk maanederTrekk() {
        return maanederTrekk;
    }

    @Override
    public Trygdeavgiftsplikt trygdeavgiftsplikt() {
        return trygdeavgiftsplikt;
    }

    public boolean harHalvSkattMaaned() {
        return maanederTrekk != MaanederTrekk.TREKK_12_MAANEDER;
    }

}
