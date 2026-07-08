package s21.service.auth;

import s21.dto.auth.*;
import s21.grpc.common.JwtAuthenticationGrpc;
import s21.grpc.common.JwtResponseGrpc;


public interface AuthGrpcClient {
    void signup(SignupRequest request);
    JwtResponse auth(LoginRequest request);

    String resetPassword(ResetPasswordRequest request);
    void changePassword(ChangePasswordRequest request);

    JwtAuthenticationGrpc validateAccessToken(String token);

    JwtResponseGrpc updateAccessToken(String refreshToken);
    JwtResponseGrpc updateRefreshToken(String refreshToken);


}
