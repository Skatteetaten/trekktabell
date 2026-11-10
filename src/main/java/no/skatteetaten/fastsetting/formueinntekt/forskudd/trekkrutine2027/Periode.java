package no.skatteetaten.fastsetting.formueinntekt.forskudd.trekkrutine2027;

public enum Periode {
    PERIODE_1_MAANED(100, 200000 ),
    PERIODE_14_DAGER(50, 100000 ),
    PERIODE_1_UKE   (20, 50000 ),
    PERIODE_4_DAGER (20, 40000 ),
    PERIODE_3_DAGER (20, 30000 ),
    PERIODE_2_DAGER(20, 20000 ),
    PERIODE_1_DAG  (20, 10000 );

    final int    avrunding;
    final int    maxTrekkgrunnlag;

    Periode(int avrunding,
            int maxTrekkgrunnlag) {

        this.avrunding = avrunding;
        this.maxTrekkgrunnlag = maxTrekkgrunnlag;
    }

}
