import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Stream;

public class Q2b {

    // 2b. Get total rent for a given room type
    public static double getTotalRentByRoomType(List<Flat> flats, int roomCount) {
       /* double total = 0;
        for (Flat f : flats) {
            if (f.getRooms() == roomCount) {
                total += f.getRent();
            }
        }
        return total;*/
      return flats.stream()
        .filter(x -> x.getRooms() == roomCount)
        .map(x -> x.getRent())
        .reduce(0.0 , (x, y) -> x + y);
    }

}
