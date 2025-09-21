package net.benfro.blog.mapstructexample.model;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Map;

import com.google.common.collect.Range;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WebBusinessBean {
//    private Long id;
//    private String name;
//    private Instant createdAt;
    private Map<Range<LocalDate>, Long> revenuePerPeriod;

}
