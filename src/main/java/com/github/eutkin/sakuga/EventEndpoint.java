package com.github.eutkin.sakuga;

import com.github.eutkin.sakuga.out.EventSender;
import com.github.eutkin.sakuga.out.Sender;
import com.github.eutkin.sakuga.transform.DefaultTransformer;
import com.github.eutkin.sakuga.transform.Transformer;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Post;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.apache.logging.log4j.message.ObjectMessage;

@Controller("/v1")
@Log4j2

public class EventEndpoint {

    private final Transformer transformer;
    private final Sender eventSender;

    public EventEndpoint(Transformer transformer, Sender eventSender) {
        this.transformer = transformer;
        this.eventSender = eventSender;
    }


    @Post("/event")
    public void consume(@Body Request request) {
        log.trace(new ObjectMessage(request));
        final var out = this.transformer.transform(request);
        this.eventSender.send(out);
    }


}
