import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SleepTrackerApp {
    private final List<SleepAnalysisFunction> analysisFunctions = new ArrayList<>();

    public SleepTrackerApp() {
        analysisFunctions.add(new TotalSessionsCountFunction());
        analysisFunctions.add(new MinimalSessionsCountFunction());
        analysisFunctions.add(new MaxSessionsCountFunction());
        analysisFunctions.add(new AverageDurationFunction());
        analysisFunctions.add(new BadSleepCountFunction());
        analysisFunctions.add(new SleeplessNightsFunction());
        analysisFunctions.add(new ChronotypeAnalysisFunction());
    }
    private static List<SleepingSession> readSleepLog(String filePath) throws IOException {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

        return Files.lines(Paths.get(filePath)).map(line -> {
            String[] parts = line.split(";");
            LocalDateTime start = LocalDateTime.parse(parts[0], formatter);
            LocalDateTime end = LocalDateTime.parse(parts[1], formatter);
            SleepQuality quality = SleepQuality.valueOf(parts[2]);
            return new SleepingSession(start, end, quality);
        })
                .collect(Collectors.toList());
    }
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Ошибка: не указан путь к файлу лога.");
            return;
        }

        String filePath = args[0];
        SleepTrackerApp app = new SleepTrackerApp();

        try {
            List<SleepingSession> sessions = readSleepLog(filePath);

            for (SleepAnalysisFunction function : app.analysisFunctions) {
                SleepAnalysisResult result = function.apply(sessions);
                System.out.println(result);
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла:" + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка формата данных:" + e.getMessage());
        }
    }
}
