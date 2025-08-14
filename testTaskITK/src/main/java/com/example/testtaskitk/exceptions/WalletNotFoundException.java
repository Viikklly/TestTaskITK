package com.example.testtaskitk.exceptions;

import jakarta.persistence.EntityNotFoundException;

public class WalletNotFoundException extends EntityNotFoundException {
    public WalletNotFoundException(String message) {
        super(message);
    }
}
