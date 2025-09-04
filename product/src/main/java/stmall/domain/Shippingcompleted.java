package stmall.domain;

import java.util.*;
import lombok.*;
import stmall.domain.*;
import stmall.infra.AbstractEvent;

@Data
@ToString
public class Shippingcompleted extends AbstractEvent {

    private Long id;
    private Long orderId;
    private String userId;
    private Long productId;
    private Integer qty;
    private String status;
}
