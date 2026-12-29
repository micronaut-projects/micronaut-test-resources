package io.micronaut.testresources.docsupport

import io.micronaut.testresources.client.TestResourcesClient

import java.util
import java.util.Optional
import scala.jdk.CollectionConverters.*
import scala.jdk.OptionConverters.*

/**
 * A fake test resources client resolving the properties used by the examples of the guide, so that the
 * documentation test suite does not need a running test resources service.
 */
class DocsTestResourcesClient extends TestResourcesClient:

  private val properties = Map("rabbitmq.uri" -> "amqp://localhost:5672")

  override def getResolvableProperties(
    propertyEntries: util.Map[String, util.Collection[String]],
    testResourcesConfig: util.Map[String, Object]
  ): util.List[String] = properties.keys.toList.asJava

  override def resolve(
    name: String,
    properties: util.Map[String, Object],
    testResourcesConfig: util.Map[String, Object]
  ): Optional[String] = this.properties.get(name).toJava

  override def getRequiredProperties(expression: String): util.List[String] = util.List.of()

  override def getRequiredPropertyEntries: util.List[String] = util.List.of()

  override def closeAll(): Boolean = true

  override def closeScope(id: String): Boolean = true
