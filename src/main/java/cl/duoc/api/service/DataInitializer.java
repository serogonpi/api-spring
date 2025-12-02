package cl.duoc.api.service;

import cl.duoc.api.model.Presupuesto;
import cl.duoc.api.model.TipoProyecto;
import cl.duoc.api.repository.PresupuestoRepository;
import cl.duoc.api.repository.TipoProyectoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final TipoProyectoRepository tipoProyectoRepository;
    private final PresupuestoRepository presupuestoRepository;

    @Override
    public void run(String... args) {
        // Cargar tipos de proyecto si la tabla está vacía
        if (tipoProyectoRepository.count() == 0) {
            List<TipoProyecto> tipos = new ArrayList<>();
            tipos.add(new TipoProyecto("sitio-web", "Sitio Web Corporativo"));
            tipos.add(new TipoProyecto("ecommerce", "Tienda Online"));
            tipos.add(new TipoProyecto("aplicacion", "Aplicación Web"));
            tipos.add(new TipoProyecto("rediseño", "Rediseño de Sitio"));
            tipos.add(new TipoProyecto("mantenimiento", "Mantenimiento Web"));
            tipos.add(new TipoProyecto("consultoria", "Consultoría"));
            tipos.add(new TipoProyecto("otro", "Otro"));

            tipoProyectoRepository.saveAll(tipos);
            System.out.println("✅ Tipos de proyecto cargados: " + tipos.size());
        }

        // Cargar presupuestos si la tabla está vacía
        if (presupuestoRepository.count() == 0) {
            List<Presupuesto> presupuestos = new ArrayList<>();
            presupuestos.add(new Presupuesto("menos-500.000", "Menos de $500.000"));
            presupuestos.add(new Presupuesto("500.000-1.000.000", "$500.000 - $1.000.000"));
            presupuestos.add(new Presupuesto("1.000.000-1.500.000", "$1.000.000 - $1.500.000"));
            presupuestos.add(new Presupuesto("1.500.000-2.000.000", "$1.500.000 - $2.000.000"));
            presupuestos.add(new Presupuesto("mas-2.000.000", "Más de $2.000.000"));

            presupuestoRepository.saveAll(presupuestos);
            System.out.println("✅ Presupuestos cargados: " + presupuestos.size());
        }

        System.out.println("🚀 API lista en http://localhost:5000");
    }
}