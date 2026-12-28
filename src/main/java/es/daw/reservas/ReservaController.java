package es.daw.reservas;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ReservaController {
    @Value("${app.version}") String version;
    @Value("${app.instance}") String instance;

    @GetMapping("/info")
    public Map<String, String> info() {
        return Map.of("aplicacion", "reservas", "version", version, "instancia", instance);
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }

    @GetMapping("/actividades")
    public List<Map<String,Object>> actividades() {
        return List.of(
            Map.of("id",1,"nombre","Visita guiada","plazas",12),
            Map.of("id",2,"nombre","Ruta por la ciudad","plazas",8),
            Map.of("id",3,"nombre","Taller de fotografia","plazas",6)
        );
    }
}
