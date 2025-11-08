package com.enterprise.equipment;

import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;

/**
 * Unit test for EquipmentManagementApp
 */
public class EquipmentManagementAppTest extends TestCase {
    
    /**
     * Create the test case
     *
     * @param testName name of the test case
     */
    public EquipmentManagementAppTest(String testName) {
        super(testName);
    }

    /**
     * @return the suite of tests being tested
     */
    public static Test suite() {
        return new TestSuite(EquipmentManagementAppTest.class);
    }

    /**
     * Rigorous Test
     */
    public void testApp() {
        assertTrue(true);
    }
}

