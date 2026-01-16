package com.khan366kos.models

import org.jetbrains.exposed.sql.Table

object Tasks : Table() {
    val id = integer("id").autoIncrement()
    val title = varchar("title", 255)
    val description = text("description")
    val performer = varchar("performer", 255)
    val priority = varchar("priority", 50)

    override val primaryKey = PrimaryKey(id)
}