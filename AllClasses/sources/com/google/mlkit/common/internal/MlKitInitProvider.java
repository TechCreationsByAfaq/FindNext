package com.google.mlkit.common.internal;

import L3.c;
import Y3.g;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import c5.p0;
import com.google.android.gms.common.internal.I;
import com.google.android.gms.tasks.TaskExecutors;
import com.mapbox.common.module.cronet.a;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import k3.b;
import k3.e;
import k3.f;

/* loaded from: classes.dex */
public class MlKitInitProvider extends ContentProvider {
    public MlKitInitProvider() {
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(Context r32, ProviderInfo r42) {
        I.i("Incorrect provider authority in manifest. Most likely due to a missing applicationId variable in application's build.gradle.", !r42.authority.equals("com.google.mlkit.common.mlkitinitprovider"));
        super.attachInfo(r32, r42);
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri r12, String r22, String[] r32) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri r12) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri r12, ContentValues r22) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context r02 = getContext();
        if (r02 != null) goto L6;
        Log.i("MlKitInitProvider", "No context available. Manually call MlKit.initialize(), otherwise ML Kit will not be functional.");
        return false;
    L6:
        Object r22 = g.f7500b;
        monitor-enter(r22);
    L18:
        th = move-exception;
        throw th;
    L9:
        if (g.f7501c != null) goto L11;
        boolean r32 = true;
    L12:
        I.i("MlKitContext is already initialized", r32);     // Catch: Throwable -> L18
        g r33 = new g();     // Catch: Throwable -> L18
        g.f7501c = r33;     // Catch: Throwable -> L18
        Context r52 = r02.getApplicationContext();     // Catch: Throwable -> L18
        if (r52 == null) goto L15;
        r02 = r52;
    L15:
        ArrayList r53 = new p0(16, r02, new c(MlKitComponentDiscoveryService.class, 23)).e();     // Catch: Throwable -> L18
        Executor r6 = TaskExecutors.MAIN_THREAD;     // Catch: Throwable -> L18
        ArrayList r7 = new ArrayList();     // Catch: Throwable -> L18
        ArrayList r8 = new ArrayList();     // Catch: Throwable -> L18
        a r9 = e.f12927k;     // Catch: Throwable -> L18
        r7.addAll(r53);     // Catch: Throwable -> L18
        r8.add(b.b(r02, Context.class, new Class[0]));     // Catch: Throwable -> L18
        r8.add(b.b(r33, g.class, new Class[0]));     // Catch: Throwable -> L18
        f r03 = new f(r6, r7, r8, r9);     // Catch: Throwable -> L18
        r33.f7502a = r03;     // Catch: Throwable -> L18
        r03.c(true);     // Catch: Throwable -> L18
        monitor-exit(r22);     // Catch: Throwable -> L18
        return false;
    L11:
        r32 = false;
        goto L12
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri r12, String[] r22, String r32, String[] r42, String r52) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri r12, ContentValues r22, String r32, String[] r42) {
        return 0;
    }
}
