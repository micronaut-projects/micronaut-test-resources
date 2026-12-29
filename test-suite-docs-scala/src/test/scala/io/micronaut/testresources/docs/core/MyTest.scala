package io.micronaut.testresources.docs.core

// tag::imports[]
import io.micronaut.context.annotation.Value
import io.micronaut.test.extensions.junit5.annotation.MicronautTest
import io.micronaut.test.support.TestPropertyProvider
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.{Test, TestInstance}

import scala.compiletime.uninitialized
import scala.jdk.CollectionConverters.*
// end::imports[]

// tag::clazz[]
@MicronautTest
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class MyTest extends TestPropertyProvider:

  @Value("${myapp.someProperty}")
  private var someProperty: String = uninitialized

  override def getProperties: java.util.Map[String, String] = // <1>
    Map("myapp.someProperty" -> "value").asJava

  @Test
  def thePropertyIsAvailableToTheTest(): Unit =
    assertEquals("value", someProperty)
// end::clazz[]
