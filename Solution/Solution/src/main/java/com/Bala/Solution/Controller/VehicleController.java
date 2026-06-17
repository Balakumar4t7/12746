package com.Bala.Solution.Controller;

import com.Bala.Solution.Service.VehicleService;
import com.Bala.Solution.model.Vehicle;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class VehicleController {

    VehicleService vehicleService;
    VehicleController(VehicleService vehicleService){
        this.vehicleService=vehicleService;
    }
    @GetMapping("/depots")
    public Vehicle getallvehicle(@RequestParam Vehicle vehicle){

    return vehicleService.getAllVehicles(vehicle);
    }
}
