package io.micronaut.testresources.docs.mailpit

// tag::imports[]
import io.micronaut.context.annotation.Value
import io.micronaut.http.HttpRequest
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import org.junit.jupiter.api.Test

import java.net.URI
import scala.compiletime.uninitialized
// end::imports[]

import io.micronaut.context.annotation.Property
import org.junit.jupiter.api.Assertions.assertEquals

@Property(name = "mailpit.api.url", value = "http://localhost:8025")
// tag::clazz[]
@MicronautTest
class MailpitApiTest:

  @Value("${mailpit.api.url}") // <1>
  private var mailpitApiUrl: URI = uninitialized

  @Test
  def theMessagesAreListedThroughTheMailpitApi(): Unit =
    val request = HttpRequest.GET[Any](mailpitApiUrl.resolve("/api/v1/messages")) // <2>
    // end::clazz[]
    assertEquals(URI.create("http://localhost:8025/api/v1/messages"), request.getUri)
