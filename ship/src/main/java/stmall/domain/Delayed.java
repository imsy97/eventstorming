package stmall.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.*;
import stmall.domain.*;
import stmall.infra.AbstractEvent;

//<<< DDD / Domain Event
@Data
@ToString
public class Delayed extends AbstractEvent {

    private Long id;

    public Delayed(Delivery aggregate) {
        super(aggregate);
    }

    public Delayed() {
        super();
    }
}
//>>> DDD / Domain Event
