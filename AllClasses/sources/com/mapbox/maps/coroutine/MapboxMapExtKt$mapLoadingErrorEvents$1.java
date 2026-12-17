package com.mapbox.maps.coroutine;

import B5.e;
import K2.h;
import N5.r;
import N5.s;
import T3.A;
import com.mapbox.common.Cancelable;
import com.mapbox.maps.MapLoadingError;
import com.mapbox.maps.MapLoadingErrorCallback;
import com.mapbox.maps.MapboxMap;
import com.mapbox.maps.NativeObserver;
import kotlin.jvm.internal.j;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;
import u5.InterfaceC1785e;

@InterfaceC1785e(c = "com.mapbox.maps.coroutine.MapboxMapExtKt$mapLoadingErrorEvents$1", f = "MapboxMapExt.kt", l = {276}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class MapboxMapExtKt$mapLoadingErrorEvents$1 extends AbstractC1789i implements e {
    final /* synthetic */ MapboxMap $this_mapLoadingErrorEvents;
    private /* synthetic */ Object L$0;
    int label;

    /* renamed from: com.mapbox.maps.coroutine.MapboxMapExtKt$mapLoadingErrorEvents$1$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends j implements B5.a {
        public AnonymousClass1(Object r8) {
            super(0, 0, Cancelable.class, r8, "cancel", "cancel()V");
        }

        @Override // B5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m47invoke();
            return C1514n.f14137a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m47invoke() {
            ((Cancelable) this.receiver).cancel();
        }
    }

    public MapboxMapExtKt$mapLoadingErrorEvents$1(MapboxMap r12, InterfaceC1690d r22) {
        this.$this_mapLoadingErrorEvents = r12;
        super(2, r22);
    }

    public static /* synthetic */ void c(s r02, MapLoadingError r12) {
        invokeSuspend$trySendBlocking(r02, r12);
    }

    private static final /* synthetic */ void invokeSuspend$trySendBlocking(s r02, MapLoadingError r12) {
        h.S(r02, r12);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r32, InterfaceC1690d r42) {
        MapboxMapExtKt$mapLoadingErrorEvents$1 r02 = new MapboxMapExtKt$mapLoadingErrorEvents$1(this.$this_mapLoadingErrorEvents, r42);
        r02.L$0 = r32;
        return r02;
    }

    public final Object invoke(s r12, InterfaceC1690d r22) {
        return ((MapboxMapExtKt$mapLoadingErrorEvents$1) create(r12, r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r10) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.label;
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        h.R(r10);
    L12:
        return C1514n.f14137a;
    L7:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L8:
        h.R(r10);
        final s r102 = (s) this.L$0;
        NativeObserver r32 = this.$this_mapLoadingErrorEvents.getNativeObserver$maps_sdk_release();
        MapLoadingErrorCallback r42 = new b(r102);
        r r13 = (r) r102;
        r13.getClass();
        AnonymousClass1 r33 = new AnonymousClass1(NativeObserver.subscribeMapLoadingError$default(r32, r42, new MapboxMapExtKt$mapLoadingErrorEvents$1$cancelable$2(r13), null, 4, null));
        this.label = 1;
        if (A.n(r102, r33, this) != r02) goto L12;
        return r02;
    }

    @Override // B5.e
    public /* bridge */ /* synthetic */ Object invoke(Object r12, Object r22) {
        return invoke((s) r12, (InterfaceC1690d) r22);
    }
}
