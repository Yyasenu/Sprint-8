import java.util.List;

public class TotalSessionsCountFunction implements SleepAnalysisFunction {

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        int count = sessions.size();
        return new SleepAnalysisResult("Общее количество сессий сна:", count);
    }

    @Override
    public String getName() {
        return "TotalSessionsCount";
    }
}
