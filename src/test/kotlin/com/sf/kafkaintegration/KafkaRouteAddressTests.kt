package com.sf.kafkaintegration

import org.apache.camel.impl.DefaultCamelContext
import org.apache.camel.processor.idempotent.kafka.KafkaIdempotentRepository
import org.apache.camel.support.PluginHelper
import org.apache.camel.support.ResourceHelper
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import java.util.Properties

/** Loads the YAML routes without starting them, so no broker is needed. */
class KafkaRouteAddressTests {
    private val camelContext =
        DefaultCamelContext().also { context ->
            val properties = Properties()
            properties["spring.kafka.bootstrap-servers"] = "kafka.example.test:19092"
            context.propertiesComponent.setInitialProperties(properties)
            context.build()
            PluginHelper.getRoutesLoader(context).loadRoutes(
                ResourceHelper.resolveMandatoryResource(context, "classpath:routes/kafka-routes.yaml"),
            )
        }

    @Test
    fun `the consumer route leaves the address to the component`() {
        val uri =
            camelContext.routeDefinitions
                .single()
                .input.endpointUri

        assertEquals("kafka:test", uri)
    }

    @Test
    fun `the idempotent repository uses the configured address`() {
        val repository =
            camelContext.registry.lookupByNameAndType(
                "kafkaIdempotentRepository",
                KafkaIdempotentRepository::class.java,
            )

        assertEquals("kafka.example.test:19092", repository!!.bootstrapServers)
    }
}
