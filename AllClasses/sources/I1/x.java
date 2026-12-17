package I1;

import B3.C0092q;
import T3.A;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public final class x extends ReplacementSpan {

    /* renamed from: a, reason: collision with root package name */
    public final Paint.FontMetricsInt f2988a;

    /* renamed from: b, reason: collision with root package name */
    public final w f2989b;

    /* renamed from: c, reason: collision with root package name */
    public short f2990c;

    /* renamed from: d, reason: collision with root package name */
    public float f2991d;

    /* renamed from: e, reason: collision with root package name */
    public TextPaint f2992e;

    public x(w r22) {
        this.f2988a = new Paint.FontMetricsInt();
        this.f2990c = -1;
        this.f2991d = 1.0f;
        A.q(r22, "rasterizer cannot be null");
        this.f2989b = r22;
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas r14, CharSequence r15, int r16, int r17, float r18, int r19, int r20, int r21, Paint r22) {
        Paint r23 = r22;
        TextPaint r42 = null;
        if ((r15 instanceof Spanned) == false) goto L22;
        CharacterStyle[] r12 = (CharacterStyle[]) ((Spanned) r15).getSpans(r16, r17, CharacterStyle.class);
        if (r12.length == 0) goto L19;
        int r6 = 0;
        if (r12.length == 1) goto L9;
    L11:
        TextPaint r32 = this.f2992e;
        if (r32 != null) goto L14;
        r32 = new TextPaint();
        this.f2992e = r32;
    L14:
        r42 = r32;
        r42.set(r23);
    L16:
        if (r6 >= r12.length) goto L24;
        r12[r6].updateDrawState(r42);
        r6 = r6 + 1;
    L24:
        if (r42 != null) goto L26;
    L28:
        j.a().getClass();
        float r10 = r20;
        if (r42 == null) goto L31;
        r23 = r42;
    L31:
        w r13 = this.f2989b;
        C0092q r33 = r13.f2986b;
        Typeface r43 = (Typeface) r33.f651e;
        Typeface r122 = r23.getTypeface();
        r23.setTypeface(r43);
        r14.drawText((char[]) r33.f648b, r13.f2985a * 2, 2, r18, r10, r23);
        r23.setTypeface(r122);
        return;
    L26:
        if (r42.bgColor == 0) goto L28;
        int r110 = r42.getColor();
        Paint.Style r34 = r42.getStyle();
        r42.setColor(r42.bgColor);
        r42.setStyle(Paint.Style.FILL);
        r14.drawRect(r18, r19, r18 + this.f2990c, r21, r42);
        r42.setStyle(r34);
        r42.setColor(r110);
        goto L28
    L9:
        if (r12[0] != this) goto L11;
    L19:
        if ((r23 instanceof TextPaint) == false) goto L24;
        r42 = (TextPaint) r23;
        goto L24
    L22:
        if ((r23 instanceof TextPaint) == false) goto L24;
        r42 = (TextPaint) r23;
        goto L24
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint r52, CharSequence r6, int r7, int r8, Paint.FontMetricsInt r9) {
        Paint.FontMetricsInt r62 = this.f2988a;
        r52.getFontMetricsInt(r62);
        float r53 = Math.abs(r62.descent - r62.ascent) * 1.0f;
        w r72 = this.f2989b;
        J1.a r82 = r72.c();
        int r12 = r82.a(14);
        short r22 = 0;
        if (r12 == 0) goto L5;
        short r83 = ((ByteBuffer) r82.f3110d).getShort(r12 + r82.f3107a);
    L6:
        this.f2991d = r53 / r83;
        J1.a r54 = r72.c();
        int r84 = r54.a(14);
        if (r84 == 0) goto L9;
        ((ByteBuffer) r54.f3110d).getShort(r84 + r54.f3107a);
    L9:
        J1.a r55 = r72.c();
        int r73 = r55.a(12);
        if (r73 == 0) goto L12;
        r22 = ((ByteBuffer) r55.f3110d).getShort(r73 + r55.f3107a);
    L12:
        short r56 = (short) (r22 * this.f2991d);
        this.f2990c = r56;
        if (r9 == null) goto L15;
        r9.ascent = r62.ascent;
        r9.descent = r62.descent;
        r9.top = r62.top;
        r9.bottom = r62.bottom;
    L15:
        return r56;
    L5:
        r83 = 0;
        goto L6
    }
}
