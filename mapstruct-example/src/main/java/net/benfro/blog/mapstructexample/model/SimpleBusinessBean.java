package net.benfro.blog.mapstructexample.model;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SimpleBusinessBean {
    private Long id;
    private String name;
    private Instant createdAt;

}
