package io.micronaut.testresources.docs.junitplatform

// tag::imports[]
import io.micronaut.test.extensions.junit5.ScopeHolder
import io.micronaut.test.extensions.junit5.annotation.{MicronautTest, TestResourcesScope}
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

import scala.jdk.OptionConverters.*
// end::imports[]

// tag::clazz[]
@MicronautTest
@TestResourcesScope("my scope") // <1>
class ScopeNameTest:

  @Test
  def testSomething(): Unit =
    assertEquals(Some("my scope"), ScopeHolder.get.toScala) // <2>
// end::clazz[]
