package org.NextEd;

import org.springframework.boot.actuate.autoconfigure.tracing.ConditionalOnEnabledTracing;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@ConditionalOnEnabledTracing
public class NextEdApiGatewayService {
    public static void main(String[] args) {

    }
}