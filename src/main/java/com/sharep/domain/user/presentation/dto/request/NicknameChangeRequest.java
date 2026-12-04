package com.sharep.domain.user.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class NicknameChangeRequest {
    @NotBlank(message = "닉네임은 필수입니다.")
    @Size(max = 9, message = "닉네임은 9자 이하로 입력해주세요.")
    private String nickname;
}
