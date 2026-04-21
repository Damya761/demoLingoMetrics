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
            Thread.sleep(700);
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

                Mittlere Satzlänge : ca. 21,3 Wörter
                    Wortlängenverteilung : ca. 5,6 Zeichen
                    Füllwort-Anteil : gering
                    Wortvielfalt : hoch
                    Interpunktionsprofil : auffällig
                
                Beispielhafte Einschätzung:
                    Der eingegebene Text zeigt deutliche Merkmale eines wissenschaftlichen Stils, 
                    insbesondere durch lange, strukturierte Sätze, hohe Wortvielfalt und formale 
                    Ausdrucksweise.
                
                Demo-Bewertung:
                    Übereinstimmung mit Referenzstil: weitgehend gegeben
                    Beispielnote: 1,7
               """.formatted(stil);
    }
}
