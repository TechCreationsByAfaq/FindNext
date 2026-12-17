package com.mapbox.common.movement;

import B5.c;
import com.mapbox.common.MapboxCommonLogger;
import kotlin.jvm.internal.m;
import o5.C1514n;

/* loaded from: classes.dex */
public final class GoogleActivityRecognition$Companion$withLogs$1 extends m implements c {
    final /* synthetic */ String $name;

    public GoogleActivityRecognition$Companion$withLogs$1(String r12) {
        this.$name = r12;
        super(1);
    }

    @Override // B5.c
    public /* bridge */ /* synthetic */ Object invoke(Object r12) {
        m32invoke(r12);
        return C1514n.f14137a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m32invoke(T r32) {
        MapboxCommonLogger.INSTANCE.logD$common_release(GoogleActivityRecognition.TAG, this.$name + " success");
    }
}
