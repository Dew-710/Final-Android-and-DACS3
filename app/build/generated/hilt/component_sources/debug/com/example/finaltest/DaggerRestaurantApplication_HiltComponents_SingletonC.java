package com.example.finaltest;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.example.finaltest.core.error.ErrorHandler;
import com.example.finaltest.data.local.AppDatabase;
import com.example.finaltest.data.local.PendingOrderDao;
import com.example.finaltest.data.remote.firebase.AuthDataSource;
import com.example.finaltest.data.remote.firebase.FirestoreDataSource;
import com.example.finaltest.data.remote.firebase.StorageDataSource;
import com.example.finaltest.data.repository.AiRepositoryImpl;
import com.example.finaltest.data.repository.AuthRepositoryImpl;
import com.example.finaltest.data.repository.InventoryRepositoryImpl;
import com.example.finaltest.data.repository.IotRepositoryImpl;
import com.example.finaltest.data.repository.KitchenRepositoryImpl;
import com.example.finaltest.data.repository.MenuRepositoryImpl;
import com.example.finaltest.data.repository.NotificationRepositoryImpl;
import com.example.finaltest.data.repository.OrderRepositoryImpl;
import com.example.finaltest.data.repository.PaymentRepositoryImpl;
import com.example.finaltest.data.repository.ReportRepositoryImpl;
import com.example.finaltest.data.repository.RestaurantRepositoryImpl;
import com.example.finaltest.data.repository.TableRepositoryImpl;
import com.example.finaltest.data.repository.UserRoleRepositoryImpl;
import com.example.finaltest.data.service.AppStartupSeeder;
import com.example.finaltest.data.service.DemoSeeder;
import com.example.finaltest.di.DatabaseModule_ProvideDatabaseFactory;
import com.example.finaltest.di.DatabaseModule_ProvidePendingOrderDaoFactory;
import com.example.finaltest.di.FirebaseModule_ProvideFirebaseAuthFactory;
import com.example.finaltest.di.FirebaseModule_ProvideFirestoreFactory;
import com.example.finaltest.di.FirebaseModule_ProvideFunctionsFactory;
import com.example.finaltest.di.FirebaseModule_ProvideStorageFactory;
import com.example.finaltest.domain.usecase.auth.ForgotPasswordUseCase;
import com.example.finaltest.domain.usecase.auth.GetCurrentUserUseCase;
import com.example.finaltest.domain.usecase.auth.LoginUseCase;
import com.example.finaltest.domain.usecase.auth.LogoutUseCase;
import com.example.finaltest.domain.usecase.auth.RegisterUseCase;
import com.example.finaltest.domain.usecase.management.AssignRoleUseCase;
import com.example.finaltest.domain.usecase.management.ObserveCategoriesUseCase;
import com.example.finaltest.domain.usecase.management.ObserveMenuUseCase;
import com.example.finaltest.domain.usecase.management.ObserveRestaurantUseCase;
import com.example.finaltest.domain.usecase.management.ObserveStaffUseCase;
import com.example.finaltest.domain.usecase.management.ObserveTablesUseCase;
import com.example.finaltest.domain.usecase.management.SaveCategoryUseCase;
import com.example.finaltest.domain.usecase.management.SaveMenuItemUseCase;
import com.example.finaltest.domain.usecase.management.SaveRestaurantUseCase;
import com.example.finaltest.domain.usecase.management.SaveTableUseCase;
import com.example.finaltest.domain.usecase.management.SetDishAvailabilityUseCase;
import com.example.finaltest.domain.usecase.management.UpdateTableStatusUseCase;
import com.example.finaltest.presentation.auth.AuthViewModel;
import com.example.finaltest.presentation.auth.AuthViewModel_HiltModules;
import com.example.finaltest.presentation.management.MenuViewModel;
import com.example.finaltest.presentation.management.MenuViewModel_HiltModules;
import com.example.finaltest.presentation.management.RestaurantViewModel;
import com.example.finaltest.presentation.management.RestaurantViewModel_HiltModules;
import com.example.finaltest.presentation.management.StaffViewModel;
import com.example.finaltest.presentation.management.StaffViewModel_HiltModules;
import com.example.finaltest.presentation.management.TableViewModel;
import com.example.finaltest.presentation.management.TableViewModel_HiltModules;
import com.example.finaltest.presentation.operations.AiAssistantViewModel;
import com.example.finaltest.presentation.operations.AiAssistantViewModel_HiltModules;
import com.example.finaltest.presentation.operations.InventoryViewModel;
import com.example.finaltest.presentation.operations.InventoryViewModel_HiltModules;
import com.example.finaltest.presentation.operations.IotViewModel;
import com.example.finaltest.presentation.operations.IotViewModel_HiltModules;
import com.example.finaltest.presentation.operations.KitchenBoardViewModel;
import com.example.finaltest.presentation.operations.KitchenBoardViewModel_HiltModules;
import com.example.finaltest.presentation.operations.NotificationViewModel;
import com.example.finaltest.presentation.operations.NotificationViewModel_HiltModules;
import com.example.finaltest.presentation.operations.OrderViewModel;
import com.example.finaltest.presentation.operations.OrderViewModel_HiltModules;
import com.example.finaltest.presentation.operations.PaymentViewModel;
import com.example.finaltest.presentation.operations.PaymentViewModel_HiltModules;
import com.example.finaltest.presentation.operations.ReportViewModel;
import com.example.finaltest.presentation.operations.ReportViewModel_HiltModules;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.functions.FirebaseFunctions;
import com.google.firebase.storage.FirebaseStorage;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerRestaurantApplication_HiltComponents_SingletonC {
  private DaggerRestaurantApplication_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public RestaurantApplication_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements RestaurantApplication_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public RestaurantApplication_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements RestaurantApplication_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public RestaurantApplication_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements RestaurantApplication_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public RestaurantApplication_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements RestaurantApplication_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public RestaurantApplication_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements RestaurantApplication_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public RestaurantApplication_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements RestaurantApplication_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public RestaurantApplication_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements RestaurantApplication_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public RestaurantApplication_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends RestaurantApplication_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends RestaurantApplication_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends RestaurantApplication_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends RestaurantApplication_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(ImmutableMap.<String, Boolean>builderWithExpectedSize(13).put(LazyClassKeyProvider.com_example_finaltest_presentation_operations_AiAssistantViewModel, AiAssistantViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_finaltest_presentation_auth_AuthViewModel, AuthViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_finaltest_presentation_operations_InventoryViewModel, InventoryViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_finaltest_presentation_operations_IotViewModel, IotViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_finaltest_presentation_operations_KitchenBoardViewModel, KitchenBoardViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_finaltest_presentation_management_MenuViewModel, MenuViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_finaltest_presentation_operations_NotificationViewModel, NotificationViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_finaltest_presentation_operations_OrderViewModel, OrderViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_finaltest_presentation_operations_PaymentViewModel, PaymentViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_finaltest_presentation_operations_ReportViewModel, ReportViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_finaltest_presentation_management_RestaurantViewModel, RestaurantViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_finaltest_presentation_management_StaffViewModel, StaffViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_example_finaltest_presentation_management_TableViewModel, TableViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_example_finaltest_presentation_auth_AuthViewModel = "com.example.finaltest.presentation.auth.AuthViewModel";

      static String com_example_finaltest_presentation_operations_ReportViewModel = "com.example.finaltest.presentation.operations.ReportViewModel";

      static String com_example_finaltest_presentation_management_StaffViewModel = "com.example.finaltest.presentation.management.StaffViewModel";

      static String com_example_finaltest_presentation_operations_InventoryViewModel = "com.example.finaltest.presentation.operations.InventoryViewModel";

      static String com_example_finaltest_presentation_management_MenuViewModel = "com.example.finaltest.presentation.management.MenuViewModel";

      static String com_example_finaltest_presentation_management_RestaurantViewModel = "com.example.finaltest.presentation.management.RestaurantViewModel";

      static String com_example_finaltest_presentation_operations_KitchenBoardViewModel = "com.example.finaltest.presentation.operations.KitchenBoardViewModel";

      static String com_example_finaltest_presentation_operations_NotificationViewModel = "com.example.finaltest.presentation.operations.NotificationViewModel";

      static String com_example_finaltest_presentation_operations_PaymentViewModel = "com.example.finaltest.presentation.operations.PaymentViewModel";

      static String com_example_finaltest_presentation_operations_IotViewModel = "com.example.finaltest.presentation.operations.IotViewModel";

      static String com_example_finaltest_presentation_management_TableViewModel = "com.example.finaltest.presentation.management.TableViewModel";

      static String com_example_finaltest_presentation_operations_AiAssistantViewModel = "com.example.finaltest.presentation.operations.AiAssistantViewModel";

      static String com_example_finaltest_presentation_operations_OrderViewModel = "com.example.finaltest.presentation.operations.OrderViewModel";

      @KeepFieldType
      AuthViewModel com_example_finaltest_presentation_auth_AuthViewModel2;

      @KeepFieldType
      ReportViewModel com_example_finaltest_presentation_operations_ReportViewModel2;

      @KeepFieldType
      StaffViewModel com_example_finaltest_presentation_management_StaffViewModel2;

      @KeepFieldType
      InventoryViewModel com_example_finaltest_presentation_operations_InventoryViewModel2;

      @KeepFieldType
      MenuViewModel com_example_finaltest_presentation_management_MenuViewModel2;

      @KeepFieldType
      RestaurantViewModel com_example_finaltest_presentation_management_RestaurantViewModel2;

      @KeepFieldType
      KitchenBoardViewModel com_example_finaltest_presentation_operations_KitchenBoardViewModel2;

      @KeepFieldType
      NotificationViewModel com_example_finaltest_presentation_operations_NotificationViewModel2;

      @KeepFieldType
      PaymentViewModel com_example_finaltest_presentation_operations_PaymentViewModel2;

      @KeepFieldType
      IotViewModel com_example_finaltest_presentation_operations_IotViewModel2;

      @KeepFieldType
      TableViewModel com_example_finaltest_presentation_management_TableViewModel2;

      @KeepFieldType
      AiAssistantViewModel com_example_finaltest_presentation_operations_AiAssistantViewModel2;

      @KeepFieldType
      OrderViewModel com_example_finaltest_presentation_operations_OrderViewModel2;
    }
  }

  private static final class ViewModelCImpl extends RestaurantApplication_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AiAssistantViewModel> aiAssistantViewModelProvider;

    private Provider<AuthViewModel> authViewModelProvider;

    private Provider<InventoryViewModel> inventoryViewModelProvider;

    private Provider<IotViewModel> iotViewModelProvider;

    private Provider<KitchenBoardViewModel> kitchenBoardViewModelProvider;

    private Provider<MenuViewModel> menuViewModelProvider;

    private Provider<NotificationViewModel> notificationViewModelProvider;

    private Provider<OrderViewModel> orderViewModelProvider;

    private Provider<PaymentViewModel> paymentViewModelProvider;

    private Provider<ReportViewModel> reportViewModelProvider;

    private Provider<RestaurantViewModel> restaurantViewModelProvider;

    private Provider<StaffViewModel> staffViewModelProvider;

    private Provider<TableViewModel> tableViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    private LoginUseCase loginUseCase() {
      return new LoginUseCase(singletonCImpl.authRepositoryImplProvider.get());
    }

    private RegisterUseCase registerUseCase() {
      return new RegisterUseCase(singletonCImpl.authRepositoryImplProvider.get());
    }

    private ForgotPasswordUseCase forgotPasswordUseCase() {
      return new ForgotPasswordUseCase(singletonCImpl.authRepositoryImplProvider.get());
    }

    private LogoutUseCase logoutUseCase() {
      return new LogoutUseCase(singletonCImpl.authRepositoryImplProvider.get());
    }

    private GetCurrentUserUseCase getCurrentUserUseCase() {
      return new GetCurrentUserUseCase(singletonCImpl.authRepositoryImplProvider.get());
    }

    private ObserveMenuUseCase observeMenuUseCase() {
      return new ObserveMenuUseCase(singletonCImpl.menuRepositoryImplProvider.get());
    }

    private ObserveCategoriesUseCase observeCategoriesUseCase() {
      return new ObserveCategoriesUseCase(singletonCImpl.menuRepositoryImplProvider.get());
    }

    private SaveCategoryUseCase saveCategoryUseCase() {
      return new SaveCategoryUseCase(singletonCImpl.menuRepositoryImplProvider.get());
    }

    private SaveMenuItemUseCase saveMenuItemUseCase() {
      return new SaveMenuItemUseCase(singletonCImpl.menuRepositoryImplProvider.get());
    }

    private SetDishAvailabilityUseCase setDishAvailabilityUseCase() {
      return new SetDishAvailabilityUseCase(singletonCImpl.menuRepositoryImplProvider.get());
    }

    private ObserveRestaurantUseCase observeRestaurantUseCase() {
      return new ObserveRestaurantUseCase(singletonCImpl.restaurantRepositoryImplProvider.get());
    }

    private SaveRestaurantUseCase saveRestaurantUseCase() {
      return new SaveRestaurantUseCase(singletonCImpl.restaurantRepositoryImplProvider.get());
    }

    private ObserveStaffUseCase observeStaffUseCase() {
      return new ObserveStaffUseCase(singletonCImpl.userRoleRepositoryImplProvider.get());
    }

    private AssignRoleUseCase assignRoleUseCase() {
      return new AssignRoleUseCase(singletonCImpl.userRoleRepositoryImplProvider.get());
    }

    private ObserveTablesUseCase observeTablesUseCase() {
      return new ObserveTablesUseCase(singletonCImpl.tableRepositoryImplProvider.get());
    }

    private SaveTableUseCase saveTableUseCase() {
      return new SaveTableUseCase(singletonCImpl.tableRepositoryImplProvider.get());
    }

    private UpdateTableStatusUseCase updateTableStatusUseCase() {
      return new UpdateTableStatusUseCase(singletonCImpl.tableRepositoryImplProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.aiAssistantViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.authViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.inventoryViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.iotViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.kitchenBoardViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.menuViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.notificationViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.orderViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.paymentViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.reportViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.restaurantViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
      this.staffViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 11);
      this.tableViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 12);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(ImmutableMap.<String, javax.inject.Provider<ViewModel>>builderWithExpectedSize(13).put(LazyClassKeyProvider.com_example_finaltest_presentation_operations_AiAssistantViewModel, ((Provider) aiAssistantViewModelProvider)).put(LazyClassKeyProvider.com_example_finaltest_presentation_auth_AuthViewModel, ((Provider) authViewModelProvider)).put(LazyClassKeyProvider.com_example_finaltest_presentation_operations_InventoryViewModel, ((Provider) inventoryViewModelProvider)).put(LazyClassKeyProvider.com_example_finaltest_presentation_operations_IotViewModel, ((Provider) iotViewModelProvider)).put(LazyClassKeyProvider.com_example_finaltest_presentation_operations_KitchenBoardViewModel, ((Provider) kitchenBoardViewModelProvider)).put(LazyClassKeyProvider.com_example_finaltest_presentation_management_MenuViewModel, ((Provider) menuViewModelProvider)).put(LazyClassKeyProvider.com_example_finaltest_presentation_operations_NotificationViewModel, ((Provider) notificationViewModelProvider)).put(LazyClassKeyProvider.com_example_finaltest_presentation_operations_OrderViewModel, ((Provider) orderViewModelProvider)).put(LazyClassKeyProvider.com_example_finaltest_presentation_operations_PaymentViewModel, ((Provider) paymentViewModelProvider)).put(LazyClassKeyProvider.com_example_finaltest_presentation_operations_ReportViewModel, ((Provider) reportViewModelProvider)).put(LazyClassKeyProvider.com_example_finaltest_presentation_management_RestaurantViewModel, ((Provider) restaurantViewModelProvider)).put(LazyClassKeyProvider.com_example_finaltest_presentation_management_StaffViewModel, ((Provider) staffViewModelProvider)).put(LazyClassKeyProvider.com_example_finaltest_presentation_management_TableViewModel, ((Provider) tableViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<Class<?>, Object>of();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_example_finaltest_presentation_operations_PaymentViewModel = "com.example.finaltest.presentation.operations.PaymentViewModel";

      static String com_example_finaltest_presentation_management_MenuViewModel = "com.example.finaltest.presentation.management.MenuViewModel";

      static String com_example_finaltest_presentation_operations_IotViewModel = "com.example.finaltest.presentation.operations.IotViewModel";

      static String com_example_finaltest_presentation_operations_AiAssistantViewModel = "com.example.finaltest.presentation.operations.AiAssistantViewModel";

      static String com_example_finaltest_presentation_management_StaffViewModel = "com.example.finaltest.presentation.management.StaffViewModel";

      static String com_example_finaltest_presentation_operations_NotificationViewModel = "com.example.finaltest.presentation.operations.NotificationViewModel";

      static String com_example_finaltest_presentation_operations_OrderViewModel = "com.example.finaltest.presentation.operations.OrderViewModel";

      static String com_example_finaltest_presentation_operations_InventoryViewModel = "com.example.finaltest.presentation.operations.InventoryViewModel";

      static String com_example_finaltest_presentation_operations_ReportViewModel = "com.example.finaltest.presentation.operations.ReportViewModel";

      static String com_example_finaltest_presentation_operations_KitchenBoardViewModel = "com.example.finaltest.presentation.operations.KitchenBoardViewModel";

      static String com_example_finaltest_presentation_management_RestaurantViewModel = "com.example.finaltest.presentation.management.RestaurantViewModel";

      static String com_example_finaltest_presentation_management_TableViewModel = "com.example.finaltest.presentation.management.TableViewModel";

      static String com_example_finaltest_presentation_auth_AuthViewModel = "com.example.finaltest.presentation.auth.AuthViewModel";

      @KeepFieldType
      PaymentViewModel com_example_finaltest_presentation_operations_PaymentViewModel2;

      @KeepFieldType
      MenuViewModel com_example_finaltest_presentation_management_MenuViewModel2;

      @KeepFieldType
      IotViewModel com_example_finaltest_presentation_operations_IotViewModel2;

      @KeepFieldType
      AiAssistantViewModel com_example_finaltest_presentation_operations_AiAssistantViewModel2;

      @KeepFieldType
      StaffViewModel com_example_finaltest_presentation_management_StaffViewModel2;

      @KeepFieldType
      NotificationViewModel com_example_finaltest_presentation_operations_NotificationViewModel2;

      @KeepFieldType
      OrderViewModel com_example_finaltest_presentation_operations_OrderViewModel2;

      @KeepFieldType
      InventoryViewModel com_example_finaltest_presentation_operations_InventoryViewModel2;

      @KeepFieldType
      ReportViewModel com_example_finaltest_presentation_operations_ReportViewModel2;

      @KeepFieldType
      KitchenBoardViewModel com_example_finaltest_presentation_operations_KitchenBoardViewModel2;

      @KeepFieldType
      RestaurantViewModel com_example_finaltest_presentation_management_RestaurantViewModel2;

      @KeepFieldType
      TableViewModel com_example_finaltest_presentation_management_TableViewModel2;

      @KeepFieldType
      AuthViewModel com_example_finaltest_presentation_auth_AuthViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.example.finaltest.presentation.operations.AiAssistantViewModel 
          return (T) new AiAssistantViewModel(singletonCImpl.aiRepositoryImplProvider.get());

          case 1: // com.example.finaltest.presentation.auth.AuthViewModel 
          return (T) new AuthViewModel(singletonCImpl.errorHandlerProvider.get(), viewModelCImpl.loginUseCase(), viewModelCImpl.registerUseCase(), viewModelCImpl.forgotPasswordUseCase(), viewModelCImpl.logoutUseCase(), viewModelCImpl.getCurrentUserUseCase(), singletonCImpl.appStartupSeederProvider.get(), singletonCImpl.demoSeederProvider.get());

          case 2: // com.example.finaltest.presentation.operations.InventoryViewModel 
          return (T) new InventoryViewModel(singletonCImpl.inventoryRepositoryImplProvider.get());

          case 3: // com.example.finaltest.presentation.operations.IotViewModel 
          return (T) new IotViewModel(singletonCImpl.iotRepositoryImplProvider.get());

          case 4: // com.example.finaltest.presentation.operations.KitchenBoardViewModel 
          return (T) new KitchenBoardViewModel(singletonCImpl.kitchenRepositoryImplProvider.get());

          case 5: // com.example.finaltest.presentation.management.MenuViewModel 
          return (T) new MenuViewModel(viewModelCImpl.observeMenuUseCase(), viewModelCImpl.observeCategoriesUseCase(), viewModelCImpl.saveCategoryUseCase(), viewModelCImpl.saveMenuItemUseCase(), viewModelCImpl.setDishAvailabilityUseCase());

          case 6: // com.example.finaltest.presentation.operations.NotificationViewModel 
          return (T) new NotificationViewModel(singletonCImpl.notificationRepositoryImplProvider.get());

          case 7: // com.example.finaltest.presentation.operations.OrderViewModel 
          return (T) new OrderViewModel(singletonCImpl.orderRepositoryImplProvider.get());

          case 8: // com.example.finaltest.presentation.operations.PaymentViewModel 
          return (T) new PaymentViewModel(singletonCImpl.paymentRepositoryImplProvider.get());

          case 9: // com.example.finaltest.presentation.operations.ReportViewModel 
          return (T) new ReportViewModel(singletonCImpl.reportRepositoryImplProvider.get());

          case 10: // com.example.finaltest.presentation.management.RestaurantViewModel 
          return (T) new RestaurantViewModel(viewModelCImpl.observeRestaurantUseCase(), viewModelCImpl.saveRestaurantUseCase());

          case 11: // com.example.finaltest.presentation.management.StaffViewModel 
          return (T) new StaffViewModel(viewModelCImpl.observeStaffUseCase(), viewModelCImpl.assignRoleUseCase());

          case 12: // com.example.finaltest.presentation.management.TableViewModel 
          return (T) new TableViewModel(viewModelCImpl.observeTablesUseCase(), viewModelCImpl.saveTableUseCase(), viewModelCImpl.updateTableStatusUseCase(), singletonCImpl.tableRepositoryImplProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends RestaurantApplication_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends RestaurantApplication_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends RestaurantApplication_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<FirebaseFunctions> provideFunctionsProvider;

    private Provider<FirebaseFirestore> provideFirestoreProvider;

    private Provider<FirestoreDataSource> firestoreDataSourceProvider;

    private Provider<DemoSeeder> demoSeederProvider;

    private Provider<AppStartupSeeder> appStartupSeederProvider;

    private Provider<AiRepositoryImpl> aiRepositoryImplProvider;

    private Provider<ErrorHandler> errorHandlerProvider;

    private Provider<FirebaseAuth> provideFirebaseAuthProvider;

    private Provider<AuthDataSource> authDataSourceProvider;

    private Provider<AuthRepositoryImpl> authRepositoryImplProvider;

    private Provider<InventoryRepositoryImpl> inventoryRepositoryImplProvider;

    private Provider<IotRepositoryImpl> iotRepositoryImplProvider;

    private Provider<AppDatabase> provideDatabaseProvider;

    private Provider<OrderRepositoryImpl> orderRepositoryImplProvider;

    private Provider<KitchenRepositoryImpl> kitchenRepositoryImplProvider;

    private Provider<FirebaseStorage> provideStorageProvider;

    private Provider<StorageDataSource> storageDataSourceProvider;

    private Provider<MenuRepositoryImpl> menuRepositoryImplProvider;

    private Provider<NotificationRepositoryImpl> notificationRepositoryImplProvider;

    private Provider<PaymentRepositoryImpl> paymentRepositoryImplProvider;

    private Provider<ReportRepositoryImpl> reportRepositoryImplProvider;

    private Provider<RestaurantRepositoryImpl> restaurantRepositoryImplProvider;

    private Provider<UserRoleRepositoryImpl> userRoleRepositoryImplProvider;

    private Provider<TableRepositoryImpl> tableRepositoryImplProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private PendingOrderDao pendingOrderDao() {
      return DatabaseModule_ProvidePendingOrderDaoFactory.providePendingOrderDao(provideDatabaseProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideFunctionsProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseFunctions>(singletonCImpl, 1));
      this.provideFirestoreProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseFirestore>(singletonCImpl, 4));
      this.firestoreDataSourceProvider = DoubleCheck.provider(new SwitchingProvider<FirestoreDataSource>(singletonCImpl, 3));
      this.demoSeederProvider = DoubleCheck.provider(new SwitchingProvider<DemoSeeder>(singletonCImpl, 2));
      this.appStartupSeederProvider = DoubleCheck.provider(new SwitchingProvider<AppStartupSeeder>(singletonCImpl, 0));
      this.aiRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<AiRepositoryImpl>(singletonCImpl, 5));
      this.errorHandlerProvider = DoubleCheck.provider(new SwitchingProvider<ErrorHandler>(singletonCImpl, 6));
      this.provideFirebaseAuthProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseAuth>(singletonCImpl, 9));
      this.authDataSourceProvider = DoubleCheck.provider(new SwitchingProvider<AuthDataSource>(singletonCImpl, 8));
      this.authRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<AuthRepositoryImpl>(singletonCImpl, 7));
      this.inventoryRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<InventoryRepositoryImpl>(singletonCImpl, 10));
      this.iotRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<IotRepositoryImpl>(singletonCImpl, 11));
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<AppDatabase>(singletonCImpl, 14));
      this.orderRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<OrderRepositoryImpl>(singletonCImpl, 13));
      this.kitchenRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<KitchenRepositoryImpl>(singletonCImpl, 12));
      this.provideStorageProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseStorage>(singletonCImpl, 17));
      this.storageDataSourceProvider = DoubleCheck.provider(new SwitchingProvider<StorageDataSource>(singletonCImpl, 16));
      this.menuRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<MenuRepositoryImpl>(singletonCImpl, 15));
      this.notificationRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<NotificationRepositoryImpl>(singletonCImpl, 18));
      this.paymentRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<PaymentRepositoryImpl>(singletonCImpl, 19));
      this.reportRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<ReportRepositoryImpl>(singletonCImpl, 20));
      this.restaurantRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<RestaurantRepositoryImpl>(singletonCImpl, 21));
      this.userRoleRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<UserRoleRepositoryImpl>(singletonCImpl, 22));
      this.tableRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<TableRepositoryImpl>(singletonCImpl, 23));
    }

    @Override
    public void injectRestaurantApplication(RestaurantApplication restaurantApplication) {
      injectRestaurantApplication2(restaurantApplication);
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return ImmutableSet.<Boolean>of();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    @CanIgnoreReturnValue
    private RestaurantApplication injectRestaurantApplication2(RestaurantApplication instance) {
      RestaurantApplication_MembersInjector.injectAppStartupSeeder(instance, appStartupSeederProvider.get());
      return instance;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.example.finaltest.data.service.AppStartupSeeder 
          return (T) new AppStartupSeeder(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule), singletonCImpl.provideFunctionsProvider.get(), singletonCImpl.demoSeederProvider.get());

          case 1: // com.google.firebase.functions.FirebaseFunctions 
          return (T) FirebaseModule_ProvideFunctionsFactory.provideFunctions();

          case 2: // com.example.finaltest.data.service.DemoSeeder 
          return (T) new DemoSeeder(singletonCImpl.firestoreDataSourceProvider.get());

          case 3: // com.example.finaltest.data.remote.firebase.FirestoreDataSource 
          return (T) new FirestoreDataSource(singletonCImpl.provideFirestoreProvider.get());

          case 4: // com.google.firebase.firestore.FirebaseFirestore 
          return (T) FirebaseModule_ProvideFirestoreFactory.provideFirestore();

          case 5: // com.example.finaltest.data.repository.AiRepositoryImpl 
          return (T) new AiRepositoryImpl(singletonCImpl.firestoreDataSourceProvider.get());

          case 6: // com.example.finaltest.core.error.ErrorHandler 
          return (T) new ErrorHandler();

          case 7: // com.example.finaltest.data.repository.AuthRepositoryImpl 
          return (T) new AuthRepositoryImpl(singletonCImpl.authDataSourceProvider.get(), singletonCImpl.firestoreDataSourceProvider.get());

          case 8: // com.example.finaltest.data.remote.firebase.AuthDataSource 
          return (T) new AuthDataSource(singletonCImpl.provideFirebaseAuthProvider.get());

          case 9: // com.google.firebase.auth.FirebaseAuth 
          return (T) FirebaseModule_ProvideFirebaseAuthFactory.provideFirebaseAuth();

          case 10: // com.example.finaltest.data.repository.InventoryRepositoryImpl 
          return (T) new InventoryRepositoryImpl(singletonCImpl.firestoreDataSourceProvider.get());

          case 11: // com.example.finaltest.data.repository.IotRepositoryImpl 
          return (T) new IotRepositoryImpl(singletonCImpl.firestoreDataSourceProvider.get());

          case 12: // com.example.finaltest.data.repository.KitchenRepositoryImpl 
          return (T) new KitchenRepositoryImpl(singletonCImpl.orderRepositoryImplProvider.get(), singletonCImpl.firestoreDataSourceProvider.get());

          case 13: // com.example.finaltest.data.repository.OrderRepositoryImpl 
          return (T) new OrderRepositoryImpl(singletonCImpl.firestoreDataSourceProvider.get(), singletonCImpl.pendingOrderDao());

          case 14: // com.example.finaltest.data.local.AppDatabase 
          return (T) DatabaseModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 15: // com.example.finaltest.data.repository.MenuRepositoryImpl 
          return (T) new MenuRepositoryImpl(singletonCImpl.firestoreDataSourceProvider.get(), singletonCImpl.storageDataSourceProvider.get());

          case 16: // com.example.finaltest.data.remote.firebase.StorageDataSource 
          return (T) new StorageDataSource(singletonCImpl.provideStorageProvider.get());

          case 17: // com.google.firebase.storage.FirebaseStorage 
          return (T) FirebaseModule_ProvideStorageFactory.provideStorage();

          case 18: // com.example.finaltest.data.repository.NotificationRepositoryImpl 
          return (T) new NotificationRepositoryImpl(singletonCImpl.firestoreDataSourceProvider.get());

          case 19: // com.example.finaltest.data.repository.PaymentRepositoryImpl 
          return (T) new PaymentRepositoryImpl(singletonCImpl.firestoreDataSourceProvider.get());

          case 20: // com.example.finaltest.data.repository.ReportRepositoryImpl 
          return (T) new ReportRepositoryImpl(singletonCImpl.firestoreDataSourceProvider.get());

          case 21: // com.example.finaltest.data.repository.RestaurantRepositoryImpl 
          return (T) new RestaurantRepositoryImpl(singletonCImpl.firestoreDataSourceProvider.get(), singletonCImpl.storageDataSourceProvider.get());

          case 22: // com.example.finaltest.data.repository.UserRoleRepositoryImpl 
          return (T) new UserRoleRepositoryImpl(singletonCImpl.firestoreDataSourceProvider.get());

          case 23: // com.example.finaltest.data.repository.TableRepositoryImpl 
          return (T) new TableRepositoryImpl(singletonCImpl.firestoreDataSourceProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
