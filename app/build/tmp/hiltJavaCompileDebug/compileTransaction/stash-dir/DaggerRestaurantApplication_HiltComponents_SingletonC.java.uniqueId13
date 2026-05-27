package com.example.finaltest;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.example.finaltest.data.repository.AnalyticsRepository;
import com.example.finaltest.data.repository.AuthRepository;
import com.example.finaltest.data.repository.FirebaseReservationRepository;
import com.example.finaltest.data.repository.FirebaseTableRepository;
import com.example.finaltest.data.repository.FoodRepository;
import com.example.finaltest.data.repository.MenuRepository;
import com.example.finaltest.data.repository.NotificationRepository;
import com.example.finaltest.data.repository.OrderRepository;
import com.example.finaltest.data.repository.RealtimeRepository;
import com.example.finaltest.data.repository.VoucherRepository;
import com.example.finaltest.data.service.DatabaseSeeder;
import com.example.finaltest.di.AppModule_ProvideFirebaseAuthFactory;
import com.example.finaltest.di.AppModule_ProvideFirebaseDatabaseFactory;
import com.example.finaltest.di.AppModule_ProvideFirebaseFunctionsFactory;
import com.example.finaltest.di.AppModule_ProvideFirestoreFactory;
import com.example.finaltest.di.RepositoryModule_ProvideAnalyticsRepositoryFactory;
import com.example.finaltest.di.RepositoryModule_ProvideAuthRepositoryFactory;
import com.example.finaltest.di.RepositoryModule_ProvideFoodRepositoryFactory;
import com.example.finaltest.di.RepositoryModule_ProvideMenuRepositoryFactory;
import com.example.finaltest.di.RepositoryModule_ProvideNotificationRepositoryFactory;
import com.example.finaltest.di.RepositoryModule_ProvideOrderRepositoryFactory;
import com.example.finaltest.di.RepositoryModule_ProvideRealtimeRepositoryFactory;
import com.example.finaltest.di.RepositoryModule_ProvideReservationRepositoryFactory;
import com.example.finaltest.di.RepositoryModule_ProvideTableRepositoryFactory;
import com.example.finaltest.di.RepositoryModule_ProvideVoucherRepositoryFactory;
import com.example.finaltest.domain.usecase.analytics.GetRevenueReportUseCase;
import com.example.finaltest.domain.usecase.analytics.GetTopFoodsUseCase;
import com.example.finaltest.domain.usecase.menu.GetMenuUseCase;
import com.example.finaltest.domain.usecase.menu.SearchFoodUseCase;
import com.example.finaltest.domain.usecase.order.CancelOrderUseCase;
import com.example.finaltest.domain.usecase.order.CreateOrderUseCase;
import com.example.finaltest.domain.usecase.order.GetOrderHistoryUseCase;
import com.example.finaltest.domain.usecase.order.UpdateOrderStatusUseCase;
import com.example.finaltest.ui.auth.LoginViewModel;
import com.example.finaltest.ui.auth.LoginViewModel_HiltModules;
import com.example.finaltest.ui.auth.LoginViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.example.finaltest.ui.auth.LoginViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.example.finaltest.ui.reservation.ReservationViewModel;
import com.example.finaltest.ui.reservation.ReservationViewModel_HiltModules;
import com.example.finaltest.ui.reservation.ReservationViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.example.finaltest.ui.reservation.ReservationViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.example.finaltest.ui.viewmodel.AdminViewModel;
import com.example.finaltest.ui.viewmodel.AdminViewModel_HiltModules;
import com.example.finaltest.ui.viewmodel.AdminViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.example.finaltest.ui.viewmodel.AdminViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.example.finaltest.ui.viewmodel.AnalyticsViewModel;
import com.example.finaltest.ui.viewmodel.AnalyticsViewModel_HiltModules;
import com.example.finaltest.ui.viewmodel.AnalyticsViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.example.finaltest.ui.viewmodel.AnalyticsViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.example.finaltest.ui.viewmodel.FoodViewModel;
import com.example.finaltest.ui.viewmodel.FoodViewModel_HiltModules;
import com.example.finaltest.ui.viewmodel.FoodViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.example.finaltest.ui.viewmodel.FoodViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.example.finaltest.ui.viewmodel.KitchenViewModel;
import com.example.finaltest.ui.viewmodel.KitchenViewModel_HiltModules;
import com.example.finaltest.ui.viewmodel.KitchenViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.example.finaltest.ui.viewmodel.KitchenViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.example.finaltest.ui.viewmodel.MenuViewModel;
import com.example.finaltest.ui.viewmodel.MenuViewModel_HiltModules;
import com.example.finaltest.ui.viewmodel.MenuViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.example.finaltest.ui.viewmodel.MenuViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.example.finaltest.ui.viewmodel.NotificationViewModel;
import com.example.finaltest.ui.viewmodel.NotificationViewModel_HiltModules;
import com.example.finaltest.ui.viewmodel.NotificationViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.example.finaltest.ui.viewmodel.NotificationViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.example.finaltest.ui.viewmodel.OrderViewModel;
import com.example.finaltest.ui.viewmodel.OrderViewModel_HiltModules;
import com.example.finaltest.ui.viewmodel.OrderViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.example.finaltest.ui.viewmodel.OrderViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.example.finaltest.ui.viewmodel.ProfileViewModel;
import com.example.finaltest.ui.viewmodel.ProfileViewModel_HiltModules;
import com.example.finaltest.ui.viewmodel.ProfileViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.example.finaltest.ui.viewmodel.ProfileViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.example.finaltest.ui.viewmodel.StaffViewModel;
import com.example.finaltest.ui.viewmodel.StaffViewModel_HiltModules;
import com.example.finaltest.ui.viewmodel.StaffViewModel_HiltModules_BindsModule_Binds_LazyMapKey;
import com.example.finaltest.ui.viewmodel.StaffViewModel_HiltModules_KeyModule_Provide_LazyMapKey;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.functions.FirebaseFunctions;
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
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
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
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class DaggerRestaurantApplication_HiltComponents_SingletonC {
  private DaggerRestaurantApplication_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static RestaurantApplication_HiltComponents.SingletonC create() {
    return new Builder().build();
  }

  public static final class Builder {
    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public RestaurantApplication_HiltComponents.SingletonC build() {
      return new SingletonCImpl();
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

    ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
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

    FragmentCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, Fragment fragmentParam) {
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

    ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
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

    ActivityCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    ImmutableMap keySetMapOfClassOfAndBooleanBuilder() {
      ImmutableMap.Builder mapBuilder = ImmutableMap.<String, Boolean>builderWithExpectedSize(11);
      mapBuilder.put(AdminViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, AdminViewModel_HiltModules.KeyModule.provide());
      mapBuilder.put(AnalyticsViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, AnalyticsViewModel_HiltModules.KeyModule.provide());
      mapBuilder.put(FoodViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, FoodViewModel_HiltModules.KeyModule.provide());
      mapBuilder.put(KitchenViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, KitchenViewModel_HiltModules.KeyModule.provide());
      mapBuilder.put(LoginViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, LoginViewModel_HiltModules.KeyModule.provide());
      mapBuilder.put(MenuViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, MenuViewModel_HiltModules.KeyModule.provide());
      mapBuilder.put(NotificationViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, NotificationViewModel_HiltModules.KeyModule.provide());
      mapBuilder.put(OrderViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, OrderViewModel_HiltModules.KeyModule.provide());
      mapBuilder.put(ProfileViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, ProfileViewModel_HiltModules.KeyModule.provide());
      mapBuilder.put(ReservationViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, ReservationViewModel_HiltModules.KeyModule.provide());
      mapBuilder.put(StaffViewModel_HiltModules_KeyModule_Provide_LazyMapKey.lazyClassKeyName, StaffViewModel_HiltModules.KeyModule.provide());
      return mapBuilder.build();
    }

    @Override
    public void injectMainActivity(MainActivity arg0) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(keySetMapOfClassOfAndBooleanBuilder());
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
  }

  private static final class ViewModelCImpl extends RestaurantApplication_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    Provider<AdminViewModel> adminViewModelProvider;

    Provider<AnalyticsViewModel> analyticsViewModelProvider;

    Provider<FoodViewModel> foodViewModelProvider;

    Provider<KitchenViewModel> kitchenViewModelProvider;

    Provider<LoginViewModel> loginViewModelProvider;

    Provider<MenuViewModel> menuViewModelProvider;

    Provider<NotificationViewModel> notificationViewModelProvider;

    Provider<OrderViewModel> orderViewModelProvider;

    Provider<ProfileViewModel> profileViewModelProvider;

    Provider<ReservationViewModel> reservationViewModelProvider;

    Provider<StaffViewModel> staffViewModelProvider;

    ViewModelCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        SavedStateHandle savedStateHandleParam, ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    GetRevenueReportUseCase getRevenueReportUseCase() {
      return new GetRevenueReportUseCase(singletonCImpl.provideAnalyticsRepositoryProvider.get());
    }

    GetTopFoodsUseCase getTopFoodsUseCase() {
      return new GetTopFoodsUseCase(singletonCImpl.provideAnalyticsRepositoryProvider.get());
    }

    GetMenuUseCase getMenuUseCase() {
      return new GetMenuUseCase(singletonCImpl.provideMenuRepositoryProvider.get(), singletonCImpl.provideFoodRepositoryProvider.get());
    }

    SearchFoodUseCase searchFoodUseCase() {
      return new SearchFoodUseCase(singletonCImpl.provideFoodRepositoryProvider.get());
    }

    CreateOrderUseCase createOrderUseCase() {
      return new CreateOrderUseCase(singletonCImpl.provideOrderRepositoryProvider.get(), singletonCImpl.provideVoucherRepositoryProvider.get());
    }

    UpdateOrderStatusUseCase updateOrderStatusUseCase() {
      return new UpdateOrderStatusUseCase(singletonCImpl.provideOrderRepositoryProvider.get());
    }

    GetOrderHistoryUseCase getOrderHistoryUseCase() {
      return new GetOrderHistoryUseCase(singletonCImpl.provideOrderRepositoryProvider.get());
    }

    CancelOrderUseCase cancelOrderUseCase() {
      return new CancelOrderUseCase(singletonCImpl.provideOrderRepositoryProvider.get());
    }

    ImmutableMap hiltViewModelMapMapOfClassOfAndProviderOfViewModelBuilder() {
      ImmutableMap.Builder mapBuilder = ImmutableMap.<String, javax.inject.Provider<ViewModel>>builderWithExpectedSize(11);
      mapBuilder.put(AdminViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (adminViewModelProvider)));
      mapBuilder.put(AnalyticsViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (analyticsViewModelProvider)));
      mapBuilder.put(FoodViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (foodViewModelProvider)));
      mapBuilder.put(KitchenViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (kitchenViewModelProvider)));
      mapBuilder.put(LoginViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (loginViewModelProvider)));
      mapBuilder.put(MenuViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (menuViewModelProvider)));
      mapBuilder.put(NotificationViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (notificationViewModelProvider)));
      mapBuilder.put(OrderViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (orderViewModelProvider)));
      mapBuilder.put(ProfileViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (profileViewModelProvider)));
      mapBuilder.put(ReservationViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (reservationViewModelProvider)));
      mapBuilder.put(StaffViewModel_HiltModules_BindsModule_Binds_LazyMapKey.lazyClassKeyName, ((Provider) (staffViewModelProvider)));
      return mapBuilder.build();
    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.adminViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.analyticsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.foodViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.kitchenViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.loginViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.menuViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.notificationViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.orderViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.reservationViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.staffViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(hiltViewModelMapMapOfClassOfAndProviderOfViewModelBuilder());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return ImmutableMap.<Class<?>, Object>of();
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

      @Override
      @SuppressWarnings("unchecked")
      public T get() {
        switch (id) {
          case 0: // com.example.finaltest.ui.viewmodel.AdminViewModel
          return (T) new AdminViewModel(singletonCImpl.provideOrderRepositoryProvider.get(), singletonCImpl.provideTableRepositoryProvider.get(), singletonCImpl.provideFoodRepositoryProvider.get(), singletonCImpl.provideAuthRepositoryProvider.get(), singletonCImpl.databaseSeederProvider.get(), singletonCImpl.provideFirestoreProvider.get());

          case 1: // com.example.finaltest.ui.viewmodel.AnalyticsViewModel
          return (T) new AnalyticsViewModel(viewModelCImpl.getRevenueReportUseCase(), viewModelCImpl.getTopFoodsUseCase());

          case 2: // com.example.finaltest.ui.viewmodel.FoodViewModel
          return (T) new FoodViewModel(viewModelCImpl.getMenuUseCase(), viewModelCImpl.searchFoodUseCase());

          case 3: // com.example.finaltest.ui.viewmodel.KitchenViewModel
          return (T) new KitchenViewModel(singletonCImpl.provideRealtimeRepositoryProvider.get());

          case 4: // com.example.finaltest.ui.auth.LoginViewModel
          return (T) new LoginViewModel(singletonCImpl.provideAuthRepositoryProvider.get());

          case 5: // com.example.finaltest.ui.viewmodel.MenuViewModel
          return (T) new MenuViewModel(viewModelCImpl.getMenuUseCase());

          case 6: // com.example.finaltest.ui.viewmodel.NotificationViewModel
          return (T) new NotificationViewModel(singletonCImpl.provideNotificationRepositoryProvider.get());

          case 7: // com.example.finaltest.ui.viewmodel.OrderViewModel
          return (T) new OrderViewModel(viewModelCImpl.createOrderUseCase(), viewModelCImpl.updateOrderStatusUseCase(), viewModelCImpl.getOrderHistoryUseCase(), viewModelCImpl.cancelOrderUseCase());

          case 8: // com.example.finaltest.ui.viewmodel.ProfileViewModel
          return (T) new ProfileViewModel(singletonCImpl.provideAuthRepositoryProvider.get());

          case 9: // com.example.finaltest.ui.reservation.ReservationViewModel
          return (T) new ReservationViewModel(singletonCImpl.provideReservationRepositoryProvider.get(), singletonCImpl.provideTableRepositoryProvider.get(), singletonCImpl.databaseSeederProvider.get());

          case 10: // com.example.finaltest.ui.viewmodel.StaffViewModel
          return (T) new StaffViewModel(singletonCImpl.provideFoodRepositoryProvider.get(), singletonCImpl.provideOrderRepositoryProvider.get(), singletonCImpl.provideTableRepositoryProvider.get(), singletonCImpl.provideReservationRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends RestaurantApplication_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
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

      @Override
      @SuppressWarnings("unchecked")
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

    ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends RestaurantApplication_HiltComponents.SingletonC {
    private final SingletonCImpl singletonCImpl = this;

    Provider<FirebaseFirestore> provideFirestoreProvider;

    Provider<FirebaseDatabase> provideFirebaseDatabaseProvider;

    Provider<OrderRepository> provideOrderRepositoryProvider;

    Provider<FirebaseTableRepository> provideTableRepositoryProvider;

    Provider<FoodRepository> provideFoodRepositoryProvider;

    Provider<FirebaseAuth> provideFirebaseAuthProvider;

    Provider<AuthRepository> provideAuthRepositoryProvider;

    Provider<DatabaseSeeder> databaseSeederProvider;

    Provider<AnalyticsRepository> provideAnalyticsRepositoryProvider;

    Provider<MenuRepository> provideMenuRepositoryProvider;

    Provider<RealtimeRepository> provideRealtimeRepositoryProvider;

    Provider<NotificationRepository> provideNotificationRepositoryProvider;

    Provider<FirebaseFunctions> provideFirebaseFunctionsProvider;

    Provider<VoucherRepository> provideVoucherRepositoryProvider;

    Provider<FirebaseReservationRepository> provideReservationRepositoryProvider;

    SingletonCImpl() {

      initialize();

    }

    @SuppressWarnings("unchecked")
    private void initialize() {
      this.provideFirestoreProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseFirestore>(singletonCImpl, 1));
      this.provideFirebaseDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseDatabase>(singletonCImpl, 2));
      this.provideOrderRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<OrderRepository>(singletonCImpl, 0));
      this.provideTableRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseTableRepository>(singletonCImpl, 3));
      this.provideFoodRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<FoodRepository>(singletonCImpl, 4));
      this.provideFirebaseAuthProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseAuth>(singletonCImpl, 6));
      this.provideAuthRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<AuthRepository>(singletonCImpl, 5));
      this.databaseSeederProvider = DoubleCheck.provider(new SwitchingProvider<DatabaseSeeder>(singletonCImpl, 7));
      this.provideAnalyticsRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<AnalyticsRepository>(singletonCImpl, 8));
      this.provideMenuRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<MenuRepository>(singletonCImpl, 9));
      this.provideRealtimeRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<RealtimeRepository>(singletonCImpl, 10));
      this.provideNotificationRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<NotificationRepository>(singletonCImpl, 11));
      this.provideFirebaseFunctionsProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseFunctions>(singletonCImpl, 13));
      this.provideVoucherRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<VoucherRepository>(singletonCImpl, 12));
      this.provideReservationRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<FirebaseReservationRepository>(singletonCImpl, 14));
    }

    @Override
    public void injectRestaurantApplication(RestaurantApplication restaurantApplication) {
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

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @Override
      @SuppressWarnings("unchecked")
      public T get() {
        switch (id) {
          case 0: // com.example.finaltest.data.repository.OrderRepository
          return (T) RepositoryModule_ProvideOrderRepositoryFactory.provideOrderRepository(singletonCImpl.provideFirestoreProvider.get(), singletonCImpl.provideFirebaseDatabaseProvider.get());

          case 1: // com.google.firebase.firestore.FirebaseFirestore
          return (T) AppModule_ProvideFirestoreFactory.provideFirestore();

          case 2: // com.google.firebase.database.FirebaseDatabase
          return (T) AppModule_ProvideFirebaseDatabaseFactory.provideFirebaseDatabase();

          case 3: // com.example.finaltest.data.repository.FirebaseTableRepository
          return (T) RepositoryModule_ProvideTableRepositoryFactory.provideTableRepository(singletonCImpl.provideFirestoreProvider.get());

          case 4: // com.example.finaltest.data.repository.FoodRepository
          return (T) RepositoryModule_ProvideFoodRepositoryFactory.provideFoodRepository(singletonCImpl.provideFirestoreProvider.get());

          case 5: // com.example.finaltest.data.repository.AuthRepository
          return (T) RepositoryModule_ProvideAuthRepositoryFactory.provideAuthRepository(singletonCImpl.provideFirebaseAuthProvider.get(), singletonCImpl.provideFirestoreProvider.get());

          case 6: // com.google.firebase.auth.FirebaseAuth
          return (T) AppModule_ProvideFirebaseAuthFactory.provideFirebaseAuth();

          case 7: // com.example.finaltest.data.service.DatabaseSeeder
          return (T) new DatabaseSeeder(singletonCImpl.provideFirestoreProvider.get());

          case 8: // com.example.finaltest.data.repository.AnalyticsRepository
          return (T) RepositoryModule_ProvideAnalyticsRepositoryFactory.provideAnalyticsRepository(singletonCImpl.provideFirestoreProvider.get());

          case 9: // com.example.finaltest.data.repository.MenuRepository
          return (T) RepositoryModule_ProvideMenuRepositoryFactory.provideMenuRepository(singletonCImpl.provideFirestoreProvider.get());

          case 10: // com.example.finaltest.data.repository.RealtimeRepository
          return (T) RepositoryModule_ProvideRealtimeRepositoryFactory.provideRealtimeRepository(singletonCImpl.provideFirebaseDatabaseProvider.get());

          case 11: // com.example.finaltest.data.repository.NotificationRepository
          return (T) RepositoryModule_ProvideNotificationRepositoryFactory.provideNotificationRepository(singletonCImpl.provideFirestoreProvider.get());

          case 12: // com.example.finaltest.data.repository.VoucherRepository
          return (T) RepositoryModule_ProvideVoucherRepositoryFactory.provideVoucherRepository(singletonCImpl.provideFirestoreProvider.get(), singletonCImpl.provideFirebaseFunctionsProvider.get());

          case 13: // com.google.firebase.functions.FirebaseFunctions
          return (T) AppModule_ProvideFirebaseFunctionsFactory.provideFirebaseFunctions();

          case 14: // com.example.finaltest.data.repository.FirebaseReservationRepository
          return (T) RepositoryModule_ProvideReservationRepositoryFactory.provideReservationRepository(singletonCImpl.provideFirestoreProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
