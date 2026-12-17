package com.mapbox.common;

import K5.m;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.system.Os;
import com.mapbox.common.core.module.CommonSingletonModuleProvider;
import com.mapbox.maps.MapboxConstants;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import p5.C1553s;

/* loaded from: classes.dex */
public final class CoreInitializer implements W1.b {
    public static final Companion Companion = null;
    private static final String SQLITE_TMPDIR_VAR_NAME = "SQLITE_TMPDIR";

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        private final boolean isEmulator() {
            String r02 = Build.BRAND;
            l.f(r02, "BRAND");
            if (m.i0(r02, "generic", false) == false) goto L6;
            String r03 = Build.DEVICE;
            l.f(r03, "DEVICE");
            if (m.i0(r03, "generic", false) == false) goto L6;
        L36:
            return true;
        L6:
            String r04 = Build.FINGERPRINT;
            l.f(r04, "FINGERPRINT");
            if (m.i0(r04, "generic", false) == true) goto L36;
            if (m.i0(r04, "unknown", false) == true) goto L36;
            String r05 = Build.HARDWARE;
            l.f(r05, "HARDWARE");
            if (K5.f.l0(r05, "goldfish", false) == true) goto L36;
            if (K5.f.l0(r05, "ranchu", false) == true) goto L36;
            String r06 = Build.MODEL;
            l.f(r06, "MODEL");
            if (K5.f.l0(r06, "google_sdk", false) == true) goto L36;
            if (K5.f.l0(r06, "Emulator", false) == true) goto L36;
            if (K5.f.l0(r06, "Android SDK built for x86", false) == true) goto L36;
            String r07 = Build.MANUFACTURER;
            l.f(r07, "MANUFACTURER");
            if (K5.f.l0(r07, "Genymotion", false) == true) goto L36;
            String r08 = Build.PRODUCT;
            l.f(r08, "PRODUCT");
            if (K5.f.l0(r08, "sdk_google", false) == true) goto L36;
            if (K5.f.l0(r08, "google_sdk", false) == true) goto L36;
            if (K5.f.l0(r08, "sdk", false) == true) goto L36;
            if (K5.f.l0(r08, "sdk_x86", false) == true) goto L36;
            if (K5.f.l0(r08, "vbox86p", false) == true) goto L36;
            if (K5.f.l0(r08, "emulator", false) == true) goto L36;
            if (K5.f.l0(r08, "simulator", false) == true) goto L36;
            return false;
        }

        public final SystemInformation createSystemInformation() {
            Context r02 = MapboxSDKCommon.INSTANCE.getContext();
            PackageManager r12 = r02.getPackageManager();
            if (r12 == null) goto L11;
            PackageInfo r52 = r12.getPackageInfo(r02.getPackageName(), 0);
            if (r52 == null) goto L11;
            String r13 = r12.getApplicationLabel(r52.applicationInfo).toString();
            String r6 = r52.versionName;
            if (r6 != null) goto L10;
            r6 = "";
        L10:
            String r11 = r13;
            String r14 = String.valueOf(r52.versionCode);
            String r132 = r6;
        L12:
            ApplicationInfo r15 = r02.getApplicationInfo();
            String r53 = null;
            if (r15 == null) goto L15;
            String r16 = r15.packageName;
        L16:
            if (r16 != null) goto L18;
            String r122 = "unknown";
        L19:
            String r17 = Build.DEVICE;
            if (r17 != null) goto L22;
            String r152 = "";
        L23:
            String[] r18 = Build.SUPPORTED_ABIS;
            l.f(r18, "SUPPORTED_ABIS");
            if (r18.length != 0) goto L26;
            String r19 = null;
        L27:
            if (r19 != null) goto L29;
            String r162 = "";
        L30:
            String r110 = Build.MODEL;
            if (r110 != null) goto L33;
        L36:
            String r172 = "";
        L37:
            File r111 = r02.getFilesDir();
            if (r111 == null) goto L40;
            String r112 = r111.getAbsolutePath();
        L41:
            if (r112 != null) goto L43;
            String r182 = "";
        L44:
            File r03 = r02.getCacheDir();
            if (r03 == null) goto L47;
            r53 = r03.getAbsolutePath();
        L47:
            if (r53 != null) goto L49;
            String r20 = "";
        L51:
            return new SystemInformation(Platform.ANDROID, "Android", Build.VERSION.RELEASE.toString(), r11, r122, r132, r14, r152, r162, r172, r182, !isEmulator(), r20);
        L49:
            r20 = r53;
            goto L51
        L43:
            r182 = r112;
            goto L44
        L40:
            r112 = null;
            goto L41
        L33:
            if (K5.f.t0(r110) == true) goto L36;
            r172 = r110;
            goto L37
        L29:
            r162 = r19;
            goto L30
        L26:
            r19 = r18[0];
            goto L27
        L22:
            r152 = r17;
            goto L23
        L18:
            r122 = r16;
            goto L19
        L15:
            r16 = null;
        L11:
            r11 = "unknown";
            r132 = r11;
            r14 = r132;
            goto L12
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public CoreInitializer() {
    }

    public static final SystemInformation createSystemInformation() {
        return Companion.createSystemInformation();
    }

    private final void setupSqlite(Context r32) {
        String r12 = Os.getenv(SQLITE_TMPDIR_VAR_NAME);
        if (r12 != null) goto L5;
    L6:
        Os.setenv(SQLITE_TMPDIR_VAR_NAME, r32.getCacheDir().getAbsolutePath(), true);
        return;
    L5:
        if (K5.f.t0(r12) == true) goto L6;
    }

    @Override // W1.b
    public /* bridge */ /* synthetic */ Object create(Context r12) {
        return create(r12);
    }

    @Override // W1.b
    public List<Class<? extends W1.b>> dependencies() {
        return C1553s.f14914a;
    }

    @Override // W1.b
    public MapboxSDKCommon create(Context r32) {
        l.g(r32, "context");
        setupSqlite(r32);
        MapboxSDKCommon r33 = MapboxSDKCommon.INSTANCE.invoke(r32);
        CommonSingletonModuleProvider.INSTANCE.getLoaderInstance().load(MapboxConstants.CORE_SHARED_LIBRARY_NAME);
        Log.info("Using Mapbox Common SDK v" + Version.getCommonSDKVersionString() + '(' + Version.getCommonSDKRevisionString() + ')', "common");
        String r02 = MapboxOptions.getAccessToken();
        if (K5.f.t0(r02) == false) goto L5;
        Log.info("Telemetry service not started, missing token", "telemetry");
    L6:
        return r33;
    L5:
        MapboxOptions.setAccessToken(r02);
        goto L6
    }
}
