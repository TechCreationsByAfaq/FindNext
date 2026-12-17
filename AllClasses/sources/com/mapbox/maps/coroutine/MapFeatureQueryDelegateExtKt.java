package com.mapbox.maps.coroutine;

import L5.C0309n;
import com.mapbox.maps.RenderedQueryGeometry;
import com.mapbox.maps.RenderedQueryOptions;
import com.mapbox.maps.SourceQueryOptions;
import com.mapbox.maps.UtilsKt$suspendMapboxCancellableCoroutine$2$1;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class MapFeatureQueryDelegateExtKt {
    public static final Object queryRenderedFeatures(L4.b r22, RenderedQueryGeometry r32, RenderedQueryOptions r42, InterfaceC1690d r52) {
        final C0309n r02 = new C0309n(1, AbstractC1693g.H(r52));
        r02.s();
        r02.u(new UtilsKt$suspendMapboxCancellableCoroutine$2$1(r22.queryRenderedFeatures(r32, r42, new MapFeatureQueryDelegateExtKt$queryRenderedFeatures$2$1(r02))));
        Object r23 = r02.r();
        EnumC1740a r33 = EnumC1740a.f15587a;
        return r23;
    }

    public static final Object querySourceFeatures(L4.b r22, String r32, SourceQueryOptions r42, InterfaceC1690d r52) {
        final C0309n r02 = new C0309n(1, AbstractC1693g.H(r52));
        r02.s();
        r02.u(new UtilsKt$suspendMapboxCancellableCoroutine$2$1(r22.querySourceFeatures(r32, r42, new MapFeatureQueryDelegateExtKt$querySourceFeatures$2$1(r02))));
        Object r23 = r02.r();
        EnumC1740a r33 = EnumC1740a.f15587a;
        return r23;
    }
}
