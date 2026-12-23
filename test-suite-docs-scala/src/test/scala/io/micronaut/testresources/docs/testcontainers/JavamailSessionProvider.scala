package io.micronaut.testresources.docs.testcontainers

// tag::imports[]
import io.micronaut.context.annotation.Value
import io.micronaut.email.javamail.sender.SessionProvider
import jakarta.inject.Singleton
import jakarta.mail.Session

import java.util.Properties
// end::imports[]

// tag::clazz[]
@Singleton
class JavamailSessionProvider(
  @Value("${smtp.host}") smtpHost: String, // <1>
  @Value("${smtp.port}") smtpPort: String  // <2>
) extends SessionProvider:

  override def session(): Session =
    val props = Properties()
    props.put("mail.smtp.host", smtpHost)
    props.put("mail.smtp.port", smtpPort)
    Session.getDefaultInstance(props)
// end::clazz[]
