package com.google.firebase.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Log;
import c3.C0789a;
import c3.C0794f;
import com.google.android.gms.common.internal.I;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public class FirebaseInitProvider extends ContentProvider {

    /* renamed from: a, reason: collision with root package name */
    public static final C0789a f10689a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f10690b = null;

    static {
        f10689a = new C0789a(System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.uptimeMillis());
        f10690b = new AtomicBoolean(false);
    }

    public FirebaseInitProvider() {
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(Context r32, ProviderInfo r42) {
        I.h(r42, "FirebaseInitProvider ProviderInfo cannot be null.");
        if ("com.google.firebase.firebaseinitprovider".equals(r42.authority) == true) goto L7;
        super.attachInfo(r32, r42);
        return;
    L7:
        throw new IllegalStateException("Incorrect provider authority in manifest. Most likely due to a missing applicationId variable in application's build.gradle.");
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
        AtomicBoolean r02 = f10690b;
        r02.set(true);     // Catch: Throwable -> L7
        if (C0794f.g(getContext()) != null) goto L9;
        Log.i("FirebaseInitProvider", "FirebaseApp initialization unsuccessful");     // Catch: Throwable -> L7
    L10:
        r02.set(false);
        return false;
    L9:
        Log.i("FirebaseInitProvider", "FirebaseApp initialization successful");     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        r02.set(false);
        throw th;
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
