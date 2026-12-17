package com.mapbox.maps.module.telemetry;

import B5.e;
import K2.h;
import L5.AbstractC0321z;
import L5.C;
import L5.D;
import L5.F;
import L5.P;
import S5.d;
import android.content.Context;
import android.os.Bundle;
import com.google.gson.Gson;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.common.Event;
import com.mapbox.common.EventPriority;
import com.mapbox.common.EventsServerOptions;
import com.mapbox.common.EventsService;
import com.mapbox.common.EventsServiceInterface;
import com.mapbox.common.SdkInformation;
import com.mapbox.common.TelemetryCollectionState;
import com.mapbox.common.TelemetryService;
import com.mapbox.common.TelemetryUtils;
import com.mapbox.common.TurnstileEvent;
import com.mapbox.common.UserSKUIdentifier;
import com.mapbox.common.module.cronet.a;
import com.mapbox.maps.MapboxLogger;
import com.mapbox.maps.module.MapTelemetry;
import java.util.UUID;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import o5.C1514n;
import s5.InterfaceC1690d;
import s5.InterfaceC1696j;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import u5.InterfaceC1785e;

/* loaded from: classes.dex */
public final class MapTelemetryImpl implements MapTelemetry {
    private static final Companion Companion = null;

    @Deprecated
    private static final String TAG = "MapTelemetryImpl";
    private final Context appContext;
    private final D bgScope;
    private final EventsServiceInterface eventsService;
    private final EventsServerOptions eventsServiceOptions;
    private final TelemetryService telemetryService;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private Companion() {
        }
    }

    @InterfaceC1785e(c = "com.mapbox.maps.module.telemetry.MapTelemetryImpl$sendMapLoadEvent$1", f = "MapTelemetryImpl.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.mapbox.maps.module.telemetry.MapTelemetryImpl$sendMapLoadEvent$1, reason: invalid class name */
    public static final class AnonymousClass1 extends AbstractC1789i implements e {
        int label;
        final /* synthetic */ MapTelemetryImpl this$0;

        public AnonymousClass1(MapTelemetryImpl r12, InterfaceC1690d r22) {
            this.this$0 = r12;
            super(2, r22);
        }

        @Override // u5.AbstractC1781a
        public final InterfaceC1690d create(Object r22, InterfaceC1690d r32) {
            return new AnonymousClass1(this.this$0, r32);
        }

        public final Object invoke(D r12, InterfaceC1690d r22) {
            return ((AnonymousClass1) create(r12, r22)).invokeSuspend(C1514n.f14137a);
        }

        @Override // u5.AbstractC1781a
        public final Object invokeSuspend(Object r32) {
            EnumC1740a r02 = EnumC1740a.f15587a;
            if (this.label != 0) goto L12;
            h.R(r32);
            MapLoadEvent r33 = MapEventFactory.INSTANCE.buildMapLoadEvent(new PhoneState(MapTelemetryImpl.access$getAppContext$p(this.this$0)));     // Catch: Throwable -> L7
            MapTelemetryImpl r03 = this.this$0;     // Catch: Throwable -> L7
            String r34 = new Gson().toJson(r33);     // Catch: Throwable -> L7
            l.f(r34, "Gson().toJson(mapLoadEvent)");     // Catch: Throwable -> L7
            MapTelemetryImpl.access$sendEvent(r03, r34);     // Catch: Throwable -> L7
        L10:
            return C1514n.f14137a;
        L7:
            th = move-exception;
            MapboxLogger.logW(MapTelemetryImpl.TAG, "sendMapLoadEvent error: " + th);
            goto L10
        L12:
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // B5.e
        public /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
            return invoke((D) r12, (InterfaceC1690d) r22);
        }
    }

    static {
        Companion = new Companion(null);
    }

    public MapTelemetryImpl(Context r52) {
        l.g(r52, "appContext");
        this.appContext = r52;
        EventsServerOptions r53 = new EventsServerOptions(new SdkInformation(com.mapbox.maps.base.BuildConfig.MAPBOX_SDK_IDENTIFIER, com.mapbox.maps.base.BuildConfig.MAPBOX_SDK_VERSION, null), null);
        this.eventsServiceOptions = r53;
        EventsService r54 = EventsService.getOrCreate(r53);
        l.f(r54, "getOrCreate(eventsServiceOptions)");
        this.eventsService = r54;
        TelemetryService r55 = TelemetryService.getOrCreate();
        l.f(r55, "getOrCreate()");
        this.telemetryService = r55;
        InterfaceC1696j r56 = new C(TAG).plus(F.c());
        S5.e r02 = P.f3565a;
        this.bgScope = F.b(r56.plus(d.f6792a));
    }

    public static /* synthetic */ void a(Expected r02) {
        sendEvent$lambda$2(r02);
    }

    public static final /* synthetic */ Context access$getAppContext$p(MapTelemetryImpl r02) {
        return r02.appContext;
    }

    public static final /* synthetic */ void access$sendEvent(MapTelemetryImpl r02, String r12) {
        r02.sendEvent(r12);
    }

    public static /* synthetic */ void b(Expected r02) {
        onAppUserTurnstileEvent$lambda$0(r02);
    }

    public static /* synthetic */ void c(Expected r02) {
        enableTelemetryCollection$lambda$3(r02);
    }

    private final void enableTelemetryCollection(boolean r32) {
        TelemetryUtils.setEventsCollectionState(r32, new a(27));
    }

    private static final void enableTelemetryCollection$lambda$3(Expected r22) {
        l.g(r22, "response");
        if (r22.isError() == false) goto L6;
        MapboxLogger.logE(TAG, "setEventsCollectionState error: " + r22.getError());
        return;
    }

    private static final void onAppUserTurnstileEvent$lambda$0(Expected r22) {
        l.g(r22, "response");
        if (r22.isError() == false) goto L6;
        MapboxLogger.logE(TAG, "sendTurnstileEvent error: " + r22.getError());
        return;
    }

    private final void sendEvent(String r42) {
        Expected<String, Value> r43 = Value.fromJson(r42);
        l.f(r43, "fromJson(event)");
        Value r44 = r43.getValue();
        Event r02 = null;
        if (r44 == null) goto L5;
        r02 = new Event(EventPriority.QUEUED, r44, null);
    L5:
        if (r02 == null) goto L8;
        this.eventsService.sendEvent(r02, new a(26));
        return;
    }

    private static final void sendEvent$lambda$2(Expected r22) {
        l.g(r22, "response");
        if (r22.isError() == false) goto L6;
        MapboxLogger.logE(TAG, "sendEvent error: " + r22.getError());
        return;
    }

    private final void sendMapLoadEvent() {
        F.x(this.bgScope, null, new AnonymousClass1(this, null), 3);
    }

    private final boolean shouldSendEvents() {
        if (TelemetryUtils.getClientServerEventsCollectionState() == TelemetryCollectionState.TURNSTILE_EVENTS_ONLY) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.mapbox.maps.module.MapTelemetry
    public void disableTelemetrySession() {
        enableTelemetryCollection(false);
    }

    @Override // com.mapbox.maps.module.MapTelemetry
    public final /* synthetic */ boolean getUserTelemetryRequestState() {
        return B4.a.a(this);
    }

    @Override // com.mapbox.maps.module.MapTelemetry
    public void onAppUserTurnstileEvent() {
        this.eventsService.sendTurnstileEvent(new TurnstileEvent(UserSKUIdentifier.MAPS_MAUS), new a(25));
        if (shouldSendEvents() == false) goto L6;
        sendMapLoadEvent();
        return;
    }

    @Override // com.mapbox.maps.module.MapTelemetry
    public void onPerformanceEvent(Bundle r52) {
        if (shouldSendEvents() == false) goto L9;
        MapEventFactory r02 = MapEventFactory.INSTANCE;
        PhoneState r12 = new PhoneState(this.appContext);
        String r22 = UUID.randomUUID().toString();
        l.f(r22, "randomUUID().toString()");
        if (r52 != null) goto L7;
        r52 = new Bundle();
    L7:
        PerformanceEvent r53 = r02.buildPerformanceEvent(r12, r22, r52);
        String r54 = new Gson().toJson(r53);
        l.f(r54, "Gson().toJson(performanceEvent)");
        sendEvent(r54);
        return;
    }

    @Override // com.mapbox.maps.module.MapTelemetry
    public void setUserTelemetryRequestState(boolean r12) {
        enableTelemetryCollection(r12);
    }

    public MapTelemetryImpl(Context r22, EventsServiceInterface r32, TelemetryService r42, EventsServerOptions r52, AbstractC0321z r6) {
        l.g(r22, "appContext");
        l.g(r32, "eventsService");
        l.g(r42, "telemetryService");
        l.g(r52, "eventsServerOptions");
        l.g(r6, "defaultCoroutineDispatcher");
        this.appContext = r22;
        this.eventsService = r32;
        this.telemetryService = r42;
        this.eventsServiceOptions = r52;
        this.bgScope = F.b(new C(TAG).plus(F.c()).plus(r6));
    }
}
