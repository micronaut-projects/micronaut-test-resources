// tag::imports[]
import { Requires, Value } from "java:io.micronaut.context.annotation";
import { Singleton } from "java:jakarta.inject";
// end::imports[]

// tag::clazz[]
@Singleton
@Requires({ property: "kafka.schema.registry.url" }) // <1>
export class SchemaRegistryClientConfiguration {

    constructor(@Value("${kafka.schema.registry.url}") readonly schemaRegistryUrl: string) { // <2>
        // Configure a Schema Registry client for tests.
    }
}
// end::clazz[]
