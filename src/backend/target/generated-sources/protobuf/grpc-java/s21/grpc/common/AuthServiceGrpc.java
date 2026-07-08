package s21.grpc.common;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.68.0)",
    comments = "Source: config.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class AuthServiceGrpc {

  private AuthServiceGrpc() {}

  public static final java.lang.String SERVICE_NAME = "AuthService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<s21.grpc.common.SignUpRequestGrpc,
      s21.grpc.common.Message> getRegisterMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Register",
      requestType = s21.grpc.common.SignUpRequestGrpc.class,
      responseType = s21.grpc.common.Message.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<s21.grpc.common.SignUpRequestGrpc,
      s21.grpc.common.Message> getRegisterMethod() {
    io.grpc.MethodDescriptor<s21.grpc.common.SignUpRequestGrpc, s21.grpc.common.Message> getRegisterMethod;
    if ((getRegisterMethod = AuthServiceGrpc.getRegisterMethod) == null) {
      synchronized (AuthServiceGrpc.class) {
        if ((getRegisterMethod = AuthServiceGrpc.getRegisterMethod) == null) {
          AuthServiceGrpc.getRegisterMethod = getRegisterMethod =
              io.grpc.MethodDescriptor.<s21.grpc.common.SignUpRequestGrpc, s21.grpc.common.Message>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Register"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  s21.grpc.common.SignUpRequestGrpc.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  s21.grpc.common.Message.getDefaultInstance()))
              .setSchemaDescriptor(new AuthServiceMethodDescriptorSupplier("Register"))
              .build();
        }
      }
    }
    return getRegisterMethod;
  }

  private static volatile io.grpc.MethodDescriptor<s21.grpc.common.LoginRequestGrpc,
      s21.grpc.common.JwtResponseGrpc> getAuthMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Auth",
      requestType = s21.grpc.common.LoginRequestGrpc.class,
      responseType = s21.grpc.common.JwtResponseGrpc.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<s21.grpc.common.LoginRequestGrpc,
      s21.grpc.common.JwtResponseGrpc> getAuthMethod() {
    io.grpc.MethodDescriptor<s21.grpc.common.LoginRequestGrpc, s21.grpc.common.JwtResponseGrpc> getAuthMethod;
    if ((getAuthMethod = AuthServiceGrpc.getAuthMethod) == null) {
      synchronized (AuthServiceGrpc.class) {
        if ((getAuthMethod = AuthServiceGrpc.getAuthMethod) == null) {
          AuthServiceGrpc.getAuthMethod = getAuthMethod =
              io.grpc.MethodDescriptor.<s21.grpc.common.LoginRequestGrpc, s21.grpc.common.JwtResponseGrpc>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Auth"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  s21.grpc.common.LoginRequestGrpc.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  s21.grpc.common.JwtResponseGrpc.getDefaultInstance()))
              .setSchemaDescriptor(new AuthServiceMethodDescriptorSupplier("Auth"))
              .build();
        }
      }
    }
    return getAuthMethod;
  }

  private static volatile io.grpc.MethodDescriptor<s21.grpc.common.ResetPasswordRequestGrpc,
      s21.grpc.common.Message> getResetMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Reset",
      requestType = s21.grpc.common.ResetPasswordRequestGrpc.class,
      responseType = s21.grpc.common.Message.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<s21.grpc.common.ResetPasswordRequestGrpc,
      s21.grpc.common.Message> getResetMethod() {
    io.grpc.MethodDescriptor<s21.grpc.common.ResetPasswordRequestGrpc, s21.grpc.common.Message> getResetMethod;
    if ((getResetMethod = AuthServiceGrpc.getResetMethod) == null) {
      synchronized (AuthServiceGrpc.class) {
        if ((getResetMethod = AuthServiceGrpc.getResetMethod) == null) {
          AuthServiceGrpc.getResetMethod = getResetMethod =
              io.grpc.MethodDescriptor.<s21.grpc.common.ResetPasswordRequestGrpc, s21.grpc.common.Message>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Reset"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  s21.grpc.common.ResetPasswordRequestGrpc.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  s21.grpc.common.Message.getDefaultInstance()))
              .setSchemaDescriptor(new AuthServiceMethodDescriptorSupplier("Reset"))
              .build();
        }
      }
    }
    return getResetMethod;
  }

  private static volatile io.grpc.MethodDescriptor<s21.grpc.common.ChangePasswordRequestGrpc,
      s21.grpc.common.Message> getChangeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "Change",
      requestType = s21.grpc.common.ChangePasswordRequestGrpc.class,
      responseType = s21.grpc.common.Message.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<s21.grpc.common.ChangePasswordRequestGrpc,
      s21.grpc.common.Message> getChangeMethod() {
    io.grpc.MethodDescriptor<s21.grpc.common.ChangePasswordRequestGrpc, s21.grpc.common.Message> getChangeMethod;
    if ((getChangeMethod = AuthServiceGrpc.getChangeMethod) == null) {
      synchronized (AuthServiceGrpc.class) {
        if ((getChangeMethod = AuthServiceGrpc.getChangeMethod) == null) {
          AuthServiceGrpc.getChangeMethod = getChangeMethod =
              io.grpc.MethodDescriptor.<s21.grpc.common.ChangePasswordRequestGrpc, s21.grpc.common.Message>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "Change"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  s21.grpc.common.ChangePasswordRequestGrpc.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  s21.grpc.common.Message.getDefaultInstance()))
              .setSchemaDescriptor(new AuthServiceMethodDescriptorSupplier("Change"))
              .build();
        }
      }
    }
    return getChangeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<s21.grpc.common.AccessTokenGrpc,
      s21.grpc.common.JwtAuthenticationGrpc> getValidateTokenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ValidateToken",
      requestType = s21.grpc.common.AccessTokenGrpc.class,
      responseType = s21.grpc.common.JwtAuthenticationGrpc.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<s21.grpc.common.AccessTokenGrpc,
      s21.grpc.common.JwtAuthenticationGrpc> getValidateTokenMethod() {
    io.grpc.MethodDescriptor<s21.grpc.common.AccessTokenGrpc, s21.grpc.common.JwtAuthenticationGrpc> getValidateTokenMethod;
    if ((getValidateTokenMethod = AuthServiceGrpc.getValidateTokenMethod) == null) {
      synchronized (AuthServiceGrpc.class) {
        if ((getValidateTokenMethod = AuthServiceGrpc.getValidateTokenMethod) == null) {
          AuthServiceGrpc.getValidateTokenMethod = getValidateTokenMethod =
              io.grpc.MethodDescriptor.<s21.grpc.common.AccessTokenGrpc, s21.grpc.common.JwtAuthenticationGrpc>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ValidateToken"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  s21.grpc.common.AccessTokenGrpc.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  s21.grpc.common.JwtAuthenticationGrpc.getDefaultInstance()))
              .setSchemaDescriptor(new AuthServiceMethodDescriptorSupplier("ValidateToken"))
              .build();
        }
      }
    }
    return getValidateTokenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<s21.grpc.common.RefreshTokenGrpc,
      s21.grpc.common.JwtResponseGrpc> getUpdateAccessTokenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateAccessToken",
      requestType = s21.grpc.common.RefreshTokenGrpc.class,
      responseType = s21.grpc.common.JwtResponseGrpc.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<s21.grpc.common.RefreshTokenGrpc,
      s21.grpc.common.JwtResponseGrpc> getUpdateAccessTokenMethod() {
    io.grpc.MethodDescriptor<s21.grpc.common.RefreshTokenGrpc, s21.grpc.common.JwtResponseGrpc> getUpdateAccessTokenMethod;
    if ((getUpdateAccessTokenMethod = AuthServiceGrpc.getUpdateAccessTokenMethod) == null) {
      synchronized (AuthServiceGrpc.class) {
        if ((getUpdateAccessTokenMethod = AuthServiceGrpc.getUpdateAccessTokenMethod) == null) {
          AuthServiceGrpc.getUpdateAccessTokenMethod = getUpdateAccessTokenMethod =
              io.grpc.MethodDescriptor.<s21.grpc.common.RefreshTokenGrpc, s21.grpc.common.JwtResponseGrpc>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateAccessToken"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  s21.grpc.common.RefreshTokenGrpc.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  s21.grpc.common.JwtResponseGrpc.getDefaultInstance()))
              .setSchemaDescriptor(new AuthServiceMethodDescriptorSupplier("UpdateAccessToken"))
              .build();
        }
      }
    }
    return getUpdateAccessTokenMethod;
  }

  private static volatile io.grpc.MethodDescriptor<s21.grpc.common.RefreshTokenGrpc,
      s21.grpc.common.JwtResponseGrpc> getUpdateRefreshTokenMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "UpdateRefreshToken",
      requestType = s21.grpc.common.RefreshTokenGrpc.class,
      responseType = s21.grpc.common.JwtResponseGrpc.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<s21.grpc.common.RefreshTokenGrpc,
      s21.grpc.common.JwtResponseGrpc> getUpdateRefreshTokenMethod() {
    io.grpc.MethodDescriptor<s21.grpc.common.RefreshTokenGrpc, s21.grpc.common.JwtResponseGrpc> getUpdateRefreshTokenMethod;
    if ((getUpdateRefreshTokenMethod = AuthServiceGrpc.getUpdateRefreshTokenMethod) == null) {
      synchronized (AuthServiceGrpc.class) {
        if ((getUpdateRefreshTokenMethod = AuthServiceGrpc.getUpdateRefreshTokenMethod) == null) {
          AuthServiceGrpc.getUpdateRefreshTokenMethod = getUpdateRefreshTokenMethod =
              io.grpc.MethodDescriptor.<s21.grpc.common.RefreshTokenGrpc, s21.grpc.common.JwtResponseGrpc>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "UpdateRefreshToken"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  s21.grpc.common.RefreshTokenGrpc.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  s21.grpc.common.JwtResponseGrpc.getDefaultInstance()))
              .setSchemaDescriptor(new AuthServiceMethodDescriptorSupplier("UpdateRefreshToken"))
              .build();
        }
      }
    }
    return getUpdateRefreshTokenMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static AuthServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AuthServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AuthServiceStub>() {
        @java.lang.Override
        public AuthServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AuthServiceStub(channel, callOptions);
        }
      };
    return AuthServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static AuthServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AuthServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AuthServiceBlockingStub>() {
        @java.lang.Override
        public AuthServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AuthServiceBlockingStub(channel, callOptions);
        }
      };
    return AuthServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static AuthServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<AuthServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<AuthServiceFutureStub>() {
        @java.lang.Override
        public AuthServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new AuthServiceFutureStub(channel, callOptions);
        }
      };
    return AuthServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void register(s21.grpc.common.SignUpRequestGrpc request,
        io.grpc.stub.StreamObserver<s21.grpc.common.Message> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getRegisterMethod(), responseObserver);
    }

    /**
     */
    default void auth(s21.grpc.common.LoginRequestGrpc request,
        io.grpc.stub.StreamObserver<s21.grpc.common.JwtResponseGrpc> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getAuthMethod(), responseObserver);
    }

    /**
     */
    default void reset(s21.grpc.common.ResetPasswordRequestGrpc request,
        io.grpc.stub.StreamObserver<s21.grpc.common.Message> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getResetMethod(), responseObserver);
    }

    /**
     */
    default void change(s21.grpc.common.ChangePasswordRequestGrpc request,
        io.grpc.stub.StreamObserver<s21.grpc.common.Message> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getChangeMethod(), responseObserver);
    }

    /**
     */
    default void validateToken(s21.grpc.common.AccessTokenGrpc request,
        io.grpc.stub.StreamObserver<s21.grpc.common.JwtAuthenticationGrpc> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getValidateTokenMethod(), responseObserver);
    }

    /**
     */
    default void updateAccessToken(s21.grpc.common.RefreshTokenGrpc request,
        io.grpc.stub.StreamObserver<s21.grpc.common.JwtResponseGrpc> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateAccessTokenMethod(), responseObserver);
    }

    /**
     */
    default void updateRefreshToken(s21.grpc.common.RefreshTokenGrpc request,
        io.grpc.stub.StreamObserver<s21.grpc.common.JwtResponseGrpc> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getUpdateRefreshTokenMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service AuthService.
   */
  public static abstract class AuthServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return AuthServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service AuthService.
   */
  public static final class AuthServiceStub
      extends io.grpc.stub.AbstractAsyncStub<AuthServiceStub> {
    private AuthServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AuthServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AuthServiceStub(channel, callOptions);
    }

    /**
     */
    public void register(s21.grpc.common.SignUpRequestGrpc request,
        io.grpc.stub.StreamObserver<s21.grpc.common.Message> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getRegisterMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void auth(s21.grpc.common.LoginRequestGrpc request,
        io.grpc.stub.StreamObserver<s21.grpc.common.JwtResponseGrpc> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getAuthMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void reset(s21.grpc.common.ResetPasswordRequestGrpc request,
        io.grpc.stub.StreamObserver<s21.grpc.common.Message> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getResetMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void change(s21.grpc.common.ChangePasswordRequestGrpc request,
        io.grpc.stub.StreamObserver<s21.grpc.common.Message> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getChangeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void validateToken(s21.grpc.common.AccessTokenGrpc request,
        io.grpc.stub.StreamObserver<s21.grpc.common.JwtAuthenticationGrpc> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getValidateTokenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateAccessToken(s21.grpc.common.RefreshTokenGrpc request,
        io.grpc.stub.StreamObserver<s21.grpc.common.JwtResponseGrpc> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateAccessTokenMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void updateRefreshToken(s21.grpc.common.RefreshTokenGrpc request,
        io.grpc.stub.StreamObserver<s21.grpc.common.JwtResponseGrpc> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getUpdateRefreshTokenMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service AuthService.
   */
  public static final class AuthServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<AuthServiceBlockingStub> {
    private AuthServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AuthServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AuthServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public s21.grpc.common.Message register(s21.grpc.common.SignUpRequestGrpc request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getRegisterMethod(), getCallOptions(), request);
    }

    /**
     */
    public s21.grpc.common.JwtResponseGrpc auth(s21.grpc.common.LoginRequestGrpc request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getAuthMethod(), getCallOptions(), request);
    }

    /**
     */
    public s21.grpc.common.Message reset(s21.grpc.common.ResetPasswordRequestGrpc request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getResetMethod(), getCallOptions(), request);
    }

    /**
     */
    public s21.grpc.common.Message change(s21.grpc.common.ChangePasswordRequestGrpc request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getChangeMethod(), getCallOptions(), request);
    }

    /**
     */
    public s21.grpc.common.JwtAuthenticationGrpc validateToken(s21.grpc.common.AccessTokenGrpc request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getValidateTokenMethod(), getCallOptions(), request);
    }

    /**
     */
    public s21.grpc.common.JwtResponseGrpc updateAccessToken(s21.grpc.common.RefreshTokenGrpc request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateAccessTokenMethod(), getCallOptions(), request);
    }

    /**
     */
    public s21.grpc.common.JwtResponseGrpc updateRefreshToken(s21.grpc.common.RefreshTokenGrpc request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getUpdateRefreshTokenMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service AuthService.
   */
  public static final class AuthServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<AuthServiceFutureStub> {
    private AuthServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected AuthServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new AuthServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<s21.grpc.common.Message> register(
        s21.grpc.common.SignUpRequestGrpc request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getRegisterMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<s21.grpc.common.JwtResponseGrpc> auth(
        s21.grpc.common.LoginRequestGrpc request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getAuthMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<s21.grpc.common.Message> reset(
        s21.grpc.common.ResetPasswordRequestGrpc request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getResetMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<s21.grpc.common.Message> change(
        s21.grpc.common.ChangePasswordRequestGrpc request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getChangeMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<s21.grpc.common.JwtAuthenticationGrpc> validateToken(
        s21.grpc.common.AccessTokenGrpc request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getValidateTokenMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<s21.grpc.common.JwtResponseGrpc> updateAccessToken(
        s21.grpc.common.RefreshTokenGrpc request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateAccessTokenMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<s21.grpc.common.JwtResponseGrpc> updateRefreshToken(
        s21.grpc.common.RefreshTokenGrpc request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getUpdateRefreshTokenMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_REGISTER = 0;
  private static final int METHODID_AUTH = 1;
  private static final int METHODID_RESET = 2;
  private static final int METHODID_CHANGE = 3;
  private static final int METHODID_VALIDATE_TOKEN = 4;
  private static final int METHODID_UPDATE_ACCESS_TOKEN = 5;
  private static final int METHODID_UPDATE_REFRESH_TOKEN = 6;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_REGISTER:
          serviceImpl.register((s21.grpc.common.SignUpRequestGrpc) request,
              (io.grpc.stub.StreamObserver<s21.grpc.common.Message>) responseObserver);
          break;
        case METHODID_AUTH:
          serviceImpl.auth((s21.grpc.common.LoginRequestGrpc) request,
              (io.grpc.stub.StreamObserver<s21.grpc.common.JwtResponseGrpc>) responseObserver);
          break;
        case METHODID_RESET:
          serviceImpl.reset((s21.grpc.common.ResetPasswordRequestGrpc) request,
              (io.grpc.stub.StreamObserver<s21.grpc.common.Message>) responseObserver);
          break;
        case METHODID_CHANGE:
          serviceImpl.change((s21.grpc.common.ChangePasswordRequestGrpc) request,
              (io.grpc.stub.StreamObserver<s21.grpc.common.Message>) responseObserver);
          break;
        case METHODID_VALIDATE_TOKEN:
          serviceImpl.validateToken((s21.grpc.common.AccessTokenGrpc) request,
              (io.grpc.stub.StreamObserver<s21.grpc.common.JwtAuthenticationGrpc>) responseObserver);
          break;
        case METHODID_UPDATE_ACCESS_TOKEN:
          serviceImpl.updateAccessToken((s21.grpc.common.RefreshTokenGrpc) request,
              (io.grpc.stub.StreamObserver<s21.grpc.common.JwtResponseGrpc>) responseObserver);
          break;
        case METHODID_UPDATE_REFRESH_TOKEN:
          serviceImpl.updateRefreshToken((s21.grpc.common.RefreshTokenGrpc) request,
              (io.grpc.stub.StreamObserver<s21.grpc.common.JwtResponseGrpc>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getRegisterMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              s21.grpc.common.SignUpRequestGrpc,
              s21.grpc.common.Message>(
                service, METHODID_REGISTER)))
        .addMethod(
          getAuthMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              s21.grpc.common.LoginRequestGrpc,
              s21.grpc.common.JwtResponseGrpc>(
                service, METHODID_AUTH)))
        .addMethod(
          getResetMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              s21.grpc.common.ResetPasswordRequestGrpc,
              s21.grpc.common.Message>(
                service, METHODID_RESET)))
        .addMethod(
          getChangeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              s21.grpc.common.ChangePasswordRequestGrpc,
              s21.grpc.common.Message>(
                service, METHODID_CHANGE)))
        .addMethod(
          getValidateTokenMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              s21.grpc.common.AccessTokenGrpc,
              s21.grpc.common.JwtAuthenticationGrpc>(
                service, METHODID_VALIDATE_TOKEN)))
        .addMethod(
          getUpdateAccessTokenMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              s21.grpc.common.RefreshTokenGrpc,
              s21.grpc.common.JwtResponseGrpc>(
                service, METHODID_UPDATE_ACCESS_TOKEN)))
        .addMethod(
          getUpdateRefreshTokenMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              s21.grpc.common.RefreshTokenGrpc,
              s21.grpc.common.JwtResponseGrpc>(
                service, METHODID_UPDATE_REFRESH_TOKEN)))
        .build();
  }

  private static abstract class AuthServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    AuthServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return s21.grpc.common.AuthProtoService.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("AuthService");
    }
  }

  private static final class AuthServiceFileDescriptorSupplier
      extends AuthServiceBaseDescriptorSupplier {
    AuthServiceFileDescriptorSupplier() {}
  }

  private static final class AuthServiceMethodDescriptorSupplier
      extends AuthServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final java.lang.String methodName;

    AuthServiceMethodDescriptorSupplier(java.lang.String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (AuthServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new AuthServiceFileDescriptorSupplier())
              .addMethod(getRegisterMethod())
              .addMethod(getAuthMethod())
              .addMethod(getResetMethod())
              .addMethod(getChangeMethod())
              .addMethod(getValidateTokenMethod())
              .addMethod(getUpdateAccessTokenMethod())
              .addMethod(getUpdateRefreshTokenMethod())
              .build();
        }
      }
    }
    return result;
  }
}
