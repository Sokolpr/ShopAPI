package s21.service.auth;

import org.mapstruct.Mapper;
import s21.dto.auth.ChangePasswordRequest;
import s21.dto.auth.LoginRequest;
import s21.dto.auth.ResetPasswordRequest;
import s21.dto.auth.SignupRequest;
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
