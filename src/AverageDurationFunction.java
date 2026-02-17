import com.sun.source.tree.BreakTree;

import java.time.Duration;
import java.util.List;

public class AverageDurationFunction implements SleepAnalysisFunction {
    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        long totalMinutes = sessions.stream().mapToLong(session -> Duration.between(session.getStart(), session.getEnd()).toMinutes()).sum();
        double aMinutes = (double) totalMinutes / sessions.size();
        return new SleepAnalysisResult("Средняя продолжительность сна (минут)", Math.round(aMinutes));
    }

    @Override
    public String getName() {
        return "AverageDuration";
    }
}
