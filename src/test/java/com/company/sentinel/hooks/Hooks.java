package com.company.sentinel.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void beforeScenario() {
        // Setup, auth token, logging
    }

    @After
    public void afterScenario() {
        // Cleanup if required
    }
}
