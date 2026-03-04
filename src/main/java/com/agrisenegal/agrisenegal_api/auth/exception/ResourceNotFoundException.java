package com.agrisenegal.agrisenegal_api.auth.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * Exception personnalisée qui renvoie un code d'état HTTP 404 (NOT FOUND)
 * lorsqu'une ressource demandée n'existe pas (ex: utilisateur non trouvé par ID).
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}