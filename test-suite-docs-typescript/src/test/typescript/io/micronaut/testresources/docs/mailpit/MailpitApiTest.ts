// tag::imports[]
import { Value } from "java:io.micronaut.context.annotation";
import { HttpRequest } from "java:io.micronaut.http";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { URI } from "java:java.net";
import { Test } from "java:org.junit.jupiter.api";
// end::imports[]
import { Property } from "java:io.micronaut.context.annotation";
import { Assertions } from "java:org.junit.jupiter.api";

@Property({ name: "mailpit.api.url", value: "http://localhost:8025" })
// tag::clazz[]
@MicronautTest
export class MailpitApiTest {

    @Value("${mailpit.api.url}") // <1>
    private mailpitApiUrl!: URI;

    @Test
    theMessagesAreListedThroughTheMailpitApi(): void {
        const request = HttpRequest.GET(this.mailpitApiUrl.resolve("/api/v1/messages")); // <2>
        // end::clazz[]
        Assertions.assertEquals("http://localhost:8025/api/v1/messages", request.getUri().toString());
        // tag::clazz[]
    }
}
// end::clazz[]
