package com.example.finaltest.presentation.auth;

import com.example.finaltest.core.error.ErrorHandler;
import com.example.finaltest.data.service.AppStartupSeeder;
import com.example.finaltest.data.service.DemoSeeder;
import com.example.finaltest.domain.usecase.auth.ForgotPasswordUseCase;
import com.example.finaltest.domain.usecase.auth.GetCurrentUserUseCase;
import com.example.finaltest.domain.usecase.auth.LoginUseCase;
import com.example.finaltest.domain.usecase.auth.LogoutUseCase;
import com.example.finaltest.domain.usecase.auth.RegisterUseCase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class AuthViewModel_Factory implements Factory<AuthViewModel> {
  private final Provider<ErrorHandler> errorHandlerProvider;

  private final Provider<LoginUseCase> loginUseCaseProvider;

  private final Provider<RegisterUseCase> registerUseCaseProvider;

  private final Provider<ForgotPasswordUseCase> forgotPasswordUseCaseProvider;

  private final Provider<LogoutUseCase> logoutUseCaseProvider;

  private final Provider<GetCurrentUserUseCase> getCurrentUserUseCaseProvider;

  private final Provider<AppStartupSeeder> appStartupSeederProvider;

  private final Provider<DemoSeeder> demoSeederProvider;

  public AuthViewModel_Factory(Provider<ErrorHandler> errorHandlerProvider,
      Provider<LoginUseCase> loginUseCaseProvider,
      Provider<RegisterUseCase> registerUseCaseProvider,
      Provider<ForgotPasswordUseCase> forgotPasswordUseCaseProvider,
      Provider<LogoutUseCase> logoutUseCaseProvider,
      Provider<GetCurrentUserUseCase> getCurrentUserUseCaseProvider,
      Provider<AppStartupSeeder> appStartupSeederProvider,
      Provider<DemoSeeder> demoSeederProvider) {
    this.errorHandlerProvider = errorHandlerProvider;
    this.loginUseCaseProvider = loginUseCaseProvider;
    this.registerUseCaseProvider = registerUseCaseProvider;
    this.forgotPasswordUseCaseProvider = forgotPasswordUseCaseProvider;
    this.logoutUseCaseProvider = logoutUseCaseProvider;
    this.getCurrentUserUseCaseProvider = getCurrentUserUseCaseProvider;
    this.appStartupSeederProvider = appStartupSeederProvider;
    this.demoSeederProvider = demoSeederProvider;
  }

  @Override
  public AuthViewModel get() {
    return newInstance(errorHandlerProvider.get(), loginUseCaseProvider.get(), registerUseCaseProvider.get(), forgotPasswordUseCaseProvider.get(), logoutUseCaseProvider.get(), getCurrentUserUseCaseProvider.get(), appStartupSeederProvider.get(), demoSeederProvider.get());
  }

  public static AuthViewModel_Factory create(Provider<ErrorHandler> errorHandlerProvider,
      Provider<LoginUseCase> loginUseCaseProvider,
      Provider<RegisterUseCase> registerUseCaseProvider,
      Provider<ForgotPasswordUseCase> forgotPasswordUseCaseProvider,
      Provider<LogoutUseCase> logoutUseCaseProvider,
      Provider<GetCurrentUserUseCase> getCurrentUserUseCaseProvider,
      Provider<AppStartupSeeder> appStartupSeederProvider,
      Provider<DemoSeeder> demoSeederProvider) {
    return new AuthViewModel_Factory(errorHandlerProvider, loginUseCaseProvider, registerUseCaseProvider, forgotPasswordUseCaseProvider, logoutUseCaseProvider, getCurrentUserUseCaseProvider, appStartupSeederProvider, demoSeederProvider);
  }

  public static AuthViewModel newInstance(ErrorHandler errorHandler, LoginUseCase loginUseCase,
      RegisterUseCase registerUseCase, ForgotPasswordUseCase forgotPasswordUseCase,
      LogoutUseCase logoutUseCase, GetCurrentUserUseCase getCurrentUserUseCase,
      AppStartupSeeder appStartupSeeder, DemoSeeder demoSeeder) {
    return new AuthViewModel(errorHandler, loginUseCase, registerUseCase, forgotPasswordUseCase, logoutUseCase, getCurrentUserUseCase, appStartupSeeder, demoSeeder);
  }
}
