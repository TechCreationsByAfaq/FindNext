package com.mapbox.maps.coroutine;

import com.mapbox.maps.Style;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.l;
import o5.InterfaceC1503c;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;

/* loaded from: classes.dex */
public /* synthetic */ class MapboxMapExtKt$awaitLoadStyle$2$1 implements Style.OnStyleLoaded, g {
    final /* synthetic */ InterfaceC1690d $tmp0;

    public MapboxMapExtKt$awaitLoadStyle$2$1(InterfaceC1690d r12) {
        this.$tmp0 = r12;
    }

    public final boolean equals(Object r32) {
        if ((r32 instanceof Style.OnStyleLoaded) == true) goto L5;
        return false;
    L5:
        if ((r32 instanceof g) == true) goto L7;
        return false;
    L7:
        return l.c(getFunctionDelegate(), ((g) r32).getFunctionDelegate());
    }

    @Override // kotlin.jvm.internal.g
    public final InterfaceC1503c getFunctionDelegate() {
        return new j(1, 1, AbstractC1693g.class, this.$tmp0, "resume", "resume(Lkotlin/coroutines/Continuation;Ljava/lang/Object;)V");
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // com.mapbox.maps.Style.OnStyleLoaded
    public final void onStyleLoaded(Style r22) {
        l.g(r22, "p0");
        this.$tmp0.resumeWith(r22);
    }
}
