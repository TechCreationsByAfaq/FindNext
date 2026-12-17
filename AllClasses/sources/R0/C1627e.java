package r0;

import java.util.ArrayList;
import l0.C1292u;
import l0.U;

/* renamed from: r0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1627e {

    /* renamed from: a, reason: collision with root package name */
    public final String f15172a;

    /* renamed from: b, reason: collision with root package name */
    public final float f15173b;

    /* renamed from: c, reason: collision with root package name */
    public final float f15174c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15175d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15176e;

    /* renamed from: f, reason: collision with root package name */
    public final long f15177f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f15178h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f15179i;
    public final C1626d j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f15180k;

    public C1627e(String r15, float r16, float r17, float r18, float r19, long r20, int r22, boolean r23, int r24) {
        if ((r24 & 1) == 0) goto L5;
        String r12 = "";
    L7:
        if ((r24 & 32) == 0) goto L9;
        long r25 = C1292u.g;
    L11:
        if ((r24 & 64) == 0) goto L13;
        int r42 = 5;
    L14:
        this.f15172a = r12;
        this.f15173b = r16;
        this.f15174c = r17;
        this.f15175d = r18;
        this.f15176e = r19;
        this.f15177f = r25;
        this.g = r42;
        this.f15178h = r23;
        ArrayList r13 = new ArrayList();
        this.f15179i = r13;
        C1626d r132 = new C1626d(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.j = r132;
        r13.add(r132);
        return;
    L13:
        r42 = r22;
        goto L14
    L9:
        r25 = r20;
        goto L11
    L5:
        r12 = r15;
        goto L7
    }

    public static void a(C1627e r18, ArrayList r19, U r20) {
        if (r18.f15180k == true) goto L6;
        ((C1626d) r18.f15179i.get(r0.size() - 1)).j.add(new C1622J("", r19, 0, r20, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f));
        return;
    L6:
        D5.b.P("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        throw null;
    }

    public final C1628f b() {
        if (this.f15180k == true) goto L13;
    L4:
        ArrayList r12 = this.f15179i;
        if (r12.size() <= 1) goto L11;
        if (this.f15180k == true) goto L9;
        C1626d r42 = (C1626d) r12.remove(r12.size() - 1);
        ((C1626d) r12.get(r12.size() - 1)).j.add(new C1618F(r42.f15164a, r42.f15165b, r42.f15166c, r42.f15167d, r42.f15168e, r42.f15169f, r42.g, r42.f15170h, r42.f15171i, r42.j));
        goto L4
    L9:
        D5.b.P("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        throw null;
    L11:
        C1626d r22 = this.j;
        C1618F r32 = new C1618F(r22.f15164a, r22.f15165b, r22.f15166c, r22.f15167d, r22.f15168e, r22.f15169f, r22.g, r22.f15170h, r22.f15171i, r22.j);
        int r15 = this.g;
        boolean r23 = this.f15178h;
        C1628f r13 = new C1628f(this.f15172a, this.f15173b, this.f15174c, this.f15175d, this.f15176e, r32, this.f15177f, r15, r23);
        this.f15180k = true;
        return r13;
    L13:
        D5.b.P("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        throw null;
    }
}
