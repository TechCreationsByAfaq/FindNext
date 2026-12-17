package v;

import l0.C1275c;
import l0.C1279g;
import l0.C1281i;
import n0.C1387b;

/* renamed from: v.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1810p {

    /* renamed from: a, reason: collision with root package name */
    public C1279g f16056a;

    /* renamed from: b, reason: collision with root package name */
    public C1275c f16057b;

    /* renamed from: c, reason: collision with root package name */
    public C1387b f16058c;

    /* renamed from: d, reason: collision with root package name */
    public C1281i f16059d;

    public C1810p() {
        this.f16056a = null;
        this.f16057b = null;
        this.f16058c = null;
        this.f16059d = null;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C1810p) == true) goto L8;
        return false;
    L8:
        C1810p r53 = (C1810p) r52;
        if (kotlin.jvm.internal.l.c(this.f16056a, r53.f16056a) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f16057b, r53.f16057b) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f16058c, r53.f16058c) == true) goto L18;
        return false;
    L18:
        if (kotlin.jvm.internal.l.c(this.f16059d, r53.f16059d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        C1279g r02 = this.f16056a;
        int r12 = 0;
        if (r02 != null) goto L5;
        int r03 = 0;
    L6:
        int r04 = r03 * 31;
        C1275c r22 = this.f16057b;
        if (r22 != null) goto L9;
        int r23 = 0;
    L10:
        int r05 = (r04 + r23) * 31;
        C1387b r24 = this.f16058c;
        if (r24 != null) goto L13;
        int r25 = 0;
    L14:
        int r06 = (r05 + r25) * 31;
        C1281i r26 = this.f16059d;
        if (r26 == null) goto L19;
        r12 = r26.hashCode();
    L19:
        return r06 + r12;
    L13:
        r25 = r24.hashCode();
        goto L14
    L9:
        r23 = r22.hashCode();
        goto L10
    L5:
        r03 = r02.hashCode();
        goto L6
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f16056a + ", canvas=" + this.f16057b + ", canvasDrawScope=" + this.f16058c + ", borderPath=" + this.f16059d + ')';
    }
}
