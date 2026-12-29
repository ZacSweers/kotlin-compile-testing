package com.tschuchort.compiletesting

import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull
import org.junit.Test

class UtilsTest {
  @Test
  fun `withSystemProperty restores nested values and clears an initially absent property`() {
    val key = "com.tschuchort.compiletesting.test.property"
    val previous = System.clearProperty(key)
    try {
      withSystemProperty(key, "outer") {
        assertFailsWith<IllegalStateException> {
          withSystemProperty(key, "inner") {
            assertEquals("inner", System.getProperty(key))
            error("failed compilation")
          }
        }
        assertEquals("outer", System.getProperty(key))
      }
      assertNull(System.getProperty(key))
    } finally {
      if (previous == null) System.clearProperty(key) else System.setProperty(key, previous)
    }
  }
}
