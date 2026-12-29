package io.micronaut.testresources.docs.wiremock

// tag::imports[]
import com.github.tomakehurst.wiremock.client.WireMock
import io.micronaut.context.annotation.Value
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import org.junit.jupiter.api.Test

import java.net.URI
import scala.compiletime.uninitialized
// end::imports[]

import com.github.tomakehurst.wiremock.WireMockServer
import com.github.tomakehurst.wiremock.core.WireMockConfiguration
import io.micronaut.core.annotation.ReflectiveAccess
import io.micronaut.test.extensions.testresources.TestResourcesPropertyProvider
import io.micronaut.test.extensions.testresources.annotation.TestResourcesProperties
import org.junit.jupiter.api.Assertions.assertEquals

import scala.jdk.CollectionConverters.*

@TestResourcesProperties(providers = Array(classOf[WireMockClientTest.WireMockProvider]))
// tag::clazz[]
@MicronautTest
class WireMockClientTest:

  @Value("${wiremock.url}") // <1>
  private var wireMockUrl: String = uninitialized

  @Test
  def theWireMockClientIsConfiguredWithTheContainerUrl(): Unit =
    val uri = URI.create(wireMockUrl)
    WireMock.configureFor(uri.getHost, uri.getPort) // <2>
    // end::clazz[]
    try
      WireMock.stubFor(WireMock.get("/hello").willReturn(WireMock.ok()))
      assertEquals(1, WireMockClientTest.server.getStubMappings.size)
    finally WireMockClientTest.server.stop()

object WireMockClientTest:

  // Chooses a free port when it starts, so no other process can take the port first
  private lazy val server =
    val server = WireMockServer(WireMockConfiguration.options().dynamicPort())
    server.start()
    server

  @ReflectiveAccess
  class WireMockProvider extends TestResourcesPropertyProvider:

    override def provide(testProperties: java.util.Map[String, Object]): java.util.Map[String, String] =
      Map("wiremock.url" -> server.baseUrl).asJava
