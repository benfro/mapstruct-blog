package net.benfro.blog.mapstructexample.model.mappers;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.checkerframework.checker.nullness.qual.Nullable;
import org.junit.jupiter.api.Test;

import com.google.common.collect.Maps;
import com.google.common.collect.Range;
import net.benfro.blog.mapstructexample.model.WebBusinessBean;

class WebBeanMapperTest {

    @Test
    void toSimpleWebBean() {
        var date = LocalDate.of(2023, 4, 20);
        Range<LocalDate> range = Range.closedOpen(date, date.plusDays(3));

        Map<Range<LocalDate>, Long> map = Maps.newHashMap();
        map.put(range, 1L);
        var result = WebBusinessBean.builder().revenuePerPeriod(map).build();
        var o = WebBeanMapper.INSTANCE.toSimpleWebBean(result);
        assertAll(
            () -> assertEquals(o.getRevenuePerPeriod().get("[2023-04-20..2023-04-23)"), result.getRevenuePerPeriod().get(range))
        );

    }

    @Test
    void toSimpleBusinessBean() {
    }
}
