package S;

import java.util.ArrayList;
import o5.C1511k;
import r.C1609r;

/* renamed from: S.g0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0471g0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f6435a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6436b;

    /* renamed from: c, reason: collision with root package name */
    public int f6437c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f6438d;

    /* renamed from: e, reason: collision with root package name */
    public final C1609r f6439e;

    /* renamed from: f, reason: collision with root package name */
    public final C1511k f6440f;

    public C0471g0(int r6, ArrayList r7) {
        this.f6435a = r7;
        this.f6436b = r6;
        int r02 = 0;
        if (r6 < 0) goto L5;
        boolean r62 = true;
    L6:
        if (r62 == false) goto L12;
        this.f6438d = new ArrayList();
        C1609r r63 = new C1609r();
        int r72 = r7.size();
        int r12 = 0;
    L8:
        if (r02 >= r72) goto L10;
        M r22 = (M) this.f6435a.get(r02);
        int r32 = r22.f6366c;
        int r23 = r22.f6367d;
        r63.i(r32, new H(r02, r12, r23));
        r12 = r12 + r23;
        r02 = r02 + 1;
        goto L8
    L10:
        this.f6439e = r63;
        this.f6440f = I2.b.L(new B.J(this, 27));
        return;
    L12:
        C0464d.U("Invalid start index");
        throw null;
    L5:
        r62 = false;
        goto L6
    }

    public final boolean a(int r19, int r20) {
        C1609r r22 = this.f6439e;
        H r32 = (H) r22.f(r19);
        if (r32 == null) goto L28;
        int r52 = r32.f6334b;
        int r6 = r20 - r32.f6335c;
        r32.f6335c = r20;
        if (r6 == 0) goto L26;
        Object[] r12 = r22.f15051c;
        long[] r23 = r22.f15049a;
        int r7 = r23.length - 2;
        if (r7 < 0) goto L37;
        int r8 = 0;
    L9:
        long r9 = r23[r8];
        if (((((~r9) << 7) & r9) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L24;
        int r11 = 8 - ((~(r8 - r7)) >>> 31);
        int r13 = 0;
    L12:
        if (r13 >= r11) goto L23;
        if ((255 & r9) >= 128) goto L22;
        H r14 = (H) r12[(r8 << 3) + r13];
        if (r14.f6334b < r52) goto L22;
        if (r14.equals(r32) == true) goto L22;
        int r15 = r14.f6334b + r6;
        if (r15 < 0) goto L22;
        r14.f6334b = r15;
    L22:
        r9 = r9 >> 8;
        r13 = r13 + 1;
        goto L12
    L23:
        if (r11 == 8) goto L24;
        return true;
    L24:
        if (r8 == r7) goto L39;
        r8 = r8 + 1;
        goto L9
    L39:
        return true;
    L37:
        return true;
    L26:
        return true;
    L28:
        return false;
    }
}
