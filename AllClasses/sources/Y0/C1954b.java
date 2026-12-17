package y0;

import I0.f;
import d4.AbstractC0984a;
import u.AbstractC1756i;
import v.x0;

/* renamed from: y0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1954b {

    /* renamed from: a, reason: collision with root package name */
    public final int f17036a;

    /* renamed from: b, reason: collision with root package name */
    public final C1953a[] f17037b;

    /* renamed from: c, reason: collision with root package name */
    public int f17038c;

    /* renamed from: d, reason: collision with root package name */
    public final float[] f17039d;

    /* renamed from: e, reason: collision with root package name */
    public final float[] f17040e;

    /* renamed from: f, reason: collision with root package name */
    public final float[] f17041f;

    public C1954b() {
        int r12 = AbstractC1756i.e(1);
        if (r12 == 0) goto L8;
        if (r12 != 1) goto L7;
        int r02 = 2;
    L9:
        this.f17036a = r02;
        this.f17037b = new C1953a[20];
        this.f17039d = new float[20];
        this.f17040e = new float[20];
        this.f17041f = new float[3];
        return;
    L7:
        throw new f();
    L8:
        r02 = 3;
        goto L9
    }

    public final void a(float r42, long r52) {
        int r02 = (this.f17038c + 1) % 20;
        this.f17038c = r02;
        C1953a[] r12 = this.f17037b;
        C1953a r22 = r12[r02];
        if (r22 != null) goto L5;
        C1953a r23 = new C1953a();
        r23.f17034a = r52;
        r23.f17035b = r42;
        r12[r02] = r23;
        return;
    L5:
        r22.f17034a = r52;
        r22.f17035b = r42;
    }

    public final float b(float r18) {
        float r22 = 0.0f;
        if (r18 <= 0.0f) goto L59;
        int r32 = this.f17038c;
        C1953a[] r42 = this.f17037b;
        C1953a r52 = r42[r32];
        if (r52 != null) goto L7;
        float r33 = 0.0f;
    L49:
        if (r22 == r33) goto L71;
        if (Float.isNaN(r22) == true) goto L71;
        if (r22 <= r33) goto L58;
        return AbstractC0984a.s(r22, r18);
    L58:
        return AbstractC0984a.p(r22, -r18);
    L71:
        return r33;
    L7:
        int r6 = 0;
        C1953a r7 = r52;
    L8:
        C1953a r8 = r42[r32];
        float[] r10 = this.f17039d;
        float[] r11 = this.f17040e;
        if (r8 == null) goto L25;
        long r12 = r52.f17034a;
        long r14 = r8.f17034a;
        float r122 = r12 - r14;
        int r16 = r32;
        float r23 = Math.abs(r14 - r7.f17034a);
        if (r122 > 100.0f) goto L25;
        if (r23 > 40.0f) goto L25;
        r10[r6] = r8.f17035b;
        r11[r6] = -r122;
        if (r16 != 0) goto L19;
        int r34 = 20;
    L20:
        r32 = r34 - 1;
        r6 = r6 + 1;
        if (r6 >= 20) goto L25;
        r7 = r8;
        goto L8
    L19:
        r34 = r16;
    L25:
        if (r6 < this.f17036a) goto L47;
        int r24 = AbstractC1756i.e(1);
        if (r24 == 0) goto L61;
        if (r24 != 1) goto L41;
        int r62 = r6 - 1;
        float r25 = r11[r62];
        int r35 = r62;
        float r43 = 0.0f;
    L31:
        if (r35 <= 0) goto L39;
        int r72 = r35 - 1;
        float r82 = r11[r72];
        if (r25 == r82) goto L38;
        float r9 = (r10[r35] - r10[r72]) / (r25 - r82);
        float r26 = Math.signum(r43);
        float r73 = Math.abs(r43);
        r43 = r43 + (Math.abs(r9) * (r9 - (r26 * ((float) Math.sqrt(r73 * 2)))));
        if (r35 != r62) goto L38;
        r43 = r43 * 0.5f;
    L38:
        r35 = r35 - 1;
        r25 = r82;
        goto L31
    L39:
        float r27 = Math.signum(r43);
        float r44 = Math.abs(r43);
        float r28 = r27 * ((float) Math.sqrt(r44 * 2));
    L45:
        r22 = r28 * 1000;
    L46:
        r33 = 0.0f;
        goto L49
    L41:
        throw new f();
    L61:
        float[] r29 = this.f17041f;     // Catch: IllegalArgumentException -> L44
        x0.d(r11, r10, r6, r29);     // Catch: IllegalArgumentException -> L44
        r28 = r29[1];     // Catch: IllegalArgumentException -> L44
    L44:
        r28 = 0.0f;
        goto L45
    L47:
        r22 = 0.0f;
        goto L46
    L59:
        D5.b.P("maximumVelocity should be a positive value. You specified=" + r18);
        throw null;
    }
}
