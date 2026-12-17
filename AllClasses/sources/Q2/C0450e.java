package Q2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: Q2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0450e extends AbstractC1960a {
    public static final Parcelable.Creator<C0450e> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final List f5777a;

    /* renamed from: b, reason: collision with root package name */
    public final Bundle f5778b;

    static {
        CREATOR = new P2.i(24);
    }

    public C0450e(ArrayList r9, Bundle r10) {
        this.f5778b = null;
        com.google.android.gms.common.internal.I.h(r9, "transitionEvents list can't be null.");
        if (r9.isEmpty() == true) goto L12;
        int r22 = 1;
    L6:
        if (r22 >= r9.size()) goto L12;
        int r52 = r22 - 1;
        if (((C0448c) r9.get(r22)).f5771c < ((C0448c) r9.get(r52)).f5771c) goto L10;
        boolean r32 = true;
    L11:
        com.google.android.gms.common.internal.I.c(r32, "Transition out of order: ts1=%d, ts2=%d", new Object[]{Long.valueOf(((C0448c) r9.get(r22)).f5771c), Long.valueOf(((C0448c) r9.get(r52)).f5771c)});
        r22 = r22 + 1;
        goto L6
    L10:
        r32 = false;
    L12:
        this.f5777a = Collections.unmodifiableList(r9);
        this.f5778b = r10;
    }

    public final boolean equals(Object r32) {
        if (this != r32) goto L5;
        return true;
    L5:
        if (r32 != null) goto L7;
        return false;
    L7:
        if (C0450e.class != r32.getClass()) goto L13;
        List r33 = ((C0450e) r32).f5777a;
        return this.f5777a.equals(r33);
    L13:
        return false;
    }

    public final int hashCode() {
        return this.f5777a.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        com.google.android.gms.common.internal.I.g(r42);
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.q(r42, 1, this.f5777a, false);
        AbstractC1812s.e(r42, 2, this.f5778b, false);
        AbstractC1812s.t(r53, r42);
    }
}
