package com.pik.core.security

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PiiLogRedactorTest {
    @Test
    fun `redacts bearer tokens, emails, phones and query params`() {
        val raw = "GET https://api.pik.app/v1/users?token=secret123 Bearer abc.def.ghi user@example.com +919876543210"
        val clean = PiiLogRedactor.redact(raw)

        assertFalse(clean.contains("secret123"))
        assertFalse(clean.contains("abc.def.ghi"))
        assertFalse(clean.contains("user@example.com"))
        assertFalse(clean.contains("9876543210"))
        assertTrue(clean.contains("[REDACTED_TOKEN]"))
        assertTrue(clean.contains("[REDACTED_EMAIL]"))
    }
}
