package ucentral.edu.co.manejadorSalon.servicios;

import ucentral.edu.co.manejadorSalon.entidades.Salon;
import ucentral.edu.co.manejadorSalon.repositorios.repositorioSalones;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@AllArgsConstructor
@NoArgsConstructor
public class servicioSalones {

    @Autowired
    private repositorioSalones repositorioSalones;

    public void registrar(Salon salon){
        this.repositorioSalones.save(salon);
    }
    public void actualizar(Salon salon){
        this.repositorioSalones.save(salon);
    }
    public List<Salon> consultarTodos(){
        return this.repositorioSalones.findAll();
    }
}
