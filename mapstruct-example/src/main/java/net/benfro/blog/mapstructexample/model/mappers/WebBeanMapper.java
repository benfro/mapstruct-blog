package net.benfro.blog.mapstructexample.model.mappers;

import static com.google.common.collect.Maps.asMap;

import java.time.LocalDate;
import java.util.Map;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import com.google.common.collect.BoundType;
import com.google.common.collect.Range;
import net.benfro.blog.mapstructexample.model.SimpleBusinessBean;
import net.benfro.blog.mapstructexample.model.SimpleWebBean;
import net.benfro.blog.mapstructexample.model.WebBean;
import net.benfro.blog.mapstructexample.model.WebBusinessBean;

@Mapper
public interface WebBeanMapper {
    WebBeanMapper INSTANCE = Mappers.getMapper(WebBeanMapper.class);


    @Mapping(source = "revenuePerPeriod", target = "revenuePerPeriod", qualifiedByName = "stringFromRange")
    WebBean toSimpleWebBean(WebBusinessBean businessBean);

    @Mapping(source = "revenuePerPeriod", target = "revenuePerPeriod", qualifiedByName = "rangeFromString")
    WebBusinessBean toSimpleBusinessBean(WebBean businessBean);

    @Named("rangeFromString")
    static Map<Range<LocalDate>, Long> rangeFromString(Map<String, Long> range) {
        return range.entrySet().stream().collect(Collectors.toMap(e -> rangeInternal(e.getKey()), Map.Entry::getValue));
    }

    static Range<LocalDate> rangeInternal(String rangeString) {

        BoundType upper = rangeString.startsWith("[") ?  BoundType.CLOSED : BoundType.OPEN;
        BoundType lower = rangeString.endsWith("]") ?  BoundType.CLOSED : BoundType.OPEN;
        var temp = rangeString.replace("[", "").replace("]", "")
            .replace("(", "").replace(")", "");

        var split = temp.trim().split("..");
        return Range.range(LocalDate.parse(split[0]), upper, LocalDate.parse(split[1]), lower);
    }

    @Named("stringFromRange")
    static Map<String, Long> stringFromRange(Map<Range<LocalDate>, Long> range) {
        return range.entrySet().stream().collect(Collectors.toMap(e -> e.getKey().toString(), Map.Entry::getValue));
    }
}
