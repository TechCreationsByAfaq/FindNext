package I1;

import B3.C0092q;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f2984d = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f2985a;

    /* renamed from: b, reason: collision with root package name */
    public final C0092q f2986b;

    /* renamed from: c, reason: collision with root package name */
    public volatile int f2987c;

    static {
        f2984d = new ThreadLocal();
    }

    public w(C0092q r22, int r32) {
        this.f2987c = 0;
        this.f2986b = r22;
        this.f2985a = r32;
    }

    public final int a(int r42) {
        J1.a r02 = c();
        int r12 = r02.a(16);
        if (r12 == 0) goto L5;
        ByteBuffer r22 = (ByteBuffer) r02.f3110d;
        int r13 = r12 + r02.f3107a;
        int r43 = r42 * 4;
        return r22.getInt(r43 + ((r22.getInt(r13) + r13) + 4));
    L5:
        return 0;
    }

    public final int b() {
        J1.a r02 = c();
        int r12 = r02.a(16);
        if (r12 == 0) goto L5;
        int r13 = r12 + r02.f3107a;
        int r22 = ((ByteBuffer) r02.f3110d).getInt(r13) + r13;
        return ((ByteBuffer) r02.f3110d).getInt(r22);
    L5:
        return 0;
    }

    public final J1.a c() {
        ThreadLocal r02 = f2984d;
        J1.a r12 = (J1.a) r02.get();
        if (r12 != null) goto L5;
        r12 = new J1.a();
        r02.set(r12);
    L5:
        J1.b r03 = (J1.b) this.f2986b.f649c;
        int r22 = r03.a(6);
        if (r22 == 0) goto L11;
        int r23 = r22 + r03.f3107a;
        int r32 = (((ByteBuffer) r03.f3110d).getInt(r23) + r23) + 4;
        int r24 = (this.f2985a * 4) + r32;
        int r33 = ((ByteBuffer) r03.f3110d).getInt(r24) + r24;
        ByteBuffer r04 = (ByteBuffer) r03.f3110d;
        r12.f3110d = r04;
        if (r04 == null) goto L10;
        r12.f3107a = r33;
        int r34 = r33 - r04.getInt(r33);
        r12.f3108b = r34;
        r12.f3109c = ((ByteBuffer) r12.f3110d).getShort(r34);
        goto L11
    L10:
        r12.f3107a = 0;
        r12.f3108b = 0;
        r12.f3109c = 0;
    L11:
        return r12;
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder();
        r02.append(super.toString());
        r02.append(", id:");
        J1.a r12 = c();
        int r22 = r12.a(4);
        int r32 = 0;
        if (r22 == 0) goto L5;
        int r13 = ((ByteBuffer) r12.f3110d).getInt(r22 + r12.f3107a);
    L6:
        r02.append(Integer.toHexString(r13));
        r02.append(", codepoints:");
        int r14 = b();
    L7:
        if (r32 >= r14) goto L10;
        r02.append(Integer.toHexString(a(r32)));
        r02.append(" ");
        r32 = r32 + 1;
        goto L7
    L10:
        return r02.toString();
    L5:
        r13 = 0;
        goto L6
    }
}
