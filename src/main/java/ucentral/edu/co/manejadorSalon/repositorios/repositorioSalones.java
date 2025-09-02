package ucentral.edu.co.manejadorSalon.repositorios;

import ucentral.edu.co.manejadorSalon.entidades.Salon;
import org.springframework.data.jpa.repository.JpaRepository;

public interface repositorioSalones extends JpaRepository<Salon, Long>{
}
