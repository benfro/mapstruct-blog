package net.benfro.blog.mapstructexample.model;

import java.time.Instant;
import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WebBean {
//    private Long id;
//    private String name;
//    private Instant createdAt;
    private Map<String, Long> revenuePerPeriod;

}
