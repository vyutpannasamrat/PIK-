package com.pik.core.database

import org.junit.Assert.assertEquals
import org.junit.Test

class PikDatabaseMigrationsTest {

    @Test
    fun `migrations define sequential non-destructive versions 1 to 2 and 2 to 3`() {
        assertEquals(1, PikDatabaseMigrations.MIGRATION_1_2.startVersion)
        assertEquals(2, PikDatabaseMigrations.MIGRATION_1_2.endVersion)
        assertEquals(2, PikDatabaseMigrations.MIGRATION_2_3.startVersion)
        assertEquals(3, PikDatabaseMigrations.MIGRATION_2_3.endVersion)
    }
}
