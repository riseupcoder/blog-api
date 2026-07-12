package com.riseupcoder.blog.user.mapper;

import com.riseupcoder.blog.user.User;
import com.riseupcoder.blog.user.dto.UserSummaryResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserSummaryResponse toSummary(User user);

}