package com.mapbox.common;

import android.content.SharedPreferences;
import kotlin.jvm.internal.m;

/* loaded from: classes.dex */
public final class AccessTokenInitializer$preferences$2 extends m implements B5.a {
    public static final AccessTokenInitializer$preferences$2 INSTANCE = null;

    static {
        INSTANCE = new AccessTokenInitializer$preferences$2();
    }

    public AccessTokenInitializer$preferences$2() {
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }

    @Override // B5.a
    public final SharedPreferences invoke() {
        return MapboxSDKCommon.INSTANCE.getContext().getSharedPreferences("mapbox_initialization_settings", 0);
    }
}
