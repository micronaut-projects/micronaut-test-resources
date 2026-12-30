import { Property } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { SchemaRegistryClientConfiguration } from "./SchemaRegistryClientConfiguration";

@MicronautTest
@Property({ name: "kafka.schema.registry.url", value: "http://localhost:8081" })
export class SchemaRegistryClientConfigurationTest {

    @Inject
    private configuration!: SchemaRegistryClientConfiguration;

    @Test
    theSchemaRegistryUrlIsInjected(): void {
        Assertions.assertEquals("http://localhost:8081", this.configuration.schemaRegistryUrl);
    }
}
