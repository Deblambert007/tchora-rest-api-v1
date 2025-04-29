package me.deblambert.tchorarestapiv1.features.auth.dto.mapper;

import me.deblambert.tchorarestapiv1.features.auth.dto.responses.RegisterResponse;
import me.deblambert.tchorarestapiv1.features.user.entities.UserEntity;

public interface RegisterMapper {
    public RegisterResponse toDto(UserEntity userEntity);
}
