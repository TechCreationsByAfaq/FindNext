package com.mapbox.common.module;

import B3.C0091p;
import B3.C0098x;
import K5.m;
import android.content.Context;
import android.content.res.Resources;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.GetLifecycleStateCallback;
import com.mapbox.common.HttpRequestError;
import com.mapbox.common.HttpRequestErrorType;
import com.mapbox.common.LifecycleMonitorFactory;
import com.mapbox.common.LifecycleMonitorInterface;
import com.mapbox.common.LifecycleMonitoringState;
import com.mapbox.common.LifecycleObserver;
import com.mapbox.common.LifecycleState;
import com.mapbox.common.MapboxSDKCommon;
import com.mapbox.common.NetworkRestriction;
import com.mapbox.common.NetworkStatus;
import com.mapbox.common.OfflineSwitch;
import com.mapbox.common.OfflineSwitchObserver;
import com.mapbox.common.ReachabilityChanged;
import com.mapbox.common.ReachabilityFactory;
import com.mapbox.common.ReachabilityInterface;
import com.mapbox.common.ResultCallback;
import com.mapbox.common.http_backend.Request;
import com.mapbox.common.http_backend.RequestObserver;
import com.mapbox.common.http_backend.Service;
import com.mapbox.common.module.RequestDetail;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MapboxHttpClient implements Service {
    private final AtomicBoolean allowBackgroundRequests;
    private final Context context;
    private final HttpClientDetail detail;
    private final ConcurrentHashMap<Long, RequestDetail> foregroundRequests;
    private final GetLifecycleStateCallback getLifeCycleStateCallback;
    private LifecycleMonitorInterface lifecycleMonitor;
    private LifecycleObserver lifecycleObserver;
    private LifecycleState lifecycleState;
    private NetworkStatus networkStatus;
    private final AtomicBoolean offline;
    private final OfflineSwitchObserver offlineObserver;
    private final AtomicBoolean pauseRequestsOnDemand;
    private final ConcurrentHashMap<Long, RequestDetail> pendingCalls;
    private final ReachabilityInterface reachability;
    private final ReachabilityChanged reachabilityChanged;

    public final class HttpServiceLifecycleObserver implements LifecycleObserver {
        final /* synthetic */ MapboxHttpClient this$0;

        public HttpServiceLifecycleObserver(MapboxHttpClient r12) {
            this.this$0 = r12;
        }

        @Override // com.mapbox.common.LifecycleObserver
        public void onLifecycleStateChanged(LifecycleState r32) {
            l.g(r32, "state");
            if (MapboxHttpClient.access$getLifecycleState$p(this.this$0) != LifecycleState.FOREGROUND) goto L5;
        L8:
            boolean r02 = true;
        L9:
            MapboxHttpClient.access$setLifecycleState$p(this.this$0, r32);
            if (MapboxHttpClient.access$getForegroundRequests$p(this.this$0).isEmpty() == true) goto L16;
            if (r02 == false) goto L13;
            return;
        L13:
            if (MapboxHttpClient.access$canSendForegroundRequest(this.this$0) == false) goto L18;
            MapboxHttpClient.access$processForegroundQueue(this.this$0);
            return;
        L18:
            return;
        L16:
            return;
        L5:
            if (MapboxHttpClient.access$getLifecycleState$p(this.this$0) == LifecycleState.MOVING_FOREGROUND) goto L8;
            r02 = false;
            goto L9
        }

        @Override // com.mapbox.common.LifecycleObserver
        public void onMonitoringStateChanged(LifecycleMonitoringState r22, String r32) {
            l.g(r22, "state");
            if (r32 == null) goto L5;
        L6:
            MapboxHttpClient.access$setLifecycleState$p(this.this$0, LifecycleState.UNKNOWN);
            return;
        L5:
            if (r22 == LifecycleMonitoringState.STOPPED) goto L6;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
            int[] r02 = new int[NetworkRestriction.values().length];
            r02[NetworkRestriction.NONE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L11:
            r02[NetworkRestriction.DISALLOW_EXPENSIVE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L15:
            r02[NetworkRestriction.DISALLOW_ALL.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L6:
            $EnumSwitchMapping$0 = r02;
        }
    }

    public MapboxHttpClient(HttpClientDetail r7) {
        l.g(r7, "detail");
        this.detail = r7;
        Context r72 = MapboxSDKCommon.INSTANCE.getContext();
        this.context = r72;
        ReachabilityInterface r02 = ReachabilityFactory.reachability("");
        l.f(r02, "reachability(\"\")");
        this.reachability = r02;
        NetworkStatus r12 = r02.currentNetworkStatus();
        l.f(r12, "reachability.currentNetworkStatus()");
        this.networkStatus = r12;
        this.offline = new AtomicBoolean(false);
        C0091p r13 = new C0091p(this, 11);
        this.offlineObserver = r13;
        ReachabilityChanged r32 = new a(this);
        this.reachabilityChanged = r32;
        this.foregroundRequests = new ConcurrentHashMap();
        AtomicBoolean r42 = new AtomicBoolean(true);
        this.allowBackgroundRequests = r42;
        AtomicBoolean r52 = new AtomicBoolean(false);
        this.pauseRequestsOnDemand = r52;
        this.lifecycleState = LifecycleState.UNKNOWN;
        this.pendingCalls = new ConcurrentHashMap();
        OfflineSwitch.getInstance().registerObserver(r13);
        r02.addListener(r32);
        String r03 = r72.getPackageName();
        Resources r73 = r72.getResources();
        if (r73 == null) goto L11;
        int r14 = r73.getIdentifier("com.mapbox.common.http.allow_background_requests", "bool", r03);
        if (r14 == 0) goto L7;
        r42.set(r73.getBoolean(r14));
    L7:
        int r04 = r73.getIdentifier("com.mapbox.common.http.pause_requests_on_demand", "bool", r03);
        if (r04 == 0) goto L11;
        r52.set(r73.getBoolean(r04));
    L11:
        if (r42.get() == true) goto L13;
    L14:
        disableBackgroundRequests();
    L15:
        this.getLifeCycleStateCallback = new b(this);
        return;
    L13:
        if (r52.get() == false) goto L15;
        goto L14
    }

    public static /* synthetic */ void a(MapboxHttpClient r02, boolean r12) {
        offlineObserver$lambda$1(r02, r12);
    }

    public static final /* synthetic */ boolean access$canSendForegroundRequest(MapboxHttpClient r02) {
        return r02.canSendForegroundRequest();
    }

    public static final /* synthetic */ ConcurrentHashMap access$getForegroundRequests$p(MapboxHttpClient r02) {
        return r02.foregroundRequests;
    }

    public static final /* synthetic */ LifecycleState access$getLifecycleState$p(MapboxHttpClient r02) {
        return r02.lifecycleState;
    }

    public static final /* synthetic */ void access$processForegroundQueue(MapboxHttpClient r02) {
        r02.processForegroundQueue();
    }

    public static final /* synthetic */ RequestDetail access$removeCall(MapboxHttpClient r02, long r12) {
        return r02.removeCall(r12);
    }

    public static final /* synthetic */ void access$setLifecycleState$p(MapboxHttpClient r02, LifecycleState r12) {
        r02.lifecycleState = r12;
    }

    private final boolean allowAlways(String r42) {
        Iterator r02 = MapboxHttpClientKt.access$getALLOW_FROM_BACKGROUND_LIST$p().iterator();
    L4:
        if (r02.hasNext() == false) goto L9;
        if (m.i0(r42, (String) r02.next(), false) == false) goto L4;
        return true;
    L9:
        return false;
    }

    public static /* synthetic */ void b(MapboxHttpClient r02, NetworkStatus r12) {
        reachabilityChanged$lambda$2(r02, r12);
    }

    public static /* synthetic */ void c(RequestObserver r02, long r12, Exception r32) {
        request$lambda$6(r02, r12, r32);
    }

    private final boolean canSendForegroundRequest() {
        LifecycleState r02 = this.lifecycleState;
        if (r02 != LifecycleState.FOREGROUND) goto L5;
    L10:
        return true;
    L5:
        if (r02 == LifecycleState.MOVING_FOREGROUND) goto L10;
        if (r02 == LifecycleState.UNKNOWN) goto L10;
        return false;
    }

    private final HttpRequestError checkRequestRestrictions(Request r32) {
        if (this.offline.get() == true) goto L5;
        NetworkRestriction r33 = r32.getNetworkRestriction();
        int r34 = WhenMappings.$EnumSwitchMapping$0[r33.ordinal()];
        if (r34 == 2) goto L14;
        if (r34 == 3) goto L12;
        return null;
    L12:
        return new HttpRequestError(HttpRequestErrorType.CONNECTION_ERROR, "Not allowed");
    L14:
        if (this.networkStatus == NetworkStatus.REACHABLE_VIA_WWAN) goto L16;
        return null;
    L16:
        return new HttpRequestError(HttpRequestErrorType.CONNECTION_ERROR, "No connection satisfies network restriction");
    L5:
        return new HttpRequestError(HttpRequestErrorType.CONNECTION_ERROR, "Not connected");
    }

    public static /* synthetic */ void d(MapboxHttpClient r02, Expected r12) {
        getLifeCycleStateCallback$lambda$4(r02, r12);
    }

    public static /* synthetic */ void e(RequestObserver r02, long r12, HttpRequestError r32) {
        request$lambda$5(r02, r12, r32);
    }

    public static /* synthetic */ LifecycleState f(String r02) {
        return getLifeCycleStateCallback$lambda$4$lambda$3(r02);
    }

    private static final void getLifeCycleStateCallback$lambda$4(MapboxHttpClient r22, Expected r32) {
        l.g(r22, "this$0");
        l.g(r32, "it");
        Object r33 = r32.getValueOrElse(new C0098x(29));
        l.f(r33, "it.getValueOrElse { LifecycleState.UNKNOWN }");
        r22.lifecycleState = (LifecycleState) r33;
    }

    private static final LifecycleState getLifeCycleStateCallback$lambda$4$lambda$3(String r12) {
        l.g(r12, "it");
        return LifecycleState.UNKNOWN;
    }

    private final boolean needToPauseRequest(Request r52) {
        if (canSendForegroundRequest() == false) goto L6;
        return false;
    L6:
        if ((r52.getFlags() & 2) == 0) goto L8;
        boolean r02 = true;
    L10:
        if (this.pauseRequestsOnDemand.get() == false) goto L14;
        if (r02 == false) goto L14;
        return true;
    L14:
        if (this.allowBackgroundRequests.get() == false) goto L16;
        return false;
    L16:
        l.f(r52.getUrl(), "request.url");
        return !allowAlways(r5);
    L8:
        r02 = false;
        goto L10
    }

    private static final void offlineObserver$lambda$1(MapboxHttpClient r32, boolean r42) {
        l.g(r32, "this$0");
        r32.offline.set(!r42);
        if (r42 == true) goto L8;
        Iterator<Map.Entry<Long, RequestDetail>> r33 = r32.pendingCalls.entrySet().iterator();
    L6:
        if (r33.hasNext() == false) goto L10;
        r33.next().getValue().cancel(new HttpRequestError(HttpRequestErrorType.CONNECTION_ERROR, "Connection lost"));
        goto L6
    L10:
        return;
    }

    private final void processForegroundQueue() {
    L3:
        if (this.foregroundRequests.isEmpty() == true) goto L8;
        if (canSendForegroundRequest() == false) goto L6;
        Map.Entry<Long, RequestDetail> r02 = this.foregroundRequests.entrySet().iterator().next();
        l.f(r02, "next()");
        Long r12 = r02.getKey();
        r02.getValue().start();
        this.foregroundRequests.remove(r12);
        goto L3
    L6:
        return;
    }

    private static final void reachabilityChanged$lambda$2(MapboxHttpClient r12, NetworkStatus r22) {
        l.g(r12, "this$0");
        l.g(r22, "status");
        r12.networkStatus = r22;
    }

    private final RequestDetail removeCall(long r32) {
        this.foregroundRequests.remove(Long.valueOf(r32));
        return this.pendingCalls.remove(Long.valueOf(r32));
    }

    private static final void request$lambda$5(RequestObserver r12, long r22, HttpRequestError r42) {
        l.g(r12, "$observer");
        r12.onFailed(r22, r42);
    }

    private static final void request$lambda$6(RequestObserver r22, long r32, Exception r52) {
        l.g(r22, "$observer");
        l.g(r52, "$exception");
        r22.onFailed(r32, new HttpRequestError(HttpRequestErrorType.OTHER_ERROR, String.valueOf(r52.getMessage())));
    }

    @Override // com.mapbox.common.http_backend.Service
    public void cancelRequest(long r22, ResultCallback r42) {
        l.g(r42, "callback");
        RequestDetail r23 = removeCall(r22);
        if (r23 == null) goto L5;
        RequestDetail.DefaultImpls.cancel$default(r23, null, 1, null);
        r42.run(true);
        return;
    L5:
        r42.run(false);
    }

    public final void disableBackgroundRequests() {
        this.allowBackgroundRequests.set(false);
        if (this.lifecycleMonitor != null) goto L5;
    L6:
        this.lifecycleMonitor = LifecycleMonitorFactory.getOrCreate();
        this.lifecycleObserver = new HttpServiceLifecycleObserver(this);
        LifecycleMonitorInterface r02 = this.lifecycleMonitor;
        l.d(r02);
        LifecycleObserver r12 = this.lifecycleObserver;
        l.d(r12);
        r02.registerObserver(r12);
        LifecycleMonitorInterface r03 = this.lifecycleMonitor;
        l.d(r03);
        r03.getLifecycleState(this.getLifeCycleStateCallback);
        return;
    L5:
        if (this.lifecycleObserver == null) goto L6;
    }

    public final void disablePauseRequestsOnDemand() {
        this.pauseRequestsOnDemand.set(false);
    }

    public final void enableBackgroundRequests() {
        this.allowBackgroundRequests.set(true);
    }

    public final void enablePauseRequestsOnDemand() {
        this.pauseRequestsOnDemand.set(true);
        if (this.lifecycleMonitor != null) goto L5;
    L6:
        this.lifecycleMonitor = LifecycleMonitorFactory.getOrCreate();
        this.lifecycleObserver = new HttpServiceLifecycleObserver(this);
        LifecycleMonitorInterface r02 = this.lifecycleMonitor;
        l.d(r02);
        LifecycleObserver r12 = this.lifecycleObserver;
        l.d(r12);
        r02.registerObserver(r12);
        LifecycleMonitorInterface r03 = this.lifecycleMonitor;
        l.d(r03);
        r03.getLifecycleState(this.getLifeCycleStateCallback);
        return;
    L5:
        if (this.lifecycleObserver == null) goto L6;
    }

    public final int getForegroundQueueSize() {
        return this.foregroundRequests.size();
    }

    @Override // com.mapbox.common.http_backend.Service
    public long request(Request r10, final RequestObserver r11) {
        l.g(r10, "request");
        l.g(r11, "observer");
        final long r7 = NetworkIdGenerator.INSTANCE.newId();
        final HttpRequestError r52 = checkRequestRestrictions(r10);
        if (r52 == null) goto L16;
        final int r6 = 0;
        this.detail.executor().execute(new c(r11, r7, r52, r6));
        return r7;
    L16:
        RequestDetail r02 = this.detail.buildRequest(r10, r7, r11, new MapboxHttpClient$request$requestWrapper$1(this));     // Catch: Exception -> L9
        Long r12 = Long.valueOf(r7);     // Catch: Exception -> L9
        this.pendingCalls.put(r12, r02);     // Catch: Exception -> L9
        if (needToPauseRequest(r10) == false) goto L11;
        Long r102 = Long.valueOf(r7);     // Catch: Exception -> L9
        this.foregroundRequests.put(r102, r02);     // Catch: Exception -> L9
    L15:
    L14:
        return r7;
    L11:
        r02.start();     // Catch: Exception -> L9
    L9:
        e = move-exception;
        final int r62 = 1;
        this.detail.executor().execute(new c(r11, r7, e, r62));
        goto L14
    }

    @Override // com.mapbox.common.http_backend.Service
    public void setMaxRequestsPerHost(byte r22) {
        this.detail.setMaxRequestsPerHost(r22);
    }

    @Override // com.mapbox.common.http_backend.Service
    public boolean supportsKeepCompression() {
        return this.detail.supportsKeepCompression();
    }
}
