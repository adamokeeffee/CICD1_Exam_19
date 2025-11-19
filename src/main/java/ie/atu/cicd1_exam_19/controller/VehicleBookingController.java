package ie.atu.cicd1_exam_19.controller;

import ie.atu.cicd1_exam_19.Service.VehicleBookingService;
import ie.atu.cicd1_exam_19.model.VehicleBooking;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static io.swagger.v3.core.util.PrimitiveType.URL;

@RestController
@RequestMapping("/api/Bookings")
public class VehicleBookingController {

    private final VehicleBookingService
    public VehicleBookingController(VehicleBookingService){this.Service = Service}

@GetMapping
public ResponseEntity<List<VehicleBooking>>getAll(){
    return ResponseEntity.ok(Service.findAll());
    }

    @GetMapping("/{regNumber}")
    public ResponseEntity<VehicleBooking> create(@PathVariable String regNumber){
        Optional<VehicleBooking> maybe = Service.findByAll(regNumber);
        if (maybe.isPresent()) {
            return ResponseEntity.ok(maybe.get());
        }else{
            return ResponseEntity.notFound().build();
        }
    }


    @PostMapping
    public ResponseEntity<VehicleBooking> create(@Valid @RequestBody String VehicleBooking){
        //VehicleBooking created = Service.create(b);
        return ResponseEntity
                .created(URL.createProperty("/api/Bookings" + ((VehicleBooking) created ).getDriverName()))
                .bodycreated;
    }

    @DeleteMapping("/{regNumber}")
    public ResponseEntity<void> delete(@PathVariable String regNumber){
     boolean deleted = Service.delete(regNumber);
     return deleted ? ResponseEntity . noContent().build() : ResponseEntity . notFound().build();
    }

    @PutMapping("/{regNumber}")
    public ResponseEntity<VehicleBooking> update(@Valid @RequestBody @PathVariable String regNumber ){
        return Service.update(regNumber)
                .map(ResponseEntity :: ok)
                .ores
    }
}
