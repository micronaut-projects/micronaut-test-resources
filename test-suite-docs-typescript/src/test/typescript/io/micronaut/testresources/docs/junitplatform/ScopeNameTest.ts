// tag::imports[]
import { Property } from "java:io.micronaut.context.annotation";
import { MicronautTest, TestResourcesScope } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Assertions, Test } from "java:org.junit.jupiter.api";
// end::imports[]

// tag::clazz[]
@MicronautTest
@TestResourcesScope("my scope") // <1>
export class ScopeNameTest {

    @Property({ name: "micronaut.test.resources.scope" })
    private scope!: string;

    @Test
    something(): void {
        Assertions.assertEquals("my scope", this.scope); // <2>
    }
}
// end::clazz[]
