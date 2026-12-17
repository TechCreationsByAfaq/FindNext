package N0;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f4084a;

    /* renamed from: b, reason: collision with root package name */
    public final TextPaint f4085b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4086c;

    /* renamed from: d, reason: collision with root package name */
    public float f4087d;

    /* renamed from: e, reason: collision with root package name */
    public float f4088e;

    /* renamed from: f, reason: collision with root package name */
    public BoringLayout.Metrics f4089f;
    public boolean g;

    public n(CharSequence r12, TextPaint r22, int r32) {
        this.f4084a = r12;
        this.f4085b = r22;
        this.f4086c = r32;
        this.f4087d = Float.NaN;
        this.f4088e = Float.NaN;
    }

    public final BoringLayout.Metrics a() {
        if (this.g == true) goto L10;
        TextDirectionHeuristic r02 = z.a(this.f4086c);
        int r12 = Build.VERSION.SDK_INT;
        CharSequence r32 = this.f4084a;
        TextPaint r42 = this.f4085b;
        if (r12 < 33) goto L7;
        BoringLayout.Metrics r03 = c.b(r32, r42, r02);
    L8:
        this.f4089f = r03;
        this.g = true;
        goto L10
    L7:
        r03 = d.b(r32, r42, r02);
    L10:
        return this.f4089f;
    }

    public final float b() {
        if (Float.isNaN(this.f4087d) == false) goto L27;
        BoringLayout.Metrics r02 = a();
        if (r02 == null) goto L8;
        int r03 = r02.width;
    L9:
        float r04 = r03;
        TextPaint r32 = this.f4085b;
        CharSequence r42 = this.f4084a;
        if (r04 >= 0.0f) goto L13;
        r04 = (float) Math.ceil(Layout.getDesiredWidth(r42, 0, r42.length(), r32));
    L13:
        if (r04 != 0.0f) goto L16;
    L25:
        this.f4087d = r04;
        return r04;
    L16:
        if ((r42 instanceof Spanned) == false) goto L22;
        Spanned r43 = (Spanned) r42;
        if (t.e(r43, P0.f.class) == false) goto L20;
    L24:
        r04 = r04 + 0.5f;
        goto L25
    L20:
        if (t.e(r43, P0.e.class) == true) goto L24;
    L22:
        if (r32.getLetterSpacing() != 0.0f) goto L24;
    L8:
        r03 = -1;
        goto L9
    L27:
        return this.f4087d;
    }
}
