package androidx.startup;

import I0.f;
import W1.a;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Trace;

/* loaded from: classes.dex */
public class InitializationProvider extends ContentProvider {
    public InitializationProvider() {
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri r12, String r22, String[] r32) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri r22) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri r12, ContentValues r22) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context r02 = getContext();
        if (r02 == null) goto L19;
        if (r02.getApplicationContext() == null) goto L16;
        a r03 = a.c(r02);
        Context r12 = r03.f7177c;
        Trace.beginSection("Startup");     // Catch: Throwable -> L9 PackageManager.NameNotFoundException -> L11
        ComponentName r22 = new ComponentName(r12.getPackageName(), InitializationProvider.class.getName());     // Catch: Throwable -> L9 PackageManager.NameNotFoundException -> L11
        r03.a(r12.getPackageManager().getProviderInfo(r22, 128).metaData);     // Catch: Throwable -> L9 PackageManager.NameNotFoundException -> L11
        Trace.endSection();
        return true;
    L9:
        th = move-exception;
        Trace.endSection();
        throw th;
    L11:
        e = move-exception;
        throw new f(e);     // Catch: Throwable -> L9
    L16:
        return true;
    L19:
        throw new f("Context cannot be null");
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri r12, String[] r22, String r32, String[] r42, String r52) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final int update(Uri r12, ContentValues r22, String r32, String[] r42) {
        throw new IllegalStateException("Not allowed.");
    }
}
