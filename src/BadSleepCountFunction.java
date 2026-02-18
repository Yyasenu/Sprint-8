import java.util.List;

public class BadSleepCountFunction implements SleepAnalysisFunction {
    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        long count = sessions.stream()
                .filter(session -> session.getQuality() == SleepQuality.BAD).count();
        return new SleepAnalysisResult("Количество сессий плохого сна: ", count);
    }

    @Override
    public String getName() {
        return "BadSleepCount";
    }
}
