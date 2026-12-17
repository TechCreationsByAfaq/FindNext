package com.mapbox.common.module.cronet;

import B5.c;
import android.content.Context;
import com.google.android.gms.net.CronetProviderInstaller;
import com.google.android.gms.tasks.Task;
import com.mapbox.bindgen.Value;
import com.mapbox.common.FeatureTelemetryCounter;
import com.mapbox.common.MapboxCommonLogger;
import com.mapbox.common.MapboxSDKCommon;
import com.mapbox.common.SettingsServiceFactory;
import com.mapbox.common.SettingsServiceStorageType;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import o5.C1514n;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetProvider;

/* loaded from: classes.dex */
public final class LazyEngine {
    public static final Companion Companion = null;
    private final Context context;
    private CronetProvider cronetProvider;
    private volatile CronetEngine engine;
    private final Executor executor;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final boolean canInstallFromGooglePlay() {
            return LazyEngineKt.access$getCanInstallFromGooglePlay$p().getAndSet(false);
        }

        public final Task<Void> installCronetFromPlayServices(Context r22) {
            l.g(r22, "context");
            Task<Void> r23 = CronetProviderInstaller.installProvider(r22);
            l.f(r23, "installProvider(context)");
            return r23;
        }

        public final void onCronetAvailable(CronetProvider r32) {
            l.g(r32, "provider");
            String r33 = r32.getName();
            if (l.c(r33, CronetProvider.PROVIDER_NAME_APP_PACKAGED) == false) goto L6;
            String r34 = "Embedded";
        L11:
            FeatureTelemetryCounter.create("common/network/http3/Cronet" + r34 + "Available").increment();
            return;
        L6:
            if (LazyEngineKt.access$isPlayServicesCronetProviderInstallerAvailable$p() == true) goto L8;
        L10:
            r34 = "UnknownSource";
            goto L11
        L8:
            if (l.c(r33, "Google-Play-Services-Cronet-Provider") == false) goto L10;
            r34 = "PlayServices";
            goto L11
        }

        public final void onCronetNotAvailable() {
            FeatureTelemetryCounter.create("common/network/http3/CronetNotAvailable").increment();
            MapboxCommonLogger.INSTANCE.logW$common_release("HTTP", "HTTP/3 will not be available: Cannot find a valid Cronet provider. In order to\nenable HTTP/3 in the Mapbox SDKs, it's necessary that the application depends on\na valid Cronet provider. Valid providers include the Google Play Services\nprovider (from \"com.google.android.gms:play-services-cronet\"), in which case\nCronet will be used from Play Services, or you may choose to embed Cronet with\nyour application by depending on \"org.chromium.net:cronet-embedded\".");
        }

