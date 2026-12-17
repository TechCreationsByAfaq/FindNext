package com.mapbox.common;

import android.content.res.AssetManager;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class SDKVersions {
    public static final Companion Companion = null;
    private static final String MAPBOX_IDENTIFIER = "mapbox";
    private static final String SDK_VERSIONS_FOLDER = "sdk_versions";

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public final List<String> getList() {
            ArrayList r02 = new ArrayList();
            AssetManager r12 = MapboxSDKCommon.INSTANCE.getContext().getAssets();
            String[] r32 = r12.list(SDKVersions.SDK_VERSIONS_FOLDER);
            if (r32 == null) goto L17;
            int r42 = r32.length;
            int r52 = 0;
        L5:
            if (r52 >= r42) goto L17;
            String r6 = r32[r52];
            l.f(r6, "filename");
            if (K5.f.l0(r6, SDKVersions.MAPBOX_IDENTIFIER, true) == false) goto L16;
            InputStream r7 = r12.open(SDKVersions.SDK_VERSIONS_FOLDER + File.separator + r6);
            l.f(r7, "assets.open(SDK_VERSIONS…ile.separator + filename)");
            BufferedReader r72 = new BufferedReader(new InputStreamReader(r7, K5.a.f3495a), 8192);
            r02.add(r72.readLine() + " (" + r6 + ')');     // Catch: Throwable -> L11
            u4.c.b(r72, null);
        L11:
            th = move-exception;
            throw th;     // Catch: Throwable -> L13
        L13:
            th = move-exception;
            u4.c.b(r72, th);
            throw th;
        L16:
            r52 = r52 + 1;
        L17:
            return r02;
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public SDKVersions() {
    }

    public static final List<String> getList() {
        return Companion.getList();
    }
}
