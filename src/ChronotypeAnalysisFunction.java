import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class ChronotypeAnalysisFunction implements SleepAnalysisFunction {

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        if (sessions.isEmpty()) {
            return new SleepAnalysisResult("Хронотип пользователя", Chronotype.DOVE);
        }

        Map<Chronotype, Integer> counts = new HashMap<>();
        counts.put(Chronotype.OWL, 0);
        counts.put(Chronotype.LARK, 0);
        counts.put(Chronotype.DOVE, 0);

        for (SleepingSession session : sessions) {
            Chronotype type = classifyNight(session);
            counts.put(type, counts.get(type) + 1);
        }

        Chronotype dominantType = determineDominantChronotype(counts);
        return new SleepAnalysisResult("Хронотип пользователя:", dominantType);
    }

    @Override
    public String getName() {
        return "Chronotype";
    }

    private Chronotype classifyNight(SleepingSession session) {
        LocalTime sleepTime = session.getStart().toLocalTime();
        LocalTime wakeTime = session.getEnd().toLocalTime();

        if (session.getStart().toLocalDate().equals(session.getEnd().toLocalDate())
                && (sleepTime.isAfter(LocalTime.of(6, 0)) && wakeTime.isBefore(LocalTime.of(23, 0)))) {
            return Chronotype.DOVE;
        }

        boolean isOwl = sleepTime.isAfter(LocalTime.of(23, 0))
                && wakeTime.isAfter(LocalTime.of(9, 0));

        boolean isLark = sleepTime.isBefore(LocalTime.of(22, 0))
                && wakeTime.isBefore(LocalTime.of(7, 0));

        if (isOwl) {
            return Chronotype.OWL;
        } else if (isLark) {
            return Chronotype.LARK;
        } else {
            return Chronotype.DOVE;
        }
    }

    private Chronotype determineDominantChronotype(Map<Chronotype, Integer> counts) {
        int owlCount = counts.get(Chronotype.OWL);
        int larkCount = counts.get(Chronotype.LARK);
        int doveCount = counts.get(Chronotype.DOVE);

        if (owlCount > larkCount && owlCount > doveCount) {
            return Chronotype.OWL;
        } else if (larkCount > owlCount && larkCount > doveCount) {
            return Chronotype.LARK;
        } else {
            return Chronotype.DOVE;
        }
    }
}
