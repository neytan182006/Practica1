package com.practica01.service;

import com.practica01.domain.Suculenta;
import com.practica01.repository.SuculentaRepository;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class SuculentaService {

    // El repositorio es final para asegurar la inmutabilidad
    private final SuculentaRepository suculentaRepository;
    private final FirebaseStorageService firebaseStorageService;

    public SuculentaService(SuculentaRepository suculentaRepository, FirebaseStorageService firebaseStorageService) {
        this.suculentaRepository = suculentaRepository;
        this.firebaseStorageService = firebaseStorageService;
    }

    @Transactional(readOnly = true)
    public List<Suculenta> getSuculentas(boolean activo) {
        if (activo) { //Sólo activas...
            return suculentaRepository.findByActivoTrue();
        }
        return suculentaRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<Suculenta> getSuculenta(Integer idSuculenta) {
        return suculentaRepository.findById(idSuculenta);
    }

    @Transactional
    public void save(Suculenta suculenta, MultipartFile imagenFile) {
        suculenta = suculentaRepository.save(suculenta);
        if (!imagenFile.isEmpty()) { //Si no está vacío... pasaron una imagen...
            try {
                String rutaImagen = firebaseStorageService.uploadImage(
                        imagenFile, "suculenta",
                        suculenta.getIdSuculenta());
                suculenta.setRutaImagen(rutaImagen);
                suculentaRepository.save(suculenta);
            } catch (IOException e) {

            }
        }
    }

    @Transactional
    public void delete(Integer idSuculenta) {
        // Verifica si la suculenta existe antes de intentar eliminarla
        if (!suculentaRepository.existsById(idSuculenta)) {
            // Lanza una excepción para indicar que el registro no fue encontrado
            throw new IllegalArgumentException("La suculenta con ID " + idSuculenta + " no existe.");
        }
        try {
            suculentaRepository.deleteById(idSuculenta);
        } catch (DataIntegrityViolationException e) {
            // Lanza una nueva excepción para encapsular el problema de integridad de datos
            throw new IllegalStateException("No se puede eliminar la suculenta. Tiene datos asociados.", e);
        }
    }
}
