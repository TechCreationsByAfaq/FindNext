package P0;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* loaded from: classes.dex */
public final class h implements LineHeightSpan {

    /* renamed from: a, reason: collision with root package name */
    public final float f5547a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5548b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f5549c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f5550d;

    /* renamed from: e, reason: collision with root package name */
    public final float f5551e;

    /* renamed from: f, reason: collision with root package name */
    public int f5552f;
    public int g;

    /* renamed from: h, reason: collision with root package name */
    public int f5553h;

    /* renamed from: i, reason: collision with root package name */
    public int f5554i;
    public int j;

    /* renamed from: k, reason: collision with root package name */
    public int f5555k;

    public h(float r12, int r22, boolean r32, boolean r42, float r52) {
        this.f5547a = r12;
        this.f5548b = r22;
        this.f5549c = r32;
        this.f5550d = r42;
        this.f5551e = r52;
        this.f5552f = Integer.MIN_VALUE;
        this.g = Integer.MIN_VALUE;
        this.f5553h = Integer.MIN_VALUE;
        this.f5554i = Integer.MIN_VALUE;
        if (0.0f > r52) goto L8;
        if (r52 > 1.0f) goto L8;
        return;
    L8:
        if (r52 != (-1.0f)) goto L11;
        return;
    L11:
        throw new IllegalStateException("topRatio should be in [0..1] range or -1");
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence r52, int r6, int r7, int r8, int r9, Paint.FontMetricsInt r10) {
        int r53 = r10.descent;
        int r82 = r10.ascent;
        if ((r53 - r82) > 0) goto L5;
        return;
    L5:
        boolean r92 = false;
        if (r6 != 0) goto L8;
        boolean r62 = true;
    L10:
        if (r7 != this.f5548b) goto L12;
        r92 = true;
    L12:
        boolean r72 = this.f5550d;
        boolean r02 = this.f5549c;
        if (r62 == false) goto L19;
        if (r92 == false) goto L19;
        if (r02 == false) goto L19;
        if (r72 == false) goto L19;
        return;
    L19:
        if (this.f5552f != Integer.MIN_VALUE) goto L34;
        int r54 = r53 - r82;
        int r83 = (int) Math.ceil(this.f5547a);
        int r55 = r83 - r54;
        float r22 = this.f5551e;
        if (r22 != (-1.0f)) goto L23;
        r22 = Math.abs(r10.ascent) / (r10.descent - r10.ascent);
    L23:
        if (r55 > 0) goto L26;
        double r12 = Math.ceil(r55 * r22);
    L25:
        int r56 = (int) r12;
        int r13 = r10.descent;
        int r57 = r56 + r13;
        this.f5553h = r57;
        int r84 = r57 - r83;
        this.g = r84;
        if (r02 == false) goto L30;
        r84 = r10.ascent;
    L30:
        this.f5552f = r84;
        if (r72 == false) goto L33;
        r57 = r13;
    L33:
        this.f5554i = r57;
        this.j = r10.ascent - r84;
        this.f5555k = r57 - r13;
        goto L34
    L26:
        float r14 = 1.0f - r22;
        r12 = Math.ceil(r14 * r55);
    L34:
        if (r62 == false) goto L36;
        int r58 = this.f5552f;
    L37:
        r10.ascent = r58;
        if (r92 == false) goto L40;
        int r59 = this.f5554i;
    L41:
        r10.descent = r59;
        return;
    L40:
        r59 = this.f5553h;
        goto L41
    L36:
        r58 = this.g;
        goto L37
    L8:
        r62 = false;
        goto L10
    }
}
