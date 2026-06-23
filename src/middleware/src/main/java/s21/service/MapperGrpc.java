package s21.service;

import s21.controller.dto.ChangePasswordRequest;
import s21.controller.dto.LoginRequest;
import s21.controller.dto.ResetPasswordRequest;
import s21.controller.dto.SignupRequest;
import org.mapstruct.Mapper;
import s21.grpc.common.*;

@Mapper(componentModel = "spring")
public interface MapperGrpc {
    SignUpRequestGrpc mapSignupRequest(SignupRequest request);
    LoginRequestGrpc mapLoginRequest(LoginRequest request);
    ChangePasswordRequestGrpc mapChangeRequest(ChangePasswordRequest request);
    ResetPasswordRequestGrpc mapResetRequest(ResetPasswordRequest request);
    AccessTokenGrpc mapToken(String token);
    RefreshTokenGrpc mapRefreshToken(String token);


}
