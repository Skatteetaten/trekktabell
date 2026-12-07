package no.skatteetaten.fastsetting.formueinntekt.forskudd.trekkrutine2027;

// Antar 52 uker i året og 364 arbeidsdager(7 x 52)
// 260 ukedager/arbeidsdager i året (52*5)
// 260/12 arbeidsdager i en uke (21 + 2/3)
// 5 arbeidsdager i en uke

public record Ukedager(double ukedager) {
    public static Ukedager ukedager(double antallUkedager) {
        return new Ukedager(antallUkedager);
    }
    public static Ukedager uker(double antallUker) {
        return ukedager(antallUker*5);
    }
    public static Ukedager maaneder(double antallMaaneder) {
        double ukedagerPrMaaned = aar(1).ukedager() / 12;
        return new Ukedager(ukedagerPrMaaned*antallMaaneder);
    }

    public static Ukedager aar(double antallAar) {
        // ja det blir 364 dager i året. Burde gi litt for høyt trekk
        return uker(52*antallAar);
    }

    public Ukedager minus(Ukedager periode) {
        return new Ukedager(Math.max(
            this.ukedager - periode.ukedager,
            0.0
        ));
    }

    public double divider(Ukedager ukedager) {
        return this.ukedager / ukedager.ukedager;
    }
}
