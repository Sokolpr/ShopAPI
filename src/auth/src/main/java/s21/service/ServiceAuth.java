package s21.service;


import s21.domain.JwtProvider;
import s21.domain.PasswordProvider;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.grpc.server.service.GrpcService;
import s21.repository.JWTRepository;
import s21.repository.UserRepository;
import s21.repository.entity.TokenEntity;
import s21.repository.entity.UserEntity;
import s21.grpc.common.*;
import s21.grpc.common.AuthServiceGrpc;

import java.util.UUID;

@GrpcService
@AllArgsConstructor
@Slf4j
public class ServiceAuth extends AuthServiceGrpc.AuthServiceImplBase {

    private final JWTRepository jwtRepository;
    private final UserRepository userRepository;
    private final JwtProvider jwtProvider;
    private final PasswordProvider passwordProvider;

    @Override
    public void register(SignUpRequestGrpc request, StreamObserver<Message> responseObserver) {
        if (userRepository.existByLogin(request.getLogin())) {
            responseObserver.onError(
                    Status.ALREADY_EXISTS
                            .withDescription("Такой логин уже существует")
                            .asRuntimeException()
            );
            return;
        }
        userRepository.save(
                UserEntity.builder()
                        .login(request.getLogin())
                        .surname(request.getSurname())
                        .name(request.getName())
                        .phoneNumber(request.getPhoneNumber())
                        .email(request.getEmail())
                        .password(passwordProvider.hashPassword(request.getPassword()))
                        .build()
        );
        responseObserver.onNext(Message.newBuilder().build());
        responseObserver.onCompleted();
    }

    @Override
    public void auth(LoginRequestGrpc request, StreamObserver<JwtResponseGrpc> responseObserver) {
        try {
            var id = identification(request);
            var access = jwtProvider.generateAccessToken(id);
            var refresh = jwtProvider.generateRefreshToken(id);
            jwtRepository.save(new TokenEntity(id, refresh));
            responseObserver.onNext(
                    JwtResponseGrpc.newBuilder()
                            .setRefreshToken(refresh)
                            .setAccessToken(access)
                            .setType("Bearer")
                            .build()
            );
            responseObserver.onCompleted();

        } catch (RuntimeException e) {
            responseObserver.onError(
                    Status.UNAUTHENTICATED
                            .withDescription("Неверный логин или пароль")
                            .asRuntimeException()
            );
        }
    }

    @Override
    public void reset(ResetPasswordRequestGrpc request, StreamObserver<Message> responseObserver) {
        try {
            var message = resetPassword(request);
            responseObserver.onNext(
                    message
            );
            responseObserver.onCompleted();
        } catch (RuntimeException e) {
            responseObserver.onError(
                    Status.NOT_FOUND
                            .withDescription("Такого логина не существует")
                            .asRuntimeException()
            );
        }


    }

    @Override
    public void change(ChangePasswordRequestGrpc request, StreamObserver<Message> responseObserver) {
        try {
            changePassword(request);
            responseObserver.onNext(Message.newBuilder().build());
            responseObserver.onCompleted();
        } catch (RuntimeException e) {
            responseObserver.onError(
                    Status.UNAUTHENTICATED
                            .withDescription("Неверный логин или пароль")
                            .asRuntimeException()
            );
        }

    }

    @Override
    public void validateToken(AccessTokenGrpc request, StreamObserver<JwtAuthenticationGrpc> responseObserver) {
        try {
            var token = request.getAccessToken();
            log.info(token);
            jwtProvider.validateAccessToken(token);
            var id = jwtProvider.getSubject(token,"access");
            var user = userRepository.getById(id);
            log.info(token);
            if (user.isEmpty()) throw new RuntimeException("такого пользователя не существует");
            responseObserver.onNext(
                    JwtAuthenticationGrpc.newBuilder()
                            .setRoles(user.get().getRoles())
                            .setIsAuthenticated(true)
                            .setId(id.toString())
                            .build()
            );

            responseObserver.onCompleted();
        } catch (RuntimeException e) {
            responseObserver.onError(
                    Status.UNAUTHENTICATED
                            .withDescription(e.getMessage())
                            .asRuntimeException()
            );
        }

    }


    @Override
    public void updateRefreshToken(RefreshTokenGrpc request,
                                   StreamObserver<JwtResponseGrpc> responseObserver) {
        try {
            var ans = updateToken(request.getRefreshToken(), "refresh");
            responseObserver.onNext(ans);
            responseObserver.onCompleted();
        } catch (RuntimeException e) {
            responseObserver.onError(
                    Status.UNAUTHENTICATED
                            .withDescription(e.getMessage())
                            .asRuntimeException()
            );
        }
    }

    @Override
    public void updateAccessToken(RefreshTokenGrpc request,
                                  StreamObserver<JwtResponseGrpc> responseObserver) {
        try {
            var ans = updateToken(request.getRefreshToken(), "access");
            responseObserver.onNext(ans);
            responseObserver.onCompleted();
        } catch (RuntimeException e) {
            responseObserver.onError(
                    Status.UNAUTHENTICATED
                            .withDescription(e.getMessage())
                            .asRuntimeException()
            );
        }
    }


    private JwtResponseGrpc updateToken(String token, String type) {
        var refreshToken = token;
        jwtProvider.validateRefreshToken(refreshToken);
        var id = jwtProvider.getSubject(refreshToken,"refresh");
        String storeToken = jwtRepository.getTokenById(id);
        if (storeToken.equals(refreshToken)) {
            var accessToken = jwtProvider.generateAccessToken(id);
            if (type.equals("refresh")) {
                refreshToken = jwtProvider.generateRefreshToken(id);
            }
            return JwtResponseGrpc.newBuilder()
                    .setAccessToken(accessToken)
                    .setRefreshToken(refreshToken)
                    .setType("Bearer")
                    .build();

        }


        throw new RuntimeException("не валидный jwt");
    }

    ;


    private UUID identification(LoginRequestGrpc request) {
        var user = userRepository.findByLogin(request.getLogin());
        log.info(request.getPassword());

        if (user.isPresent()) {
            log.info(request.getPassword());

            if (passwordProvider.checkPassword(request.getPassword(), user.get().getPassword())) {
                log.info(request.getPassword());

                return user.get().getId();
            }
        }
        throw new RuntimeException();
    }

    private Message resetPassword(ResetPasswordRequestGrpc request) {
        var user = userRepository.findByLogin(request.getLogin());
        if (user.isPresent()) {
            var tempPassword = passwordProvider.generateNewPassword();


            userRepository.updatePassword(request.getLogin(), passwordProvider.hashPassword(tempPassword));

            return Message.newBuilder()
                    .setMessage("новый пароль: " + tempPassword + " \n отправлен на почту: " + user.get().getEmail())
                    .build()
                    ;
        }
        throw new RuntimeException();

    }

    private void changePassword(ChangePasswordRequestGrpc request) {
        var user = userRepository.findByLogin(request.getLogin());
        if (user.isPresent()) {
            log.info("изменение пароля: логин существует");
            if (passwordProvider.checkPassword(request.getOldPassword(), user.get().getPassword())) {
                log.info("изменение пароля: пароли совпадают");
                log.info(request.getNewPassword());
                userRepository.updatePassword(request.getLogin(),
                        passwordProvider.hashPassword(request.getNewPassword())
                );
                log.info("изменение пароля: пароль изменен");
                return;
            }
        }
        throw new RuntimeException();
    }
}
