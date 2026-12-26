package org.example.pb.services.Utils;

import org.example.pb.exceptions.ForbiddenException;
import org.springframework.stereotype.Service;

import java.util.Objects;

@Service
public class UtilsServiceImpl implements UtilsService{

    @Override
    public Long getUserId(String role, Long parseUserId, Long userId) {
        if ("ROLE_ADMIN".equals(role)) {
            return parseUserId;
        }
        if (Objects.equals(parseUserId, userId)) {
            return userId;
        }
        throw new ForbiddenException("ACCESS_DENIED");
    }
}
