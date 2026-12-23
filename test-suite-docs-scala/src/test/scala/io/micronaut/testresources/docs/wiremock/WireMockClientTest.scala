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
import io.micronaut.context.annotation.Property
import org.junit.jupiter.api.Assertions.assertEquals

@Property(name = "wiremock.url", value = "http://localhost:${random.port}")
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
    val server = WireMockServer(uri.getPort)
    server.start()
    try
      WireMock.stubFor(WireMock.get("/hello").willReturn(WireMock.ok()))
      assertEquals(1, server.getStubMappings.size)
    finally server.stop()
