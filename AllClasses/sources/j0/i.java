package J0;

import N0.t;
import N0.y;
import o5.C1514n;
import t5.EnumC1740a;
import u5.AbstractC1783c;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public int f3099a;

    /* renamed from: b, reason: collision with root package name */
    public float f3100b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f3101c;

    public i(int r12, e r22) {
        this.f3099a = r12;
        this.f3101c = r22;
    }

    public float a(int r6, boolean r7, boolean r8, boolean r9) {
        int r02 = 1;
        y r22 = (y) this.f3101c;
        if (r7 == false) goto L8;
        int r32 = t.c(r22.f4111e, r6, r7);
        int r42 = r22.f4111e.getLineStart(r32);
        int r33 = r22.f(r32);
        if (r6 == r42) goto L9;
        if (r6 != r33) goto L8;
    L9:
        boolean r34 = true;
    L10:
        int r43 = r6 * 4;
        if (r9 == false) goto L14;
        if (r34 == false) goto L17;
        r02 = 0;
    L17:
        int r44 = r43 + r02;
        if (this.f3099a == r44) goto L20;
        if (r9 == false) goto L23;
        float r62 = r22.h(r6, r7);
    L24:
        if (r8 == false) goto L26;
        this.f3099a = r44;
        this.f3100b = r62;
    L26:
        return r62;
    L23:
        r62 = r22.i(r6, r7);
        goto L24
    L20:
        return this.f3100b;
    L14:
        if (r34 == false) goto L16;
        r02 = 2;
        goto L17
    L16:
        r02 = 3;
    L8:
        r34 = false;
        goto L10
    }

    public Object b(float r52, AbstractC1783c r6) {
        if ((r6 instanceof h) == false) goto L7;
        h r02 = (h) r6;
        int r12 = r02.f3098d;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f3098d = r12 - Integer.MIN_VALUE;
    L8:
        Object r62 = r02.f3096b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f3098d;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        i r53 = r02.f3095a;
        K2.h.R(r62);
    L18:
        r53.f3100b += ((Number) r62).floatValue();
        return C1514n.f14137a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r62);
        Float r63 = new Float(r52);
        r02.f3095a = this;
        r02.f3098d = 1;
        r62 = ((e) this.f3101c).invoke(r63, r02);
        if (r62 != r13) goto L17;
        return r13;
    L17:
        r53 = this;
    L7:
        r02 = new h(this, r6);
        goto L8
    }

    public i(y r12) {
        this.f3101c = r12;
        this.f3099a = -1;
    }
}
