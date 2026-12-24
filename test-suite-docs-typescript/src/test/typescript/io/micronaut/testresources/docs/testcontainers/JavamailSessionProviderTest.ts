import { Property } from "java:io.micronaut.context.annotation";
import { MicronautTest } from "java:io.micronaut.test.extensions.junit5.annotation";
import { Inject } from "java:jakarta.inject";
import { Assertions, Test } from "java:org.junit.jupiter.api";
import { JavamailSessionProvider } from "./JavamailSessionProvider";

@MicronautTest
@Property({ name: "smtp.host", value: "localhost" })
@Property({ name: "smtp.port", value: "2525" })
export class JavamailSessionProviderTest {

    @Inject
    private sessionProvider!: JavamailSessionProvider;

    @Test
    theSessionUsesTheContainerHostAndPort(): void {
        const session = this.sessionProvider.session();
        Assertions.assertEquals("localhost", session.getProperty("mail.smtp.host"));
        Assertions.assertEquals("2525", session.getProperty("mail.smtp.port"));
    }
}
