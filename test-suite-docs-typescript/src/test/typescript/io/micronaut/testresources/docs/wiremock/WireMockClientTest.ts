// tag::imports[]
import { WireMock } from "java:com.github.tomakehurst.wiremock.client";
import { Value } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { URI } from "java:java.net";
import { Test } from "java:org.junit.jupiter.api";
// end::imports[]
import { WireMockServer } from "java:com.github.tomakehurst.wiremock";
import { WireMockConfiguration } from "java:com.github.tomakehurst.wiremock.core";
import { Property } from "java:io.micronaut.context.annotation";
import { TaskExecutors } from "java:io.micronaut.scheduling";
import { ExecuteOn } from "java:io.micronaut.scheduling.annotation";
import { AfterEach, Assertions, BeforeEach } from "java:org.junit.jupiter.api";

@Property({ name: "wiremock.url", value: "http://localhost:8080" })
@ExecuteOn(TaskExecutors.BLOCKING)
// tag::clazz[]
@MicronautTest
export class WireMockClientTest {

    @Value("${wiremock.url}") // <1>
    private wireMockUrl!: string;

    // end::clazz[]
    private readonly server = new WireMockServer(WireMockConfiguration.wireMockConfig().dynamicPort());

    @BeforeEach
    startServer(): void {
        Assertions.assertEquals("http://localhost:8080", this.wireMockUrl);
        // a server of the test stands in for the container
        this.server.start();
        this.wireMockUrl = this.server.baseUrl();
    }

    @AfterEach
    stopServer(): void {
        this.server.stop();
    }

    // tag::clazz[]
    @Test
    theWireMockClientIsConfiguredWithTheContainerUrl(): void {
        const uri = URI.create(this.wireMockUrl);
        WireMock.configureFor(uri.getHost(), uri.getPort()); // <2>
        // end::clazz[]
        Assertions.assertTrue(this.server.getStubMappings().isEmpty());
        WireMock.stubFor(WireMock.get(WireMock.urlEqualTo("/hello")).willReturn(WireMock.ok("Hello")));
        Assertions.assertEquals(1, this.server.getStubMappings().size());
        // tag::clazz[]
    }
}
// end::clazz[]
