package reporter;

import java.util.HashMap;
import java.util.Map;

public class RankingData {

    private Map<String, Double> employeeHours = new HashMap<>();
    private Map<String, Double> monthHours = new HashMap<>();
    private Map<String, Double> dayHours = new HashMap<>();

    public void addHours(String employee, String monthKey, String dayKey, double hours) {
        employeeHours.merge(employee, hours, (oldValue, newValue) -> oldValue + newValue);
        monthHours.merge(monthKey, hours, (oldValue, newValue) -> oldValue + newValue);
        dayHours.merge(dayKey, hours, (oldValue, newValue) -> oldValue + newValue);
    }

    public Map<String, Double> getEmployeeHours() {
        return employeeHours;
    }

    public Map<String, Double> getMonthHours() {
        return monthHours;
    }

    public Map<String, Double> getDayHours() {
        return dayHours;
    }
}
