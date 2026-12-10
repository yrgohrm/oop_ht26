import java.util.*;

void main() {
    WeatherObservation obs1 = new WeatherObservation("Göteborg", MeasuringType.TEMPERATURE, 2);
    WeatherObservation obs2 = new WeatherObservation("Kairo", MeasuringType.TEMPERATURE, 23);
    WeatherObservation obs3 = new WeatherObservation("Göteborg", MeasuringType.INSOLATION, 200);
    WeatherObservation obs4 = new WeatherObservation("Malmö", MeasuringType.WIND, 0.4);
    WeatherObservation obs5 = new WeatherObservation("Göteborg", MeasuringType.TEMPERATURE, 3);
    WeatherObservation obs6 = new WeatherObservation("Falun", MeasuringType.TEMPERATURE, 3);

    List<WeatherObservation> observations = new ArrayList<>(List.of(obs1, obs2, obs3, obs4, obs5, obs6));

    Collections.sort(observations);
    
    for (WeatherObservation weatherObservation : observations) {
        System.out.println(weatherObservation);
    }
}