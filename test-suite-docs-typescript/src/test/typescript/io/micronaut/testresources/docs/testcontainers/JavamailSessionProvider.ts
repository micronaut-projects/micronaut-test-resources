// tag::imports[]
import { Value } from "java:io.micronaut.context.annotation";
import { SessionProvider } from "java:io.micronaut.email.javamail.sender";
import { Singleton } from "java:jakarta.inject";
import { Session } from "java:jakarta.mail";
import { Properties } from "java:java.util";
// end::imports[]

// tag::clazz[]
@Singleton
export class JavamailSessionProvider implements SessionProvider {

    @Value("${smtp.host}") // <1>
    private smtpHost!: string;

    @Value("${smtp.port}") // <2>
    private smtpPort!: string;

    session(): Session {
        const props = new Properties();
        props.put("mail.smtp.host", this.smtpHost);
        props.put("mail.smtp.port", this.smtpPort);
        return Session.getDefaultInstance(props);
    }
}
// end::clazz[]
