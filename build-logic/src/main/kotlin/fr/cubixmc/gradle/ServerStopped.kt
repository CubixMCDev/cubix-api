package fr.cubixmc.gradle

import java.net.InetSocketAddress
import java.net.Socket
import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.TaskAction

/**
 * Refuse de remplacer le jar d'un serveur de test encore lancé : ses classes pas encore lues
 * deviendraient illisibles. Forcer quand même : `-Pforce`.
 */
abstract class ServerStopped : DefaultTask() {

    @get:Input
    abstract val port: Property<Int>

    @get:Input
    abstract val force: Property<Boolean>

    init {
        group = "cubix"
        description = "Vérifie que le serveur de test est arrêté avant de remplacer son jar."
        force.convention(project.providers.gradleProperty("force").map { true }.orElse(false))
        outputs.upToDateWhen { false }
    }

    @TaskAction
    fun check() {
        val running = runCatching {
            Socket().use { it.connect(InetSocketAddress("127.0.0.1", port.get()), 300) }
        }.isSuccess
        if (running && !force.get()) {
            throw GradleException("Serveur de test encore lancé (port ${port.get()}) : l'arrêter d'abord. Forcer : -Pforce")
        }
    }
}
