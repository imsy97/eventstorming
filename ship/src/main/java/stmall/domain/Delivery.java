package stmall.domain;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.persistence.*;
import lombok.Data;
import stmall.ShipApplication;
import stmall.domain.Cancelled;
import stmall.domain.Delayed;
import stmall.domain.Shippingcompleted;
import stmall.domain.Started;

@Entity
@Table(name = "Delivery_table")
@Data
//<<< DDD / Aggregate Root
public class Delivery {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Long orderId;

    private String userId;

    private Long productId;

    private Integer qty;

    private String status;

    @PostUpdate
    public void onPostUpdate() {
        Shippingcompleted shippingcompleted = new Shippingcompleted(this);
        shippingcompleted.publishAfterCommit();
    }

    public static DeliveryRepository repository() {
        DeliveryRepository deliveryRepository = ShipApplication.applicationContext.getBean(
            DeliveryRepository.class
        );
        return deliveryRepository;
    }

    //<<< Clean Arch / Port Method
    public static void startShipping(Ordered ordered) {
        //implement business logic here:

        /** Example 1:  new item 
        Delivery delivery = new Delivery();
        repository().save(delivery);

        Started started = new Started(delivery);
        started.publishAfterCommit();
        */

        /** Example 2:  finding and process
        
        // if ordered.pgId exists, use it
        
        // ObjectMapper mapper = new ObjectMapper();
        // Map<, Object> orderMap = mapper.convertValue(ordered.getPgId(), Map.class);

        repository().findById(ordered.get???()).ifPresent(delivery->{
            
            delivery // do something
            repository().save(delivery);

            Started started = new Started(delivery);
            started.publishAfterCommit();

         });
        */

    }

    //>>> Clean Arch / Port Method
    //<<< Clean Arch / Port Method
    public static void cancelShipping(Cancelled cancelled) {
        //implement business logic here:

        /** Example 1:  new item 
        Delivery delivery = new Delivery();
        repository().save(delivery);

        Cancelled cancelled = new Cancelled(delivery);
        cancelled.publishAfterCommit();
        */

        /** Example 2:  finding and process
        
        // if cancelled.pgId exists, use it
        
        // ObjectMapper mapper = new ObjectMapper();
        // Map<, Object> orderMap = mapper.convertValue(cancelled.getPgId(), Map.class);

        repository().findById(cancelled.get???()).ifPresent(delivery->{
            
            delivery // do something
            repository().save(delivery);

            Cancelled cancelled = new Cancelled(delivery);
            cancelled.publishAfterCommit();

         });
        */

    }
    //>>> Clean Arch / Port Method

}
//>>> DDD / Aggregate Root
