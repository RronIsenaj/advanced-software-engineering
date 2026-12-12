import java.util.ArrayList;
import java.util.List;

class memorystore{
    final List<Reservation> reservations = new ArrayList<>();

    public void save(Reservation r){
        reservations.add(r);
    }

    public int count(){
        return reservations.size();
    }
}