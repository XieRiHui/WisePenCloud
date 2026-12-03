package com.oriole.wisepen.user.api.domain.dto.res;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserInfosFieldWithSpecificValueResponse {

    private List<Long> succeededUserIds;
    private List<FailedUser> failedUsers;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class FailedUser {
        private Long userId;
        private Integer errorCode;
        private String errorMessage;
    }
}
