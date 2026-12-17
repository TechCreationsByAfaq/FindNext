package N0;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f4091a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4092b;

    /* renamed from: c, reason: collision with root package name */
    public final TextPaint f4093c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4094d;

    /* renamed from: e, reason: collision with root package name */
    public final TextDirectionHeuristic f4095e;

    /* renamed from: f, reason: collision with root package name */
    public final Layout.Alignment f4096f;
    public final int g;

    /* renamed from: h, reason: collision with root package name */
    public final TextUtils.TruncateAt f4097h;

    /* renamed from: i, reason: collision with root package name */
    public final int f4098i;
    public final int j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f4099k;

    /* renamed from: l, reason: collision with root package name */
    public final int f4100l;

    /* renamed from: m, reason: collision with root package name */
    public final int f4101m;

    /* renamed from: n, reason: collision with root package name */
    public final int f4102n;

    /* renamed from: o, reason: collision with root package name */
    public final int f4103o;

    public v(CharSequence r8, int r9, TextPaint r10, int r11, TextDirectionHeuristic r12, Layout.Alignment r13, int r14, TextUtils.TruncateAt r15, int r16, int r17, boolean r18, int r19, int r20, int r21, int r22) {
        this.f4091a = r8;
        this.f4092b = r9;
        this.f4093c = r10;
        this.f4094d = r11;
        this.f4095e = r12;
        this.f4096f = r13;
        this.g = r14;
        this.f4097h = r15;
        this.f4098i = r16;
        this.j = r17;
        this.f4099k = r18;
        this.f4100l = r19;
        this.f4101m = r20;
        this.f4102n = r21;
        this.f4103o = r22;
        if (r9 < 0) goto L20;
        int r52 = r8.length();
        if (r9 < 0) goto L18;
        if (r9 > r52) goto L18;
        if (r14 < 0) goto L16;
        if (r11 < 0) goto L14;
        if (r16 < 0) goto L12;
        return;
    L12:
        throw new IllegalArgumentException("invalid ellipsizedWidth value");
    L14:
        throw new IllegalArgumentException("invalid width value");
    L16:
        throw new IllegalArgumentException("invalid maxLines value");
    L18:
        throw new IllegalArgumentException("invalid end value");
    L20:
        throw new IllegalArgumentException("invalid start value");
    }
}
