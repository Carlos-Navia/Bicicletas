package com.example.bicicletas.service;

public final class AppContext {
    private static final TallerService TALLER_SERVICE = new TallerService();

    private AppContext() {
    }

    public static TallerService getTallerService() {
        return TALLER_SERVICE;
    }
}
