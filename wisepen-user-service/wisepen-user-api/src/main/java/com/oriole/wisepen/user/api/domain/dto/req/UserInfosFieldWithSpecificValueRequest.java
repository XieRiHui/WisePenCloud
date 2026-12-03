package com.oriole.wisepen.user.api.domain.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.oriole.wisepen.common.core.domain.enums.IdentityType;
import com.oriole.wisepen.common.core.domain.enums.UserStatus;
import com.oriole.wisepen.user.api.enums.DegreeLevel;
import com.oriole.wisepen.user.api.enums.GenderType;
import com.oriole.wisepen.user.api.enums.UserVerificationMode;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

/**
 * 管理员批量更新用户字段。
 *
 * 未传字段保持原值；账号字段更新账号表，资料字段更新用户资料表。
 * verificationMode 显式传 null 表示清除认证方式和不适用的 Provider 编码。
 */
@Data
public class UserInfosFieldWithSpecificValueRequest {

    @NotEmpty
    @Size(max = 200)
    private List<Long> userIds;

    private String nickname;
    private String verificationProviderCode;
    private IdentityType identityType;
    private UserStatus userStatus;
    private UserVerificationMode verificationMode;

    /** 请求中显式传入 verificationMode（含 null）时为 true，用于区分“未传保持原值”与“显式传 null 清除认证方式” */
    @JsonIgnore
    private boolean verificationModeSpecified;

    public void setVerificationMode(UserVerificationMode verificationMode) {
        this.verificationMode = verificationMode;
        this.verificationModeSpecified = true;
    }

    @JsonIgnore
    public boolean isVerificationModeSpecified() {
        return verificationModeSpecified;
    }

    private GenderType sex;
    private String university;
    private String college;
    private String major;
    private String className;
    private Integer enrollmentYear;
    private String academicTitle;
    private DegreeLevel degreeLevel;
}
