package com.google.android.gms.net;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.e;
import com.google.android.gms.common.f;
import com.google.android.gms.common.internal.I;
import java.util.Arrays;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetProvider;
import org.chromium.net.ExperimentalCronetEngine;
import org.chromium.net.ICronetEngineBuilder;

/* loaded from: classes.dex */
public class PlayServicesCronetProvider extends CronetProvider {
    private static final String NATIVE_CRONET_ENGINE_BUILDER_IMPL = "org.chromium.net.impl.NativeCronetEngineBuilderImpl";
    private static final String TAG = "PlayServicesCronet";

    public PlayServicesCronetProvider(Context r12) {
        super(r12);
    }

    private void tryToInstallCronetProvider() {
        CronetProviderInstaller.zzc(this.mContext);     // Catch: e -> L5 f -> L9
        return;
    L6:
        if (Log.isLoggable(TAG, 4) == false) goto L15;
        Log.i(TAG, "Google-Play-Services-Cronet-Provider is unavailable.");
        return;
    L15:
        return;
    L10:
        if (Log.isLoggable(TAG, 4) == false) goto L16;
        Log.i(TAG, "Google-Play-Services-Cronet-Provider is not installed yet.");
        return;
    }

    @Override // org.chromium.net.CronetProvider
    public CronetEngine.Builder createBuilder() {
        CronetProviderInstaller.zzc(this.mContext);     // Catch: e -> L22 f -> L24
        Throwable r22 = null;
        K2.f r32 = CronetProviderInstaller.zza();     // Catch: Throwable -> L7 InstantiationException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13 ClassNotFoundException -> L15
        I.g(r32);     // Catch: Throwable -> L7 InstantiationException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13 ClassNotFoundException -> L15
        ClassLoader r33 = r32.f3463a.getClassLoader();     // Catch: Throwable -> L7 InstantiationException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13 ClassNotFoundException -> L15
        I.g(r33);     // Catch: Throwable -> L7 InstantiationException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13 ClassNotFoundException -> L15
        ExperimentalCronetEngine.Builder r12 = new ExperimentalCronetEngine.Builder((ICronetEngineBuilder) r33.loadClass(NATIVE_CRONET_ENGINE_BUILDER_IMPL).asSubclass(ICronetEngineBuilder.class).getConstructor(new Class[]{Context.class}).newInstance(new Object[]{this.mContext}));     // Catch: Throwable -> L7 InstantiationException -> L9 IllegalAccessException -> L11 NoSuchMethodException -> L13 ClassNotFoundException -> L15
    L17:
        if (r22 != null) goto L21;
        I.h(r12, "The value of the constructed builder should never be null");
        return r12;
    L21:
        throw new RuntimeException("Unable to construct the implementation of the Cronet Engine Builder: org.chromium.net.impl.NativeCronetEngineBuilderImpl", r22);
    L7:
        e = move-exception;
        r12 = null;
        r22 = e;
        goto L17
    L22:
        e = move-exception;
        throw new IllegalStateException("Google Play Services Cronet provider is unavailable on this device.", e);
    L24:
        e = move-exception;
        throw new IllegalStateException("Google Play Services Cronet provider is not enabled. Call com.google.android.gms.net.CronetProviderInstaller.installIfNeeded(Context) to enable it.", e);
    }

    public boolean equals(Object r42) {
        if (r42 != this) goto L5;
        return true;
    L5:
        if ((r42 instanceof PlayServicesCronetProvider) == false) goto L11;
        if (this.mContext.equals(((PlayServicesCronetProvider) r42).mContext) == true) goto L13;
        return false;
    L13:
        return true;
    L11:
        return false;
    }

    @Override // org.chromium.net.CronetProvider
    public String getName() {
        return "Google-Play-Services-Cronet-Provider";
    }

    @Override // org.chromium.net.CronetProvider
    public String getVersion() {
        tryToInstallCronetProvider();
        return CronetProviderInstaller.zzb();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{PlayServicesCronetProvider.class, this.mContext});
    }

    @Override // org.chromium.net.CronetProvider
    public boolean isEnabled() {
        tryToInstallCronetProvider();
        return CronetProviderInstaller.isInstalled();
    }
}
