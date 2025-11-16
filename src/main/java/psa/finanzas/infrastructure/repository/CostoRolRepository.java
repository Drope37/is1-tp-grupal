package psa.finanzas.infrastructure.repository;

import psa.finanzas.domain.CostoRol;
import psa.finanzas.domain.Rol;
import java.util.List;
import java.util.Optional;

public interface RepositoryCostoRol {
    void guardar (CostoRol costoRol);

    Optional<CostoRol> buscarPorRol (Rol rol);

    List<CostoRol> buscarTodos();
}
