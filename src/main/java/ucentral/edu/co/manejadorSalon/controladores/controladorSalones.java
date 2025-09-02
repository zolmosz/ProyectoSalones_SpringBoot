package ucentral.edu.co.manejadorSalon.controladores;

import ucentral.edu.co.manejadorSalon.entidades.Salon;
import ucentral.edu.co.manejadorSalon.servicios.servicioSalones;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@RestController
@RequestMapping("/salones")
public class controladorSalones {
    @Autowired
    private servicioSalones  servicioSalones;

    @PostMapping("/")
    public void crear(@RequestBody  Salon salon){
        this.servicioSalones.registrar(salon);
    }
    @GetMapping("/")
    public List<Salon> consultar(){
        return this.servicioSalones.consultarTodos();
    }

}
