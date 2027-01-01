package com.sf.kafkaintegration

import org.apache.camel.ProducerTemplate
import org.awaitility.Awaitility.await
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.system.CapturedOutput
import org.springframework.boot.test.system.OutputCaptureExtension
import java.time.Duration
import java.util.UUID

/** Needs Kafka on localhost:9092, with the `test` and `test-idempotent` topics. */
@SpringBootTest
@ExtendWith(OutputCaptureExtension::class)
class DuplicateMessagesTests {
    @Autowired private lateinit var producer: ProducerTemplate

    @Test
    fun `a message with an id already seen is skipped`(output: CapturedOutput) {
        val id = UUID.randomUUID().toString()

        publish(id, "$id-first")
        publish(id, "$id-repeated")
        // The topic has one partition, so once this one is logged the repeated one was handled.
        publish("$id-other", "$id-last")

        await().atMost(Duration.ofSeconds(30)).until { output.out.contains("$id-last") }
        assertTrue(output.out.contains("CONSUMER  $id-first"))
        assertFalse(output.out.contains("CONSUMER  $id-repeated"))
    }

    private fun publish(
        id: String,
        body: String,
    ) = producer.sendBodyAndHeader("kafka:test", body, "id", id)
}
