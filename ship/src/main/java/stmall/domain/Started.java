package stmall.domain;

import java.time.LocalDate;
import java.util.*;
import lombok.*;
import stmall.domain.*;
import stmall.infra.AbstractEvent;

//<<< DDD / Domain Event
@Data
@ToString
public class Started extends AbstractEvent {

    private Long id;
    private String orderId;
    private String userId;
    private Long productId;
    private Integer qty;
    private String status;

    public Started(Delivery aggregate) {
        super(aggregate);
    }

    public Started() {
        super();
    }
}
//>>> DDD / Domain Event
