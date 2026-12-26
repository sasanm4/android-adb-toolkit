package com.sasanm.geekhelp

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/** Unit tests for SupportContent. Add testImplementation("junit:junit:4.13.2"). */
class SupportContentTest {

    @Test fun evmAddressRecognized() {
        assertTrue(SupportContent.checkAddressFormat("0x" + "a".repeat(40)).contains("EVM address"))
    }

    @Test fun tronAddressRecognized() {
        assertTrue(SupportContent.checkAddressFormat("T" + "1".repeat(33)).contains("TRON"))
    }

    @Test fun unknownFormatRejected() {
        assertTrue(SupportContent.checkAddressFormat("hello").contains("not recognized"))
    }

    @Test fun secretDetection() {
        assertTrue(SupportContent.containsSecret("my seed phrase is ..."))
        assertFalse(SupportContent.containsSecret("deposit not arriving on TRC-20"))
    }

    @Test fun contentPresent() {
        assertTrue(SupportContent.checklist.size >= 5)
        assertTrue(SupportContent.templates.getValue("safety").second.contains("never share"))
    }
}
