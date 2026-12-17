package com.mapbox.common.module.cronet;

import K2.h;
import android.content.Context;
import com.google.android.gms.net.CronetProviderInstaller;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.l;
import o5.C1509i;
import org.chromium.net.CronetProvider;

/* loaded from: classes.dex */
public final class LazyEngineKt {
    private static final String CRONET_PLAY_SERVICES_INSTALLER_CLASS = "com.google.android.gms.net.CronetProviderInstaller";
    private static final AtomicBoolean canInstallFromGooglePlay = null;
    private static final CopyOnWriteArraySet<String> disabledProviders = null;
    private static final boolean isPlayServicesCronetProviderInstallerAvailable = false;

    static {
        CopyOnWriteArraySet<String> r02 = new CopyOnWriteArraySet();
        r02.add(CronetProvider.PROVIDER_NAME_FALLBACK);
        disabledProviders = r02;
        Object r03 = CronetProviderInstaller.class;
        String r12 = CronetProviderInstaller.PROVIDER_NAME;     // Catch: Throwable -> L5
    L7:
        boolean r04 = !(r03 instanceof C1509i);
        isPlayServicesCronetProviderInstallerAvailable = r04;
        canInstallFromGooglePlay = new AtomicBoolean(r04);
        return;
    L5:
        th = move-exception;
        r03 = h.s(th);
        goto L7
    }

    public static final /* synthetic */ AtomicBoolean access$getCanInstallFromGooglePlay$p() {
        return canInstallFromGooglePlay;
    }

    public static final /* synthetic */ boolean access$isPlayServicesCronetProviderInstallerAvailable$p() {
        return isPlayServicesCronetProviderInstallerAvailable;
    }

    public static final CronetProvider findCronetProvider(Context r32) {
        l.g(r32, "context");
        List<CronetProvider> r33 = CronetProvider.getAllProviders(r32);
        l.f(r33, "getAllProviders(context)");
        Iterator<T> r34 = r33.iterator();
    L4:
        if (r34.hasNext() == false) goto L11;
        Object r02 = r34.next();
        CronetProvider r12 = (CronetProvider) r02;
        if (r12.isEnabled() == false) goto L4;
        if (disabledProviders.contains(r12.getName()) == true) goto L4;
    L13:
        return (CronetProvider) r02;
    L11:
        r02 = null;
        goto L13
    }

    public static final CopyOnWriteArraySet<String> getDisabledProviders() {
        return disabledProviders;
    }

    public static /* synthetic */ void getDisabledProviders$annotations() {
    }
}
