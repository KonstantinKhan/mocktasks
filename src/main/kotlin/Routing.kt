package com.khan366kos

import com.khan366kos.models.Task
import com.khan366kos.models.Tasks
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.plugins.cors.routing.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction

fun Application.configureRouting() {
    routing {
        get("/tasks") {
            val tasks = transaction {
                Tasks.selectAll().map { row ->
                    Task(
                        id = row[Tasks.id],
                        title = row[Tasks.title],
                        description = row[Tasks.description],
                        performer = row[Tasks.performer],
                        priority = row[Tasks.priority]
                    )
                }
            }
            println("tasks: $tasks")
            call.respond(tasks)
        }
    }
}
