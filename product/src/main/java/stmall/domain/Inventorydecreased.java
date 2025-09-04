package stmall.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.*;
import stmall.domain.*;
import stmall.infra.AbstractEvent;

//<<< DDD / Domain Event
@Data
@ToString
public class Inventorydecreased extends AbstractEvent {

    private Long id;
    private String productId;
    private Integer stock;

    public Inventorydecreased(Product aggregate) {
        super(aggregate);
    }

    public Inventorydecreased() {
        super();
    }
}
//>>> DDD / Domain Event
