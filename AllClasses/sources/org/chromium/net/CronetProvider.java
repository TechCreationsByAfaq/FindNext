package org.chromium.net;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.chromium.net.CronetEngine;

/* loaded from: classes.dex */
public abstract class CronetProvider {
    private static final String GMS_CORE_CRONET_PROVIDER_CLASS = "com.google.android.gms.net.GmsCoreCronetProvider";
    private static final String JAVA_CRONET_PROVIDER_CLASS = "org.chromium.net.impl.JavaCronetProvider";
    private static final String NATIVE_CRONET_PROVIDER_CLASS = "org.chromium.net.impl.NativeCronetProvider";
    private static final String PLAY_SERVICES_CRONET_PROVIDER_CLASS = "com.google.android.gms.net.PlayServicesCronetProvider";
    public static final String PROVIDER_NAME_APP_PACKAGED = "App-Packaged-Cronet-Provider";
    public static final String PROVIDER_NAME_FALLBACK = "Fallback-Cronet-Provider";
    private static final String RES_KEY_CRONET_IMPL_CLASS = "CronetProviderClassName";
    private static final String TAG = "CronetProvider";
    protected final Context mContext;

    public CronetProvider(Context r22) {
        if (r22 == null) goto L7;
        this.mContext = r22;
        return;
    L7:
        throw new IllegalArgumentException("Context must not be null");
    }

    private static boolean addCronetProviderFromResourceFile(Context r42, Set<CronetProvider> r52) {
        int r02 = r42.getResources().getIdentifier(RES_KEY_CRONET_IMPL_CLASS, "string", r42.getPackageName());
        boolean r12 = false;
        if (r02 != 0) goto L5;
        return false;
    L5:
        String r03 = r42.getResources().getString(r02);
        if (r03 != null) goto L8;
    L19:
        return r12;
    L8:
        if (r03.equals(PLAY_SERVICES_CRONET_PROVIDER_CLASS) == true) goto L19;
        if (r03.equals(GMS_CORE_CRONET_PROVIDER_CLASS) == true) goto L19;
        if (r03.equals(JAVA_CRONET_PROVIDER_CLASS) == true) goto L19;
        if (r03.equals(NATIVE_CRONET_PROVIDER_CLASS) == true) goto L19;
        r12 = true;
        if (addCronetProviderImplByClassName(r42, r03, r52, true) == true) goto L19;
        Log.e(TAG, "Unable to instantiate Cronet implementation class " + r03 + " that is listed as in the app string resource file under CronetProviderClassName key");
        goto L19
    }

    private static boolean addCronetProviderImplByClassName(Context r52, String r6, Set<CronetProvider> r7, boolean r8) {
        r7.add((CronetProvider) r52.getClassLoader().loadClass(r6).asSubclass(CronetProvider.class).getConstructor(new Class[]{Context.class}).newInstance(new Object[]{r52}));     // Catch: ClassNotFoundException -> L5 IllegalAccessException -> L7 NoSuchMethodException -> L9 InvocationTargetException -> L11 InstantiationException -> L13
        return true;
    L5:
        e = move-exception;
        logReflectiveOperationException(r6, r8, e);
    L20:
        return false;
    L7:
        e = move-exception;
        logReflectiveOperationException(r6, r8, e);
    L13:
        e = move-exception;
        logReflectiveOperationException(r6, r8, e);
    L9:
        e = move-exception;
        logReflectiveOperationException(r6, r8, e);
    L11:
        e = move-exception;
        logReflectiveOperationException(r6, r8, e);
        goto L20
    }

    public static List<CronetProvider> getAllProviders(Context r32) {
        LinkedHashSet r02 = new LinkedHashSet();
        addCronetProviderFromResourceFile(r32, r02);
        addCronetProviderImplByClassName(r32, PLAY_SERVICES_CRONET_PROVIDER_CLASS, r02, false);
        addCronetProviderImplByClassName(r32, GMS_CORE_CRONET_PROVIDER_CLASS, r02, false);
        addCronetProviderImplByClassName(r32, NATIVE_CRONET_PROVIDER_CLASS, r02, false);
        addCronetProviderImplByClassName(r32, JAVA_CRONET_PROVIDER_CLASS, r02, false);
        return Collections.unmodifiableList(new ArrayList(r02));
    }

    private static void logReflectiveOperationException(String r22, boolean r32, Exception r42) {
        if (r32 == false) goto L4;
        Log.e(TAG, "Unable to load provider class: " + r22, r42);
        return;
    L4:
        String r33 = TAG;
        if (Log.isLoggable(r33, 3) == false) goto L9;
        Log.d(r33, "Tried to load " + r22 + " provider class but it wasn't included in the app classpath");
        return;
    }

    public abstract CronetEngine.Builder createBuilder();

    public abstract String getName();

    public abstract String getVersion();

    public abstract boolean isEnabled();

    public String toString() {
        return "[class=" + getClass().getName() + ", name=" + getName() + ", version=" + getVersion() + ", enabled=" + isEnabled() + "]";
    }
}
