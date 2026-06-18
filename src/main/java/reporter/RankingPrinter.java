package reporter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class RankingPrinter {

    private static final int TOP_DAYS = 10;

    public void printAllRankings(RankingData data) {
        printEmployeeRanking(data.getEmployeeHours());
        printMonthRanking(data.getMonthHours());
        printDayRanking(data.getDayHours());
    }

    private void printEmployeeRanking(Map<String, Double> employeeHours) {
        System.out.println("========================================");
        System.out.println("  Ranking pracowników (łączne godziny)");
        System.out.println("========================================");

        List<Map.Entry<String, Double>> list = sortByValueDescending(employeeHours);

        int rank = 1;
        for (Map.Entry<String, Double> entry : list) {
            System.out.printf("%2d. %-25s %6.1f h%n", rank++, entry.getKey(), entry.getValue());
        }
        System.out.println();
    }

    private void printMonthRanking(Map<String, Double> monthHours) {
        System.out.println("========================================");
        System.out.println("  Ranking miesięcy (łączne godziny)");
        System.out.println("========================================");

        List<Map.Entry<String, Double>> list = sortByValueDescending(monthHours);

        int rank = 1;
        for (Map.Entry<String, Double> entry : list) {
            System.out.printf("%2d. %-25s %6.1f h%n", rank++, entry.getKey(), entry.getValue());
        }
        System.out.println();
    }

    private void printDayRanking(Map<String, Double> dayHours) {
        System.out.println("========================================");
        System.out.println("  Top 10 najbardziej pracowitych dni");
        System.out.println("========================================");

        List<Map.Entry<String, Double>> list = sortByValueDescending(dayHours);

        int limit = Math.min(TOP_DAYS, list.size());
        for (int i = 0; i < limit; i++) {
            Map.Entry<String, Double> entry = list.get(i);
            System.out.printf("%2d. %-25s %6.1f h%n", (i + 1), entry.getKey(), entry.getValue());
        }
        System.out.println();
    }

    private List<Map.Entry<String, Double>> sortByValueDescending(Map<String, Double> map) {
        List<Map.Entry<String, Double>> list = new ArrayList<>(map.entrySet());
        list.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));
        return list;
    }
}
