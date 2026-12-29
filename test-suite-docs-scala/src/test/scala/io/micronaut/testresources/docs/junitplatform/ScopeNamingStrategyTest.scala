package io.micronaut.testresources.docs.junitplatform

// tag::imports[]
import io.micronaut.test.extensions.junit5.ScopeHolder
import io.micronaut.test.extensions.junit5.annotation.{MicronautTest, ScopeNamingStrategy, TestResourcesScope}
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

import scala.jdk.OptionConverters.*
// end::imports[]

// tag::clazz[]
@MicronautTest
@TestResourcesScope(namingStrategy = classOf[ScopeNamingStrategy.TestClassName]) // <1>
class ScopeNamingStrategyTest:

  @Test
  def testSomething(): Unit =
    assertEquals(Some(classOf[ScopeNamingStrategyTest].getName), ScopeHolder.get.toScala) // <2>
// end::clazz[]
