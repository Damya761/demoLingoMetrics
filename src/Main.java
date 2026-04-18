import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException, InterruptedException {
        Scanner sc = new Scanner(System.in);

        System.out.println("Willkommen zu LingoMetrics!");
        System.out.println("für hilfe gib ein:  --help ");

        String[] input = sc.nextLine().split(" ");

        if (input.length != 3 || !input[1].equals("--stil")) {
            System.out.println("Falscher Aufruf.");
            System.out.println("Beispiel: demotext.txt --stil \"WiSa\"");
            return;
        }

        String path = input[0];
        String stil = input[2].replace("\"", "");

        File file = new File(path);

        if (!file.exists()) {
            System.out.println("Fehler: Datei wurde nicht gefunden.");
            return;
        }

        System.out.println("Datei wird ausgelesen...");
        ladeSimulation();

        System.out.println("\n--- Inhalt der Datei ---");
        String content = Files.readString(Path.of(path));
        System.out.println(content);

        System.out.println("\nAuswertung deines Textes folgt...");
        ladeSimulation();

        System.out.println(getResult(stil));
    }

    public static void ladeSimulation() throws InterruptedException {
        System.out.print("Analysiere");
        for (int i = 0; i < 3; i++) {
            Thread.sleep(500);
            System.out.print(".");
        }
        System.out.println();
    }

    public static String getResult(String stil) {
        return """
               ==========================================
                        LingoMetrics - Demoauswertung
               ==========================================
               Gewählter Stil: %s

               Beispielhafte Metriken:
                 Mittlere Satzlänge        : 17,8 Wörter
                 Wortlängenverteilung      : 5,9 Zeichen
                 Füllwort-Anteil           : mittel
                 Wortvielfalt              : auffällig
                 Interpunktionsprofil      : unauffällig

               Beispielhafte Einschätzung:
                 Der eingegebene Text zeigt Merkmale,
                 die teilweise zum gewählten Stil passen.

               Demo-Bewertung:
                 Übereinstimmung mit Referenzstil: teilweise gegeben
                 Beispielnote: 2,7
               """.formatted(stil);
    }
}
