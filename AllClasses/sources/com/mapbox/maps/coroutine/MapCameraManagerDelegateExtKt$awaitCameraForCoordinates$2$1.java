package com.mapbox.maps.coroutine;

import B5.c;
import com.mapbox.maps.CameraOptions;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import o5.C1514n;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;

/* loaded from: classes.dex */
public /* synthetic */ class MapCameraManagerDelegateExtKt$awaitCameraForCoordinates$2$1 extends j implements c {
    public MapCameraManagerDelegateExtKt$awaitCameraForCoordinates$2$1(Object r8) {
        super(1, 1, AbstractC1693g.class, r8, "resume", "resume(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V");
    }

    @Override // B5.c
    public /* bridge */ /* synthetic */ Object invoke(Object r12) {
        invoke((CameraOptions) r12);
        return C1514n.f14137a;
    }

    public final void invoke(CameraOptions r22) {
        l.g(r22, "p0");
        ((InterfaceC1690d) this.receiver).resumeWith(r22);
    }
}
