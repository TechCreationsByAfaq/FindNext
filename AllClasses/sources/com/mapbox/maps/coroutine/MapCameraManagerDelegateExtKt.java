package com.mapbox.maps.coroutine;

import com.mapbox.maps.CameraOptions;
import com.mapbox.maps.EdgeInsets;
import com.mapbox.maps.ScreenCoordinate;
import java.util.List;
import s5.AbstractC1693g;
import s5.C1698l;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* loaded from: classes.dex */
public final class MapCameraManagerDelegateExtKt {
    public static final Object awaitCameraForCoordinates(L4.a r8, List r9, CameraOptions r10, EdgeInsets r11, Double r12, ScreenCoordinate r13, InterfaceC1690d r14) {
        C1698l r02 = new C1698l(AbstractC1693g.H(r14));
        r8.cameraForCoordinates(r9, r10, r11, r12, r13, new MapCameraManagerDelegateExtKt$awaitCameraForCoordinates$2$1(r02));
        Object r82 = r02.a();
        EnumC1740a r92 = EnumC1740a.f15587a;
        return r82;
    }

    public static /* synthetic */ Object awaitCameraForCoordinates$default(L4.a r9, List r10, CameraOptions r11, EdgeInsets r12, Double r13, ScreenCoordinate r14, InterfaceC1690d r15, int r16, Object r17) {
        if ((r16 & 4) == 0) goto L5;
        EdgeInsets r52 = null;
    L7:
        if ((r16 & 8) == 0) goto L9;
        Double r6 = null;
    L11:
        if ((r16 & 16) == 0) goto L13;
        ScreenCoordinate r7 = null;
    L15:
        return awaitCameraForCoordinates(r9, r10, r11, r52, r6, r7, r15);
    L13:
        r7 = r14;
        goto L15
    L9:
        r6 = r13;
        goto L11
    L5:
        r52 = r12;
        goto L7
    }
}
