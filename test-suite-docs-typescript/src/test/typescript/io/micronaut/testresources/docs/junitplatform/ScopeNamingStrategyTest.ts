// tag::imports[]
import { Property } from "java:io.micronaut.context.annotation";
import {
    MicronautTest, ScopeNamingStrategy, TestResourcesScope
} from "java:io.micronaut.test.extensions.junit5.annotation";
import { Assertions, Test } from "java:org.junit.jupiter.api";
// end::imports[]

// tag::clazz[]
@MicronautTest
@TestResourcesScope({ namingStrategy: ScopeNamingStrategy.TestClassName }) // <1>
export class ScopeNamingStrategyTest {

    @Property({ name: "micronaut.test.resources.scope" })
    private scope!: string;

    @Test
    something(): void {
        Assertions.assertEquals("io.micronaut.testresources.docs.junitplatform.ScopeNamingStrategyTest", this.scope); // <2>
    }
}
// end::clazz[]
