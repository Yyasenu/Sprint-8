import com.sun.source.tree.BreakTree;

import java.time.Duration;
import java.util.List;

public class AverageDurationFunction implements SleepAnalysisFunction {
    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        double averageMinutes  = sessions.stream().
                mapToLong(session -> Duration.between(
                        session.getStart(),
                                session.getEnd())
                        .toMinutes())
                .average()
                .orElse(0.0);

        return new SleepAnalysisResult("Средняя продолжительность сна: ", averageMinutes);
    }

    @Override
    public String getName() {
        return "AverageDuration";
    }
}
