package p1;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import i.AbstractC1162k;
import java.util.Objects;
import l0.AbstractC1295x;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final TextPaint f14867a;

    /* renamed from: b, reason: collision with root package name */
    public final TextDirectionHeuristic f14868b;

    /* renamed from: c, reason: collision with root package name */
    public final int f14869c;

    /* renamed from: d, reason: collision with root package name */
    public final int f14870d;

    public d(TextPaint r32, TextDirectionHeuristic r42, int r52, int r6) {
        if (Build.VERSION.SDK_INT < 29) goto L5;
        G2.d.o(G2.d.h(G2.d.A(G2.d.g(G2.d.i(r32), r52), r6), r42));
    L5:
        this.f14867a = r32;
        this.f14868b = r42;
        this.f14869c = r52;
        this.f14870d = r6;
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof d) == true) goto L8;
        return false;
    L8:
        d r82 = (d) r8;
        int r12 = Build.VERSION.SDK_INT;
        int r32 = r82.f14869c;
        if (this.f14869c == r32) goto L12;
    L47:
        return false;
    L12:
        if (this.f14870d != r82.f14870d) goto L47;
        TextPaint r33 = this.f14867a;
        float r42 = r33.getTextSize();
        TextPaint r52 = r82.f14867a;
        if (r42 != r52.getTextSize()) goto L47;
        if (r33.getTextScaleX() != r52.getTextScaleX()) goto L47;
        if (r33.getTextSkewX() != r52.getTextSkewX()) goto L47;
        if (r33.getLetterSpacing() != r52.getLetterSpacing()) goto L47;
        if (TextUtils.equals(r33.getFontFeatureSettings(), r52.getFontFeatureSettings()) == false) goto L47;
        if (r33.getFlags() != r52.getFlags()) goto L47;
        if (r12 < 24) goto L38;
        if (AbstractC1162k.n(AbstractC1162k.e(r33), AbstractC1162k.e(r52)) == false) goto L47;
    L41:
        if (r33.getTypeface() != null) goto L46;
        if (r52.getTypeface() != null) goto L47;
    L49:
        if (this.f14868b != r82.f14868b) goto L52;
        return true;
    L52:
        return false;
    L46:
        if (r33.getTypeface().equals(r52.getTypeface()) == true) goto L49;
    L38:
        if (r33.getTextLocale().equals(r52.getTextLocale()) == true) goto L41;
        goto L47
    }

    public final int hashCode() {
        TextDirectionHeuristic r13 = this.f14868b;
        int r14 = Build.VERSION.SDK_INT;
        int r12 = this.f14870d;
        int r22 = this.f14869c;
        TextPaint r32 = this.f14867a;
        if (r14 < 24) goto L7;
        return Objects.hash(new Object[]{Float.valueOf(r32.getTextSize()), Float.valueOf(r32.getTextScaleX()), Float.valueOf(r32.getTextSkewX()), Float.valueOf(r32.getLetterSpacing()), Integer.valueOf(r32.getFlags()), AbstractC1162k.e(r32), r32.getTypeface(), Boolean.valueOf(r32.isElegantTextHeight()), r13, Integer.valueOf(r22), Integer.valueOf(r12)});
    L7:
        return Objects.hash(new Object[]{Float.valueOf(r32.getTextSize()), Float.valueOf(r32.getTextScaleX()), Float.valueOf(r32.getTextSkewX()), Float.valueOf(r32.getLetterSpacing()), Integer.valueOf(r32.getFlags()), r32.getTextLocale(), r32.getTypeface(), Boolean.valueOf(r32.isElegantTextHeight()), r13, Integer.valueOf(r22), Integer.valueOf(r12)});
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("{");
        StringBuilder r12 = new StringBuilder("textSize=");
        TextPaint r22 = this.f14867a;
        r12.append(r22.getTextSize());
        r02.append(r12.toString());
        r02.append(", textScaleX=" + r22.getTextScaleX());
        r02.append(", textSkewX=" + r22.getTextSkewX());
        int r13 = Build.VERSION.SDK_INT;
        r02.append(", letterSpacing=" + r22.getLetterSpacing());
        r02.append(", elegantTextHeight=" + r22.isElegantTextHeight());
        if (r13 < 24) goto L5;
        r02.append(", textLocale=" + AbstractC1162k.e(r22));
    L6:
        r02.append(", typeface=" + r22.getTypeface());
        if (r13 < 26) goto L9;
        r02.append(", variationSettings=" + AbstractC1295x.d(r22));
    L9:
        r02.append(", textDir=" + this.f14868b);
        r02.append(", breakStrategy=" + this.f14869c);
        r02.append(", hyphenationFrequency=" + this.f14870d);
        r02.append("}");
        return r02.toString();
    L5:
        r02.append(", textLocale=" + r22.getTextLocale());
        goto L6
    }

    public d(PrecomputedText.Params r22) {
        this.f14867a = G2.d.k(r22);
        this.f14868b = G2.d.j(r22);
        this.f14869c = G2.d.a(r22);
        this.f14870d = G2.d.z(r22);
    }
}
