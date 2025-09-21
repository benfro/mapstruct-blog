package net.benfro.blog.mapstructexample.model.mappers;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Instant;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import net.benfro.blog.mapstructexample.model.SimpleBusinessBean;
import net.benfro.blog.mapstructexample.model.SimpleWebBean;

class SimpleBeanMapperTest {

    @Test
    void toWebBean() {
        SimpleBusinessBean simpleBusinessBean = SimpleBusinessBean.builder()
            .id(1L)
            .name("Example Name")
            .createdAt(Instant.now())
            .build();
        var simpleWebBean = SimpleBeanMapper.INSTANCE.toSimpleWebBean(simpleBusinessBean);
        assertAll(
            () -> assertEquals(simpleWebBean.getId(), simpleBusinessBean.getId()),
            () -> assertEquals(simpleWebBean.getName(), simpleBusinessBean.getName()),
            () -> assertEquals(simpleWebBean.getCreatedAt(), simpleBusinessBean.getCreatedAt())
        );
    }

    @Test
    void toBusinessBean() {
        SimpleWebBean simpleWebBean = SimpleWebBean.builder()
            .id(1L)
            .name("Example Name")
            .createdAt(Instant.now())
            .build();
        var simpleBusinessBean = SimpleBeanMapper.INSTANCE.toSimpleBusinessBean(simpleWebBean);
        assertAll(
            () -> assertEquals(simpleBusinessBean.getId(), simpleWebBean.getId()),
            () -> assertEquals(simpleBusinessBean.getName(), simpleWebBean.getName()),
            () -> assertEquals(simpleBusinessBean.getCreatedAt(), simpleWebBean.getCreatedAt())
        );
    }
}
