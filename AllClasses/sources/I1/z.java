package I1;

import B3.AbstractC0083h;
import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* loaded from: classes.dex */
public final class z implements Spannable {

    /* renamed from: a, reason: collision with root package name */
    public boolean f2993a;

    /* renamed from: b, reason: collision with root package name */
    public Spannable f2994b;

    public z(Spannable r22) {
        this.f2993a = false;
        this.f2994b = r22;
    }

    public final void a() {
        Spannable r02 = this.f2994b;
        if (this.f2993a == false) goto L5;
    L11:
        this.f2993a = true;
        return;
    L5:
        if (Build.VERSION.SDK_INT >= 28) goto L7;
        D3.f r12 = new D3.f(2);
    L9:
        if (r12.d(r02) == false) goto L11;
        this.f2994b = new SpannableString(r02);
        goto L11
    L7:
        r12 = new y(2);
        goto L9
    }

    @Override // java.lang.CharSequence
    public final char charAt(int r22) {
        return this.f2994b.charAt(r22);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return AbstractC0083h.C(this.f2994b);
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return AbstractC0083h.q(this.f2994b);
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object r22) {
        return this.f2994b.getSpanEnd(r22);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object r22) {
        return this.f2994b.getSpanFlags(r22);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object r22) {
        return this.f2994b.getSpanStart(r22);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int r22, int r32, Class r42) {
        return this.f2994b.getSpans(r22, r32, r42);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f2994b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int r22, int r32, Class r42) {
        return this.f2994b.nextSpanTransition(r22, r32, r42);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object r22) {
        a();
        this.f2994b.removeSpan(r22);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object r22, int r32, int r42, int r52) {
        a();
        this.f2994b.setSpan(r22, r32, r42, r52);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int r22, int r32) {
        return this.f2994b.subSequence(r22, r32);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f2994b.toString();
    }
}
