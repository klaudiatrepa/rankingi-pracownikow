package reporter;

import java.io.File;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Podaj ścieżkę do katalogu z danymi: ");
        String path = scanner.nextLine().trim();

        File directory = new File(path);
        if (!directory.exists() || !directory.isDirectory()) {
            System.out.println("Podany katalog nie istnieje: " + path);
            return;
        }

        DataLoader loader = new DataLoader();
        List<File> files = loader.findXlsFiles(directory);
        System.out.println("Znaleziono " + files.size() + " plików Excel.\n");

        RankingData data = loader.loadData(files);

        RankingPrinter printer = new RankingPrinter();
        printer.printAllRankings(data);
    }
}
