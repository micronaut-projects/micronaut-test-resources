package io.micronaut.testresources.docs.core

// tag::imports[]
import io.micronaut.context.annotation.Value
import io.micronaut.core.annotation.ReflectiveAccess
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import io.micronaut.test.extensions.testresources.TestResourcesPropertyProvider
import io.micronaut.test.extensions.testresources.annotation.TestResourcesProperties
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

import java.net.URI
import scala.compiletime.uninitialized
import scala.jdk.CollectionConverters.*
// end::imports[]

// tag::test[]
@MicronautTest
@TestResourcesProperties(
  value = Array("rabbitmq.uri"), // <1>
  providers = Array(classOf[ConnectionSpec.RabbitMQProvider]) // <2>
)
class ConnectionSpec:

  @Value("${rabbitmq.servers.product-cluster.port}")
  private var productClusterPort: Int = uninitialized

  @Test
  def theProductClusterPortIsDerivedFromTheRabbitMqUri(): Unit =
    assertEquals(5672, productClusterPort)
// end::test[]

// tag::provider[]
object ConnectionSpec:

  @ReflectiveAccess
  class RabbitMQProvider extends TestResourcesPropertyProvider:

    override def provide(testProperties: java.util.Map[String, Object]): java.util.Map[String, String] =
      val uri = URI.create(testProperties.get("rabbitmq.uri").toString) // <1>
      Map("rabbitmq.servers.product-cluster.port" -> uri.getPort.toString).asJava // <2>
// end::provider[]
