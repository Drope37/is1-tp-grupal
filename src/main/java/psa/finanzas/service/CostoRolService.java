package psa.finanzas.service;

import org.springframework.stereotype.Service;
import psa.finanzas.domain.CostoRol;
import psa.finanzas.infrastructure.repository.CostoRolRepository;
import java.time.LocalDate;

import java.util.List;

@Service
public class CostoRolService {
    private final CostoRolRepository costoRolRepository;

    public CostoRolService(CostoRolRepository costoRolRepository) {
        this.costoRolRepository = costoRolRepository;
    }

    public List<CostoRol> obtenerCostosVigentes() {
        return costoRolRepository.obtenerCostosVigentes();
    }

    public CostoRol obtenerCostoRol(String rolId) {
        return costoRolRepository.obtenerCostoPorRol(rolId);
    }

    public List<CostoRol> obtenerCostosPorRol(String rolId) {
        return costoRolRepository.obtenerCostosPorRol(rolId);
    }

    public CostoRol obtenerCostosPorRolPorFecha(String rolId, LocalDate fecha) {
        return costoRolRepository.obtenerCostoPorRolPorFecha(rolId, fecha);
    }
}
