package com.hs.app;


import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;


public class UserConfig {

    // ==================== ATTRIBUTS ==================== //

    /** Fichier de configuration */private static final File CONFIG_FILE = new File("config.json");
    /** Outil pour lire et écrire */private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    
}
