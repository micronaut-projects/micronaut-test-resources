package io.micronaut.testresources.docsupport

import io.micronaut.test.extensions.testresources.TestResourcesClientHolder
import org.junit.platform.launcher.{TestExecutionListener, TestPlan}

/**
 * Installs the [[DocsTestResourcesClient]] for the duration of the test plan.
 */
class DocsTestResourcesClientInjector extends TestExecutionListener:

  override def testPlanExecutionStarted(testPlan: TestPlan): Unit =
    TestResourcesClientHolder.set(DocsTestResourcesClient())

  override def testPlanExecutionFinished(testPlan: TestPlan): Unit =
    TestResourcesClientHolder.set(null)
