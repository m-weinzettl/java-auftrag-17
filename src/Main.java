class Main {
    public static void main(String[] args) {
        Umsatz(1200.50, 2500.00, 1800.75);

        Umsatz(1000.0, 1200.0, 1100.0, 1300.0, 1400.0, 1500.0, 1600.0);

        Umsatz(5000.25);

        Umsatz(
                1000.0, 1100.0, 1200.0, 1300.0, 1400.0, 1500.0,
                1600.0, 1700.0, 1800.0, 1900.0, 2000.0, 2100.0,
                2200.0, 2300.0, 2400.0, 2500.0, 2600.0, 2700.0,
                2800.0, 2900.0, 3000.0, 3100.0, 3200.0, 3300.0
        );
    }

    public static void Umsatz(double... umsaetze) {
        double summe = 0;

        for (double wert : umsaetze) {
            summe += wert;
        }

        int anzahl = umsaetze.length;

        System.out.println("Anzahl der Monate: " + anzahl);
        System.out.printf("Gesamtumsatz:      %.2f €%n", summe);
    }
}