import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;


    public class SleeplessNightsFunction implements SleepAnalysisFunction {
        public SleepAnalysisResult apply(List<SleepingSession> sessions) {
            if (sessions.isEmpty()) {
                return new SleepAnalysisResult("Количество бессонных ночей: ", 0L);
            }

            LocalDate startDate = sessions.stream()
                    .map(s -> s.getStart().toLocalDate())
                    .min(LocalDate::compareTo)
                    .orElseThrow();

            LocalDate endDate = sessions.stream()
                    .map(s -> s.getEnd().toLocalDate())
                    .max(LocalDate::compareTo)
                    .orElseThrow();

            // Исправленный расчёт: проверяем ночи от startDate до endDate (включительно)
            long totalNights = ChronoUnit.DAYS.between(startDate, endDate) + 1;
            long sleeplessCount = 0;

            for (int i = 0; i < totalNights; i++) {
                LocalDate nightDate = startDate.plusDays(i);
                LocalDateTime nightStart = nightDate.atTime(0, 0);   // 00:00
                LocalDateTime nightEnd = nightDate.atTime(6, 0);     // 06:00

                boolean hasSleep = sessions.stream().anyMatch(session -> {
                    LocalDateTime sessionStart = session.getStart();
                    LocalDateTime sessionEnd = session.getEnd();

                    // Проверяем пересечение с [00:00, 06:00]
                    return sessionStart.isBefore(nightEnd) && sessionEnd.isAfter(nightStart);
                });

                if (!hasSleep) {
                    sleeplessCount++;
                }
            }

            return new SleepAnalysisResult("Количество бессонных ночей: ", sleeplessCount);
        }

        @Override
        public String getName() {
            return "SleeplessNightsFunction";
        }
    }
