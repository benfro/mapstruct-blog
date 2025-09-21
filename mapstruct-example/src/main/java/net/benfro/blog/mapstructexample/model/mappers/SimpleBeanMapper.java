package net.benfro.blog.mapstructexample.model.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import net.benfro.blog.mapstructexample.model.SimpleBusinessBean;
import net.benfro.blog.mapstructexample.model.SimpleWebBean;

@Mapper
public interface SimpleBeanMapper {
    SimpleBeanMapper INSTANCE = Mappers.getMapper(SimpleBeanMapper.class);

    SimpleWebBean toSimpleWebBean(SimpleBusinessBean businessBean);
    SimpleBusinessBean toSimpleBusinessBean(SimpleWebBean businessBean);
}
