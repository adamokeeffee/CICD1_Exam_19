package ie.atu.cicd1_exam_19.Service;

import ie.atu.cicd1_exam_19.model.VehicleBooking;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static java.util.Optional.empty;


public class VehicleBookingService {
    private final List <VehicleBooking> store = new ArrayList<>();
    public List<VehicleBooking> findByregNumber(){
        return new ArrayList<>(store);
    }

    public Optional<String> findbyAll(String regNumber){
        for(VehicleBooking : store  ){
            if(VehicleBooking( .equals(regNumber)) {
                return Optional.of(regNumber);
            }
            return.empty();
        }
    }

}
