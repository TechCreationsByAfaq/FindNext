package v3;

import T3.t0;
import java.util.Iterator;
import java.util.List;
import y3.AbstractC1976o;

/* renamed from: v3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1827c {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f16180a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f16181b;

    public C1827c(List r12, boolean r22) {
        this.f16181b = r12;
        this.f16180a = r22;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    public final String a() {
        StringBuilder r02 = new StringBuilder();
        Iterator r12 = this.f16181b.iterator();
        boolean r22 = true;
    L4:
        if (r12.hasNext() == false) goto L10;
        t0 r32 = (t0) r12.next();
        if (r22 == true) goto L8;
        r02.append(",");
    L8:
        t0 r23 = AbstractC1976o.f17090a;
        StringBuilder r24 = new StringBuilder();
        AbstractC1976o.a(r24, r32);
        r02.append(r24.toString());
        r22 = false;
        goto L4
    L10:
        return r02.toString();
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.List] */
    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if (r52 != null) goto L8;
    L17:
        return false;
    L8:
        if (C1827c.class != r52.getClass()) goto L17;
        C1827c r53 = (C1827c) r52;
        if (this.f16180a != r53.f16180a) goto L16;
        if (this.f16181b.equals(r53.f16181b) == false) goto L16;
        return true;
    L16:
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    public final int hashCode() {
        int r02 = (this.f16180a ? 1 : 0) * 31;
        return this.f16181b.hashCode() + r02;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, java.util.List] */
    public final String toString() {
        StringBuilder r02 = new StringBuilder("Bound(inclusive=");
        r02.append(this.f16180a);
        r02.append(", position=");
        int r12 = 0;
    L3:
        ?? r22 = this.f16181b;
        if (r12 >= r22.size()) goto L8;
        if (r12 <= 0) goto L7;
        r02.append(" and ");
    L7:
        t0 r23 = (t0) r22.get(r12);
        t0 r32 = AbstractC1976o.f17090a;
        StringBuilder r33 = new StringBuilder();
        AbstractC1976o.a(r33, r23);
        r02.append(r33.toString());
        r12 = r12 + 1;
        goto L3
    L8:
        r02.append(")");
        return r02.toString();
    }
}
