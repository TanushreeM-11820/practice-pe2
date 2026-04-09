import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

public class Q2d {

    // 2d. Find MRT stations shared by flats with rent difference > X
    public static List<String> getMRTStationsWithLargeRentGap(List<Flat> flats, double rentThreshold) {
        /*List<String> result = new ArrayList<>();

        for (int i = 0; i < flats.size(); i++) {
            Flat f1 = flats.get(i);
            for (int j = i + 1; j < flats.size(); j++) {
                Flat f2 = flats.get(j);

                double rentDiff = Math.abs(f1.getRent() - f2.getRent());
                if (rentDiff > rentThreshold) {
                    for (String station : f1.getNearbyMRTStations()) {
                        if (f2.getNearbyMRTStations().contains(station) && !result.contains(station)) {
                            result.add(station);
                        }
                    }
                }
            }
        }

        Collections.sort(result);
        return result;*/
      return flats.stream().map(x -> flats.stream().flatMap(y -> List.of(x.getRent() - y.getRent()).stream()).filter(rent -> rent > rentThreshold))
        .flatMap(x -> x.getNearbyMRTStations().stream())
        .distinct()
        .sorted()
        .toList();
    }
}

// ugh a lot of my test cases arent passing idk why :(}
