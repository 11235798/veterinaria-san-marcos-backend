package cl.duoc.tienda.ms_clinica.config;

import cl.duoc.tienda.ms_clinica.model.Categoria;
import cl.duoc.tienda.ms_clinica.model.Producto;
import cl.duoc.tienda.ms_clinica.repository.CategoriaRepository;
import cl.duoc.tienda.ms_clinica.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class CatalogoDataLoader implements CommandLineRunner {

    private final CategoriaRepository categoriaRepository;
    private final ProductoRepository productoRepository;

    @Override
    public void run(String... args) {
        // 1. Cargar categorías existentes para evitar duplicados
        Map<String, Categoria> categorias = new HashMap<>();
        for (Categoria c : categoriaRepository.findAll()) {
            categorias.put(c.getNombre(), c);
        }

        // Categorías de Servicios (6)
        guardarCategoria(categorias, "Consultas", "Consultas veterinarias generales, urgencias y controles");
        guardarCategoria(categorias, "Vacunación", "Servicios clínicos de aplicación de vacunas");
        guardarCategoria(categorias, "Cirugía", "Procedimientos quirúrgicos y esterilizaciones");
        guardarCategoria(categorias, "Desparasitación", "Desparasitación interna y externa en clínica");
        guardarCategoria(categorias, "Exámenes", "Exámenes de laboratorio e imagenología");
        guardarCategoria(categorias, "Otros", "Servicios complementarios, higiene y hospitalización");

        // Categorías de Medicamentos y Vacunas en Stock (9)
        guardarCategoria(categorias, "Antibióticos", "Medicamentos antibacterianos de uso veterinario");
        guardarCategoria(categorias, "Antiparasitarios", "Tratamientos orales y pipetas antiparasitarias");
        guardarCategoria(categorias, "Antiinflamatorios", "Fármacos antiinflamatorios para mascotas");
        guardarCategoria(categorias, "Dermatología", "Shampoos y tratamientos dermatológicos");
        guardarCategoria(categorias, "Digestivo", "Probióticos y protectores gástricos veterinarios");
        guardarCategoria(categorias, "Cardíaco", "Medicamentos para afecciones cardíacas");
        guardarCategoria(categorias, "Analgésicos", "Tratamientos para el manejo del dolor");
        guardarCategoria(categorias, "Vacunas", "Stock de dosis de vacunas caninas y felinas");
        guardarCategoria(categorias, "Suplementos", "Suplementos nutricionales y articulares");

        // 2. Cargar nombres de productos/servicios existentes para evitar duplicados
        Set<String> productosExistentes = new HashSet<>();
        for (Producto p : productoRepository.findAll()) {
            productosExistentes.add(p.getNombre());
        }

        // --- SERVICIOS (31) --- (Stock 999 para permitir agendamiento/facturación en boletas)
        guardarProducto(productosExistentes, categorias, "Consulta general", "[SV001] Especie: Perro / Gato | Duración: 30 min", 15000, 999, "Consultas");
        guardarProducto(productosExistentes, categorias, "Consulta urgencia", "[SV002] Especie: Perro / Gato | Duración: 30 min | Fuera de horario +$10.000", 25000, 999, "Consultas");
        guardarProducto(productosExistentes, categorias, "Control postoperatorio", "[SV003] Especie: Perro / Gato | Duración: 20 min", 10000, 999, "Consultas");
        guardarProducto(productosExistentes, categorias, "Consulta ave / conejo", "[SV004] Especie: Ave / Conejo | Duración: 30 min", 18000, 999, "Consultas");
        guardarProducto(productosExistentes, categorias, "Segunda opinión médica", "[SV005] Especie: Todas | Duración: 40 min | Requiere ficha previa", 20000, 999, "Consultas");

        guardarProducto(productosExistentes, categorias, "Vacuna antirrábica canina", "[VA001] Especie: Perro | Duración: 10 min | Obligatoria por ley", 12000, 999, "Vacunación");
        guardarProducto(productosExistentes, categorias, "Vacuna sextuple canina", "[VA002] Especie: Perro | Duración: 10 min | Refuerzo anual", 18000, 999, "Vacunación");
        guardarProducto(productosExistentes, categorias, "Vacuna bivalente felina", "[VA003] Especie: Gato | Duración: 10 min | Refuerzo anual", 15000, 999, "Vacunación");
        guardarProducto(productosExistentes, categorias, "Vacuna triple felina", "[VA004] Especie: Gato | Duración: 10 min | Refuerzo anual", 17000, 999, "Vacunación");
        guardarProducto(productosExistentes, categorias, "Vacuna Bordetella canina", "[VA005] Especie: Perro | Duración: 10 min | Tos de las perreras", 14000, 999, "Vacunación");
        guardarProducto(productosExistentes, categorias, "Vacuna antirrábica felina", "[VA006] Especie: Gato | Duración: 10 min", 12000, 999, "Vacunación");

        guardarProducto(productosExistentes, categorias, "Esterilización hembra canina", "[CI001] Especie: Perra | Duración: 90 min | Incluye anestesia y hospitalización 24h", 80000, 999, "Cirugía");
        guardarProducto(productosExistentes, categorias, "Esterilización macho canino", "[CI002] Especie: Perro | Duración: 60 min | Incluye anestesia", 60000, 999, "Cirugía");
        guardarProducto(productosExistentes, categorias, "Esterilización hembra felina", "[CI003] Especie: Gata | Duración: 60 min | Incluye anestesia y hospitalización 12h", 65000, 999, "Cirugía");
        guardarProducto(productosExistentes, categorias, "Esterilización macho felino", "[CI004] Especie: Gato | Duración: 45 min | Incluye anestesia", 50000, 999, "Cirugía");
        guardarProducto(productosExistentes, categorias, "Extirpación de tumor cutáneo", "[CI005] Especie: Perro / Gato | Duración: 60 min | Precio referencial; varía según tamaño", 120000, 999, "Cirugía");
        guardarProducto(productosExistentes, categorias, "Cesárea de urgencia", "[CI006] Especie: Perra / Gata | Duración: 120 min", 180000, 999, "Cirugía");

        guardarProducto(productosExistentes, categorias, "Desparasitación interna pequeños (<10 kg)", "[DE001] Especie: Perro | Duración: 5 min", 8000, 999, "Desparasitación");
        guardarProducto(productosExistentes, categorias, "Desparasitación interna medianos (10-25 kg)", "[DE002] Especie: Perro | Duración: 5 min", 9500, 999, "Desparasitación");
        guardarProducto(productosExistentes, categorias, "Desparasitación interna grandes (>25 kg)", "[DE003] Especie: Perro | Duración: 5 min", 11000, 999, "Desparasitación");
        guardarProducto(productosExistentes, categorias, "Desparasitación interna felina", "[DE004] Especie: Gato | Duración: 5 min", 8000, 999, "Desparasitación");
        guardarProducto(productosExistentes, categorias, "Antiparasitario externo (pipeta)", "[DE005] Especie: Perro / Gato | Duración: 5 min | Incluye aplicación", 7500, 999, "Desparasitación");

        guardarProducto(productosExistentes, categorias, "Hemograma completo", "[EX001] Especie: Perro / Gato | Duración: 30 min | Resultado en 24-48 h", 22000, 999, "Exámenes");
        guardarProducto(productosExistentes, categorias, "Perfil bioquímico completo", "[EX002] Especie: Perro / Gato | Duración: 30 min | Resultado en 24-48 h", 35000, 999, "Exámenes");
        guardarProducto(productosExistentes, categorias, "Radiografía (1 proyección)", "[EX003] Especie: Perro / Gato | Duración: 20 min", 28000, 999, "Exámenes");
        guardarProducto(productosExistentes, categorias, "Ecografía abdominal", "[EX004] Especie: Perro / Gato | Duración: 30 min", 45000, 999, "Exámenes");
        guardarProducto(productosExistentes, categorias, "Test de leishmaniasis", "[EX005] Especie: Perro | Duración: 20 min", 18000, 999, "Exámenes");

        guardarProducto(productosExistentes, categorias, "Corte de uñas", "[OT001] Especie: Perro / Gato | Duración: 15 min", 5000, 999, "Otros");
        guardarProducto(productosExistentes, categorias, "Limpieza dental", "[OT002] Especie: Perro / Gato | Duración: 45 min | Requiere anestesia", 55000, 999, "Otros");
        guardarProducto(productosExistentes, categorias, "Microchip identificación", "[OT003] Especie: Perro / Gato | Duración: 10 min | Incluye registro", 15000, 999, "Otros");
        guardarProducto(productosExistentes, categorias, "Hospitalización (por día)", "[OT004] Especie: Perro / Gato | Duración: 24 h | Incluye monitoreo y alimentación básica", 30000, 999, "Otros");

        // --- MEDICAMENTOS Y VACUNAS EN STOCK (22) ---
        guardarProducto(productosExistentes, categorias, "Amoxibay 250mg", "[ME001] Amoxicilina - Blíster 10 comp. | Especie: Perro / Gato", 4200, 45, "Antibióticos");
        guardarProducto(productosExistentes, categorias, "Enrox 50mg", "[ME002] Enrofloxacino - Blíster 10 comp. | Especie: Perro / Gato", 6800, 30, "Antibióticos");
        guardarProducto(productosExistentes, categorias, "Metrobay 250mg", "[ME003] Metronidazol - Blíster 10 comp. | Especie: Perro / Gato", 3900, 28, "Antibióticos");

        guardarProducto(productosExistentes, categorias, "Nexgard", "[ME004] Afoxolaner - Masticable 1 unid. | Especie: Perro", 9500, 60, "Antiparasitarios");
        guardarProducto(productosExistentes, categorias, "Bravecto", "[ME005] Fluralaner - Masticable 1 unid. | Especie: Perro", 18900, 40, "Antiparasitarios");
        guardarProducto(productosExistentes, categorias, "Revolution Plus", "[ME006] Selamectina+Sarolaner - Pipeta 1 unid. | Especie: Gato", 14500, 35, "Antiparasitarios");
        guardarProducto(productosExistentes, categorias, "Drontal Plus", "[ME007] Praziquantel+Pamoato - Comprimido 1 unid. | Especie: Perro", 3200, 80, "Antiparasitarios");
        guardarProducto(productosExistentes, categorias, "Milbemax Gato", "[ME008] Milbemicina+Praziq. - Comprimido 2 unid. | Especie: Gato", 6800, 50, "Antiparasitarios");

        guardarProducto(productosExistentes, categorias, "Meloxicam 1mg", "[ME009] Meloxicam - Blíster 10 comp. | Especie: Perro / Gato", 4500, 55, "Antiinflamatorios");
        guardarProducto(productosExistentes, categorias, "Carprofen 50mg", "[ME010] Carprofeno - Blíster 10 comp. | Especie: Perro", 9800, 30, "Antiinflamatorios");

        guardarProducto(productosExistentes, categorias, "Clorhexidina shampoo", "[ME011] Clorhexidina 2% - Frasco 250ml | Especie: Perro / Gato", 8900, 25, "Dermatología");
        guardarProducto(productosExistentes, categorias, "Malaseb shampoo", "[ME012] Miconazol+Clorhex. - Frasco 250ml | Especie: Perro / Gato", 12500, 20, "Dermatología");
        guardarProducto(productosExistentes, categorias, "Apoquel 16mg", "[ME013] Oclacitinib - Blíster 10 comp. | Especie: Perro", 22000, 18, "Dermatología");

        guardarProducto(productosExistentes, categorias, "Probifor", "[ME014] Bacillus clausii - Sobre 5ml x10 | Especie: Perro / Gato", 5600, 40, "Digestivo");
        guardarProducto(productosExistentes, categorias, "Omeprazol 10mg vet", "[ME015] Omeprazol - Blíster 10 comp. | Especie: Perro / Gato", 3800, 35, "Digestivo");

        guardarProducto(productosExistentes, categorias, "Vetmedin 2.5mg", "[ME016] Pimobendan - Blíster 10 comp. | Especie: Perro", 28000, 15, "Cardíaco");
        guardarProducto(productosExistentes, categorias, "Tramadol 50mg vet", "[ME017] Tramadol - Blíster 10 comp. | Especie: Perro", 5200, 22, "Analgésicos");

        guardarProducto(productosExistentes, categorias, "Nobivac DHPPi", "[ME018] Vacuna polivalente - Vial 1 dosis | Especie: Perro", 8500, 48, "Vacunas");
        guardarProducto(productosExistentes, categorias, "Nobivac Rabies", "[ME019] Vacuna antirrábica - Vial 1 dosis | Especie: Perro / Gato", 5800, 60, "Vacunas");
        guardarProducto(productosExistentes, categorias, "Felocell CVR", "[ME020] Vacuna triple felina - Vial 1 dosis | Especie: Gato", 7200, 36, "Vacunas");

        guardarProducto(productosExistentes, categorias, "Omega vet 3-6-9", "[ME021] Ácidos grasos omega - Frasco 100ml | Especie: Perro / Gato", 9900, 30, "Suplementos");
        guardarProducto(productosExistentes, categorias, "Condrovet forte", "[ME022] Condroitín+Glucos. - Blíster 30 comp. | Especie: Perro", 14500, 25, "Suplementos");
    }

    private void guardarCategoria(Map<String, Categoria> existentes, String nombre, String descripcion) {
        if (!existentes.containsKey(nombre)) {
            Categoria c = new Categoria();
            c.setNombre(nombre);
            c.setDescripcion(descripcion);
            existentes.put(nombre, categoriaRepository.save(c));
        }
    }

    private void guardarProducto(Set<String> existentes, Map<String, Categoria> categorias,
                                 String nombre, String descripcion, int precio, int stock, String nombreCategoria) {
        if (!existentes.contains(nombre)) {
            Producto p = new Producto();
            p.setNombre(nombre);
            p.setDescripcion(descripcion);
            p.setPrecio(precio); // Si en tu entidad precio es Double usa: (double) precio | Si es BigDecimal usa: BigDecimal.valueOf(precio)
            p.setStock(stock);
            p.setCategoria(categorias.get(nombreCategoria));
            productoRepository.save(p);
            existentes.add(nombre);
        }
    }
}