package com.oriole.wisepen.user.api.domain.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.oriole.wisepen.user.api.domain.base.UserInfoBase;
import com.oriole.wisepen.user.api.domain.base.UserProfileBase;
import com.oriole.wisepen.user.api.enums.UserVerificationMode;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class UserInfoAdminUpdateRequest extends UserInfoBase {
    private Long userId;

    @JsonIgnore
    private boolean verificationModeSpecified;

    @Override
    public void setVerificationMode(UserVerificationMode verificationMode) {
        super.setVerificationMode(verificationMode);
        verificationModeSpecified = true;
    }

    @JsonIgnore
    public boolean isVerificationModeSpecified() {
        return verificationModeSpecified;
    }
}