        private Companion() {
        }
    }

    /* renamed from: com.mapbox.common.module.cronet.LazyEngine$tryInstallFromGooglePlay$1, reason: invalid class name */
    public static final class AnonymousClass1 extends m implements c {
        final /* synthetic */ LazyEngine this$0;

        public AnonymousClass1(LazyEngine r12) {
            this.this$0 = r12;
            super(1);
        }

        @Override // B5.c
        public /* bridge */ /* synthetic */ Object invoke(Object r12) {
            invoke((Void) r12);
            return C1514n.f14137a;
        }

        public final void invoke(Void r22) {
            LazyEngine r23 = this.this$0;
            LazyEngine.access$setCronetProvider$p(r23, LazyEngineKt.findCronetProvider(LazyEngine.access$getContext$p(r23)));
        }
    }

    static {
        Companion = new Companion(null);
    }

    public LazyEngine(Executor r22) {
        l.g(r22, "executor");
        this.executor = r22;
        this.context = MapboxSDKCommon.INSTANCE.getContext();
        initializeProvider();
    }

    public static /* synthetic */ void a(c r02, Object r12) {
        tryInstallFromGooglePlay$lambda$1(r02, r12);
    }

    public static final /* synthetic */ Context access$getContext$p(LazyEngine r02) {
        return r02.context;
    }

    public static final /* synthetic */ void access$setCronetProvider$p(LazyEngine r02, CronetProvider r12) {
        r02.cronetProvider = r12;
    }

    public static /* synthetic */ void b(Exception r02) {
        tryInstallFromGooglePlay$lambda$2(r02);
    }

    private final CronetEngine configureEngine() {
        CronetProvider r02 = this.cronetProvider;     // Catch: Throwable -> L4
        l.d(r02);     // Catch: Throwable -> L4
        CronetEngine r03 = r02.createBuilder().enableBrotli(true).enableQuic(true).enableHttp2(true).addQuicHint("api.mapbox.com", 443, 443).addQuicHint("events.mapbox.com", 443, 443).addQuicHint("config.mapbox.com", 443, 443).enableHttpCache(0, 0).build();     // Catch: Throwable -> L4
        r03.addRequestFinishedListener(new CronetRequestFinishedListener(this.executor));     // Catch: Throwable -> L4
        handleCronetLogging(r03);     // Catch: Throwable -> L4
        Companion r12 = Companion;     // Catch: Throwable -> L4
        CronetProvider r22 = this.cronetProvider;     // Catch: Throwable -> L4
        l.d(r22);     // Catch: Throwable -> L4
        r12.onCronetAvailable(r22);     // Catch: Throwable -> L4
        return r03;
    L4:
        CopyOnWriteArraySet<String> r04 = LazyEngineKt.getDisabledProviders();
        CronetProvider r13 = this.cronetProvider;
        l.d(r13);
        r04.add(r13.getName());
        initializeProvider();
        if (this.cronetProvider != null) goto L11;
        return null;
    L11:
        return configureEngine();
    }

    private final void handleCronetLogging(CronetEngine r52) {
        if (l.c(SettingsServiceFactory.getInstance(SettingsServiceStorageType.NON_PERSISTENT).get("com.mapbox.common.http.engine.debug.log.enabled", new Value(false)).getValue(), new Value(true)) == false) goto L8;
        String r02 = MapboxSDKCommon.INSTANCE.getContext().getFilesDir().getAbsolutePath() + "/cronet-log-" + new SimpleDateFormat("yyyy-MM-dd-HH-mm-ss-SSS").format(new Date()) + ".json";
        if (r52 == null) goto L7;
        r52.startNetLogToFile(r02, false);
    L7:
        MapboxCommonLogger.INSTANCE.logW$common_release("HTTP", "Started writing cronet logs to " + r02);
        return;
    L8:
        if (r52 == null) goto L12;
        r52.stopNetLog();
        return;
    }

    private final void initializeProvider() {
        CronetProvider r02 = LazyEngineKt.findCronetProvider(this.context);
        this.cronetProvider = r02;
        if (r02 != null) goto L6;
        tryInstallFromGooglePlay();
        return;
    }

    private final void tryInstallFromGooglePlay() {
        Companion r02 = Companion;
        if (r02.canInstallFromGooglePlay() == false) goto L5;
        r02.installCronetFromPlayServices(this.context).addOnSuccessListener(new com.mapbox.common.location.a(new AnonymousClass1(this), 4)).addOnFailureListener(new a(0));
        return;
    L5:
        r02.onCronetNotAvailable();
    }

    private static final void tryInstallFromGooglePlay$lambda$1(c r12, Object r22) {
        l.g(r12, "$tmp0");
        r12.invoke(r22);
    }

    private static final void tryInstallFromGooglePlay$lambda$2(Exception r12) {
        l.g(r12, "it");
        Companion.onCronetNotAvailable();
    }

    public final CronetEngine getEngine() {
        if (this.cronetProvider != null) goto L7;
        return null;
    L7:
        if (this.engine != null) goto L20;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L10:
        if (this.engine != null) goto L15;
        this.engine = configureEngine();     // Catch: Throwable -> L13
    L15:
        monitor-exit(this);
    L20:
        return this.engine;
    }
}
