package a2;

import java.util.List;
import p5.C1553s;

/* renamed from: a2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0602m {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f8423a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8424b;

    /* renamed from: c, reason: collision with root package name */
    public final String f8425c;

    /* renamed from: d, reason: collision with root package name */
    public final List f8426d;

    /* renamed from: e, reason: collision with root package name */
    public final String f8427e;

    public C0602m(boolean r12, String r22, String r32, List r42, String r52) {
        this.f8423a = r12;
        this.f8424b = r22;
        this.f8425c = r32;
        this.f8426d = r42;
        this.f8427e = r52;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0602m) == true) goto L8;
        return false;
    L8:
        C0602m r53 = (C0602m) r52;
        boolean r12 = r53.f8423a;
        if (this.f8423a == r12) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f8424b, r53.f8424b) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f8425c, r53.f8425c) == true) goto L18;
        return false;
    L18:
        if (kotlin.jvm.internal.l.c(this.f8426d, r53.f8426d) == true) goto L21;
        return false;
    L21:
        if (kotlin.jvm.internal.l.c(this.f8427e, r53.f8427e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        if (this.f8423a == false) goto L5;
        int r02 = 1231;
    L6:
        int r03 = r02 * 31;
        int r12 = 0;
        String r22 = this.f8424b;
        if (r22 != null) goto L9;
        int r23 = 0;
    L10:
        int r04 = (r03 + r23) * 31;
        String r24 = this.f8425c;
        if (r24 != null) goto L13;
        int r25 = 0;
    L14:
        int r26 = (this.f8426d.hashCode() + ((r04 + r25) * 31)) * 31;
        String r05 = this.f8427e;
        if (r05 == null) goto L19;
        r12 = r05.hashCode();
    L19:
        return r26 + r12;
    L13:
        r25 = r24.hashCode();
        goto L14
    L9:
        r23 = r22.hashCode();
        goto L10
    L5:
        r02 = 1237;
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("CircleState(loaded=");
        r02.append(this.f8423a);
        r02.append(", ownerUid=");
        r02.append(this.f8424b);
        r02.append(", code=");
        r02.append(this.f8425c);
        r02.append(", members=");
        r02.append(this.f8426d);
        r02.append(", error=");
        return S0.r.u(r02, this.f8427e, ")");
    }

    public /* synthetic */ C0602m(String r7, int r8, boolean r9) {
        if ((r8 & 1) == 0) goto L5;
        r9 = false;
    L5:
        boolean r12 = r9;
        if ((r8 & 4) == 0) goto L8;
        String r32 = null;
    L9:
        C1553s r42 = C1553s.f14914a;
        if ((r8 & 16) == 0) goto L12;
        String r52 = null;
    L13:
        this(r12, null, r32, r42, r52);
        return;
    L12:
        r52 = "Could not load your circle. Check your connection and try reopening the app.";
        goto L13
    L8:
        r32 = r7;
        goto L9
    }
}
