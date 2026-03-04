package com.agrisenegal.agrisenegal_api.auth.exception;

/**
 * Exception lancée lorsqu'un utilisateur n'a pas la permission de
 * modifier ou supprimer une ressource (403 Forbidden).
 */
public class UnauthorizedActionException extends RuntimeException {

    public UnauthorizedActionException(String message) {
        super(message);
    }
}