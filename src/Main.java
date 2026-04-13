import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

public class Main {



    public static void main(String[] args) throws IOException, InterruptedException {
        System.out.println("Willkommen zu LingoMetrics, der Ort an dem du deine Texte analysieren lassen kannst!");

        Scanner sc = new Scanner(System.in);

        System.out.println("Welchen Texttyp wollen Sie überprüfen?");
        System.out.println("1 für Texttyp A");
        System.out.println("2 für Texttyp B");
        int type = sc.nextInt();
        sc.nextLine();

        System.out.println("Gib den Pfad deiner .txt-Datei an:");
        String path = sc.nextLine();

        File file = new File(path);

        System.out.println("Datei wird ausgelesen...");
        ladeSimulation();

        System.out.println("\n--- Inhalt der Datei ---");
        try (Scanner scFile = new Scanner(file)) {
            while (scFile.hasNextLine()) {
                String line = scFile.nextLine();
                System.out.println(line);
            }
        }

        System.out.println();
        System.out.println("Auswertung deines Textes folgt...");
        ladeSimulation();

        System.out.println(getResult(type));

        sc.close();
    }

    public static void ladeSimulation() throws InterruptedException {
        System.out.print("Analysiere");
        for (int i = 0; i < 3; i++) {
            Thread.sleep(500);
            System.out.print(".");
        }
        System.out.println();
    }

    public static String getResult(int type) {
        String texttyp;

        switch (type) {
            case 1:
                texttyp = "Texttyp A (Platzhalter)";
                break;
            case 2:
                texttyp = "Texttyp B (Platzhalter)";
                break;
            default:
                texttyp = "Unbekannter Texttyp (Demo)";
        }

        return """
               ==========================================
                        LingoMetrics - Demoauswertung
               ==========================================
               Gewählter Texttyp: %s

               Beispielhafte Metriken:
                 Durchschnittliche Satzlänge : 17,8 Wörter
                 Durchschnittliche Wortlänge : 5,9 Zeichen
                 Füllwort-Anteil             : mittel
                 Wortvielfalt                : auffällig
                 Interpunktionsprofil        : unauffällig

               Beispielhafte Einschätzung:
                 Der eingegebene Text zeigt Merkmale,
                 die teilweise zum gewählten Texttyp passen.

               Demo-Bewertung:
                 Übereinstimmung mit Referenzstil: teilweise gegeben
                 Beispielnote: 2,7

               
               """.formatted(texttyp);
    }

    public static String result() {
        String evaluation = "==========================================\n"
                + "         LingoMetrics - Demoauswertung    \n"
                + "==========================================\n"
                + "Texttyp: wissenschaftlicher Text\n"
                + "\n"
                + "Metriken:\n"
                + "  Durchschnittliche Satzlänge : 18,4 Wörter\n"
                + "  Durchschnittliche Wortlänge : 6,2 Zeichen\n"
                + "  Füllwort-Anteil             : gering\n"
                + "  Wortvielfalt                : mittel\n"
                + "\n"
                + "Abweichung vom Referenzstil:\n"
                + "  Satzlänge       : leicht erhöht\n"
                + "  Stil insgesamt  : überwiegend passend\n"
                + "\n"
                + "Gesamtbewertung:\n"
                + "  Stil des Textes entspricht weitgehend dem gewählten Typ.\n"
                + "  Beispielnote: 2,3\n"
                + "\n"
                + "Hinweis: Dies ist eine beispielhafte Demo-Ausgabe.";
        return evaluation;
    }
}