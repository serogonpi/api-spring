package cl.duoc.api.controller;

import cl.duoc.api.model.Contacto;
import cl.duoc.api.model.Presupuesto;
import cl.duoc.api.model.TipoProyecto;
import cl.duoc.api.repository.ContactoRepository;
import cl.duoc.api.repository.PresupuestoRepository;
import cl.duoc.api.repository.TipoProyectoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class FormularioController {

    private final TipoProyectoRepository tipoProyectoRepository;
    private final PresupuestoRepository presupuestoRepository;
    private final ContactoRepository contactoRepository;

    /**
     * Obtener tipos de proyecto para el select del formulario
     * GET /api/tipos-proyecto
     */
    @GetMapping("/tipos-proyecto")
    public List<TipoProyecto> getTiposProyecto() {
        return tipoProyectoRepository.findAll();
    }

    /**
     * Obtener presupuestos para el select del formulario
     * GET /api/presupuestos
     */
    @GetMapping("/presupuestos")
    public List<Presupuesto> getPresupuestos() {
        return presupuestoRepository.findAll();
    }

    /**
     * Guardar contacto enviado desde el formulario
     * POST /api/contact
     */
    @PostMapping("/contact")
    public ResponseEntity<Map<String, Object>> crearContacto(@RequestBody Contacto contacto) {
        Contacto guardado = contactoRepository.save(contacto);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Contacto guardado exitosamente");
        response.put("data", guardado);

        return ResponseEntity.ok(response);
    }

    /**
     * Listar todos los contactos guardados
     * GET /api/contactos
     */
    @GetMapping("/contactos")
    public List<Contacto> listarContactos() {
        return contactoRepository.findAll();
    }

    /**
     * Obtener un contacto específico por ID
     * GET /api/contactos/{id}
     */
    @GetMapping("/contactos/{id}")
    public ResponseEntity<Contacto> obtenerContacto(@PathVariable Long id) {
        return contactoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}