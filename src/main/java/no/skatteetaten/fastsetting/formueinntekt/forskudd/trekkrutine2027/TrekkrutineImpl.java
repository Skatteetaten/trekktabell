package no.skatteetaten.fastsetting.formueinntekt.forskudd.trekkrutine2027;

public class TrekkrutineImpl {
    private final FeriepengeInnstillinger feriepengeInnstillinger;
    private final boolean avrundGrunnlag;

    public TrekkrutineImpl(FeriepengeInnstillinger feriepengeInnstillinger, boolean avrundGrunnlag) {
        this.feriepengeInnstillinger = feriepengeInnstillinger;
        this.avrundGrunnlag = avrundGrunnlag;
    }

    public long beregnTabelltrekk(Tabellnummer tabellnummer, Periode periode, long trekkgrunnlag) {
        if (trekkgrunnlag < 0) {
            return 0;
        }

        long avrundetTrekkgrunnlag = avrundGrunnlag
            ? finnAvrundetTrekkgrunnlag(periode, trekkgrunnlag)
            : trekkgrunnlag;

        TrekkperiodeBeregner.PeriodeFaktorer periodeFaktorer = TrekkperiodeBeregner.beregn(
            feriepengeInnstillinger,
            tabellnummer.maanederTrekk(),
            periode
        );

        long personInntektAar = Math.round(avrundetTrekkgrunnlag * periodeFaktorer.tilAarsloennFaktor());
        long sumSkatt = Skatteberegning.beregnSkatt(tabellnummer, personInntektAar);
        double trekkMedDesimaler = sumSkatt / periodeFaktorer.antallPerioder();

        // Denne avrundingsforskjellen virker litt tåpelig, men foreløpig videreført
        long trekk = tabellnummer.sjoemannsfradrag()
            ? (long) Math.floor(trekkMedDesimaler)
            : Math.round(trekkMedDesimaler);

        if (trekk > trekkgrunnlag)
            trekk = trekkgrunnlag;

        return trekk;
    }

    private static long finnAvrundetTrekkgrunnlag(Periode periode, long trekkgrunnlag) {
        int avrunding = periode.avrunding;
        return (trekkgrunnlag / avrunding * avrunding) + (avrunding / 2);
    }

}
