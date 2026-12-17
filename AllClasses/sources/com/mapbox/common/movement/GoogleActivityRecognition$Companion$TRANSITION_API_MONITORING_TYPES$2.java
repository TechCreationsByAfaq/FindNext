package com.mapbox.common.movement;

import B5.a;
import Q2.C0447b;
import com.google.android.gms.common.internal.I;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.m;
import p5.AbstractC1546l;
import p5.AbstractC1547m;

/* loaded from: classes.dex */
public final class GoogleActivityRecognition$Companion$TRANSITION_API_MONITORING_TYPES$2 extends m implements a {
    public static final GoogleActivityRecognition$Companion$TRANSITION_API_MONITORING_TYPES$2 INSTANCE = null;

    static {
        INSTANCE = new GoogleActivityRecognition$Companion$TRANSITION_API_MONITORING_TYPES$2();
    }

    public GoogleActivityRecognition$Companion$TRANSITION_API_MONITORING_TYPES$2() {
        super(0);
    }

    @Override // B5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }

    @Override // B5.a
    public final List<C0447b> invoke() {
        List r12 = AbstractC1546l.e0(new Integer[]{0, 2, 8, 7, 1, 3});
        ArrayList r22 = new ArrayList(AbstractC1547m.i0(r12));
        Iterator r13 = r12.iterator();
    L4:
        if (r13.hasNext() == false) goto L10;
        int r32 = ((Number) r13.next()).intValue();
        C0447b.b(0);
        if (r32 == (-1)) goto L8;
        boolean r42 = true;
    L9:
        I.i("Activity type not set.", r42);
        r22.add(new C0447b(r32, 0));
        goto L4
    L8:
        r42 = false;
        goto L9
    L10:
        return r22;
    }
}
