package P0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class i extends ReplacementSpan {

    /* renamed from: a, reason: collision with root package name */
    public Paint.FontMetricsInt f5556a;

    /* renamed from: b, reason: collision with root package name */
    public int f5557b;

    /* renamed from: c, reason: collision with root package name */
    public int f5558c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f5559d;

    public final Paint.FontMetricsInt a() {
        Paint.FontMetricsInt r02 = this.f5556a;
        if (r02 == null) goto L5;
        return r02;
    L5:
        l.l("fontMetrics");
        throw null;
    }

    public final int b() {
        if (this.f5559d == false) goto L7;
        return this.f5558c;
    L7:
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint r12, CharSequence r22, int r32, int r42, Paint.FontMetricsInt r52) {
        this.f5559d = true;
        r12.getTextSize();
        this.f5556a = r12.getFontMetricsInt();
        if (a().descent <= a().ascent) goto L17;
        this.f5557b = (int) Math.ceil(0.0f);
        this.f5558c = (int) Math.ceil(0.0f);
        if (r52 == null) goto L11;
        r52.ascent = a().ascent;
        r52.descent = a().descent;
        r52.leading = a().leading;
        if (r52.ascent <= (-b())) goto L9;
        r52.ascent = -b();
    L9:
        r52.top = Math.min(a().top, r52.ascent);
        r52.bottom = Math.max(a().bottom, r52.descent);
    L11:
        if (this.f5559d == false) goto L15;
        return this.f5557b;
    L15:
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    L17:
        throw new IllegalArgumentException("Invalid fontMetrics: line height can not be negative.");
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas r12, CharSequence r22, int r32, int r42, float r52, int r6, int r7, int r8, Paint r9) {
    }
}
