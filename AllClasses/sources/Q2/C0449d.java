package Q2;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import v.AbstractC1812s;
import y2.AbstractC1960a;

/* renamed from: Q2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0449d extends AbstractC1960a {
    public static final Parcelable.Creator<C0449d> CREATOR = null;

    /* renamed from: e, reason: collision with root package name */
    public static final B f5772e = null;

    /* renamed from: a, reason: collision with root package name */
    public final List f5773a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5774b;

    /* renamed from: c, reason: collision with root package name */
    public final List f5775c;

    /* renamed from: d, reason: collision with root package name */
    public String f5776d;

    static {
        CREATOR = new P2.i(23);
        f5772e = new B();
    }

    public C0449d(List r7, String r8, ArrayList r9, String r10) {
        com.google.android.gms.common.internal.I.h(r7, "transitions can't be null");
        com.google.android.gms.common.internal.I.a("transitions can't be empty.", !r7.isEmpty());
        TreeSet r02 = new TreeSet(f5772e);
        Iterator r12 = r7.iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        C0447b r22 = (C0447b) r12.next();
        com.google.android.gms.common.internal.I.a("Found duplicated transition: " + r22 + ".", r02.add(r22));
        goto L4
    L6:
        this.f5773a = Collections.unmodifiableList(r7);
        this.f5774b = r8;
        if (r9 != null) goto L9;
        List r72 = Collections.emptyList();
    L10:
        this.f5775c = r72;
        this.f5776d = r10;
        return;
    L9:
        r72 = Collections.unmodifiableList(r9);
        goto L10
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L19:
        return false;
    L8:
        if (C0449d.class != r52.getClass()) goto L19;
        C0449d r53 = (C0449d) r52;
        if (com.google.android.gms.common.internal.I.j(this.f5773a, r53.f5773a) == false) goto L19;
        if (com.google.android.gms.common.internal.I.j(this.f5774b, r53.f5774b) == false) goto L19;
        if (com.google.android.gms.common.internal.I.j(this.f5776d, r53.f5776d) == false) goto L19;
        if (com.google.android.gms.common.internal.I.j(this.f5775c, r53.f5775c) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        int r02 = this.f5773a.hashCode() * 31;
        int r12 = 0;
        String r22 = this.f5774b;
        if (r22 == null) goto L5;
        int r23 = r22.hashCode();
    L6:
        int r03 = (r02 + r23) * 31;
        List r24 = this.f5775c;
        if (r24 == null) goto L9;
        int r25 = r24.hashCode();
    L10:
        int r04 = (r03 + r25) * 31;
        String r26 = this.f5776d;
        if (r26 == null) goto L14;
        r12 = r26.hashCode();
    L14:
        return r04 + r12;
    L9:
        r25 = 0;
        goto L10
    L5:
        r23 = 0;
        goto L6
    }

    public final String toString() {
        String r02 = String.valueOf(this.f5773a);
        String r12 = String.valueOf(this.f5775c);
        String r22 = this.f5776d;
        int r32 = r02.length();
        String r42 = this.f5774b;
        int r52 = String.valueOf(r42).length();
        int r6 = r12.length();
        int r33 = ((((r32 + 48) + r52) + 12) + r6) + 18;
        StringBuilder r53 = new StringBuilder((r33 + String.valueOf(r22).length()) + 1);
        r53.append("ActivityTransitionRequest [mTransitions=");
        r53.append(r02);
        r53.append(", mTag='");
        r53.append(r42);
        r53.append("', mClients=");
        r53.append(r12);
        r53.append(", mAttributionTag=");
        r53.append(r22);
        r53.append("]");
        return r53.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        com.google.android.gms.common.internal.I.g(r42);
        int r53 = AbstractC1812s.s(20293, r42);
        AbstractC1812s.q(r42, 1, this.f5773a, false);
        AbstractC1812s.m(r42, 2, this.f5774b, false);
        AbstractC1812s.q(r42, 3, this.f5775c, false);
        AbstractC1812s.m(r42, 4, this.f5776d, false);
        AbstractC1812s.t(r53, r42);
    }
}
