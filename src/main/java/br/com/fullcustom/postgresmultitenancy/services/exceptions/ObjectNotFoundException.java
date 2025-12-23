package br.com.fullcustom.postgresmultitenancy.services.exceptions;

import org.springframework.stereotype.Service;

@Service
public class ObjectNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public ObjectNotFoundException(String msg) {
        super(msg);
    }
}
