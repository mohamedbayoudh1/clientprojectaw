package com.example.banking.entities;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;

public class ScriptEngineProvider {

    private static final ScriptEngine ENGINE;

    static {
        ScriptEngineManager manager = new ScriptEngineManager();
        ENGINE = manager.getEngineByName("JavaScript");

        if (ENGINE == null) {
            throw new IllegalStateException("No JavaScript engine available. Ensure Nashorn is added as a dependency.");
        }
    }

    public static ScriptEngine getEngine() {
        return ENGINE;
    }
}

