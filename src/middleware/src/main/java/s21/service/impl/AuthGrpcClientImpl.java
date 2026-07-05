package s21.service.impl;


import lombok.extern.slf4j.Slf4j;
import s21.controller.dto.*;
import s21.dto.*;
import s21.exception.error.ResourceAlreadyExistException;
import s21.exception.error.ResourceNotFoundException;
import s21.exception.error.UnauthorizedException;
import io.grpc.StatusRuntimeException;
import lombok.RequiredArgsConstructor;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;
import s21.grpc.common.AccessTokenGrpc;
import s21.grpc.common.AuthServiceGrpc;
import s21.grpc.common.JwtAuthenticationGrpc;
import s21.grpc.common.JwtResponseGrpc;
import s21.service.AuthGrpcClient;
import s21.service.MapperGrpc;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthGrpcClientImpl implements AuthGrpcClient {

    @GrpcClient("auth-service")
    private AuthServiceGrpc.AuthServiceBlockingStub authStub;
    private final MapperGrpc mapperGrpc;


    @Override
    public void signup(SignupRequest request) {
        try {
            authStub.register(mapperGrpc.mapSignupRequest(request));
        } catch (StatusRuntimeException e) {
            throw new ResourceAlreadyExistException(e.getMessage());
        }
    }

    @Override
    public JwtResponse auth(LoginRequest request) {
        try {

            var res = authStub.auth(mapperGrpc.mapLoginRequest(request));
            return new JwtResponse(res.getAccessToken(), res.getRefreshToken(), res.getType());
        } catch (StatusRuntimeException e) {
            throw new UnauthorizedException(e.getMessage());
        }
    }

    @Override
    public String resetPassword(ResetPasswordRequest request) {
        try {
            var message = authStub.reset(mapperGrpc.mapResetRequest(request));
            return message.getMessage();
        } catch (StatusRuntimeException e) {
            throw new ResourceNotFoundException(e.getMessage());
        }
    }

    @Override
    public void changePassword(ChangePasswordRequest request) {
        try {
            authStub.change(mapperGrpc.mapChangeRequest(request));

        } catch (StatusRuntimeException e) {
            throw new UnauthorizedException(e.getMessage());

        }
    }

    @Override
    public JwtAuthenticationGrpc validateAccessToken(String token) {

        try {
            return authStub.validateToken(
                    AccessTokenGrpc.newBuilder().setAccessToken(token).build());
        } catch (StatusRuntimeException e) {
            throw new UnauthorizedException(e.getMessage());

        }
    }

    @Override
    public JwtResponseGrpc updateAccessToken(String refreshToken) {
        try {
            return authStub.updateAccessToken(mapperGrpc.mapRefreshToken(refreshToken));

        } catch (StatusRuntimeException e) {
            throw new UnauthorizedException(e.getMessage());

        }
    }

    @Override
    public JwtResponseGrpc updateRefreshToken(String refreshToken) {
        try {
            return authStub.updateAccessToken(mapperGrpc.mapRefreshToken(refreshToken));
        } catch (StatusRuntimeException e) {
            throw new UnauthorizedException(e.getMessage());
        }
    }
}
