// tag::imports[]
import { WireMock } from "java:com.github.tomakehurst.wiremock.client";
import { Value } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { URI } from "java:java.net";
import { Test } from "java:org.junit.jupiter.api";
// end::imports[]
import { Property } from "java:io.micronaut.context.annotation";
import { Assertions } from "java:org.junit.jupiter.api";

@Property({ name: "wiremock.url", value: "http://localhost:8080" })
// tag::clazz[]
@MicronautTest
export class WireMockClientTest {

    @Value("${wiremock.url}") // <1>
    private wireMockUrl!: string;

    @Test
    theWireMockClientIsConfiguredWithTheContainerUrl(): void {
        const uri = URI.create(this.wireMockUrl);
        WireMock.configureFor(uri.getHost(), uri.getPort()); // <2>
        // end::clazz[]
        Assertions.assertEquals("localhost", uri.getHost());
        Assertions.assertEquals(8080, uri.getPort());
        // tag::clazz[]
    }
}
// end::clazz[]
