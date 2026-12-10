import java.util.*;

public record WeatherObservation(String station, MeasuringType type, double value)
        implements Comparable<WeatherObservation> {

    private static final Comparator<WeatherObservation> comparator = Comparator.comparing(WeatherObservation::type)
            .thenComparingDouble(WeatherObservation::value)
            .thenComparing(WeatherObservation::station);

    @Override
    public int compareTo(WeatherObservation o) {
        return comparator.compare(this, o);
    }

}
