package ec.edu.uteq.matriculas.component;

import org.springframework.stereotype.Component;

@Component
public class GeneradorCodigo {

    public String generar(Long id) {
        return String.format("MAT-%04d", id);
    }
}