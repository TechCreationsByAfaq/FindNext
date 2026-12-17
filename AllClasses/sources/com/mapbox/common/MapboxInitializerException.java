package com.mapbox.common;

import android.content.Context;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class MapboxInitializerException extends Throwable {
    public MapboxInitializerException(InitializerData r22, Context r32, Throwable r42) {
        l.g(r22, "initializerData");
        l.g(r32, "context");
        l.g(r42, "t");
        super(BaseMapboxInitializerKt.access$gatherSystemInfo(r22, r32, r42), r42);
    }
}
