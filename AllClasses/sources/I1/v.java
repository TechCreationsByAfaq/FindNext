package I1;

import T3.A;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class v extends SpannableStringBuilder {

    /* renamed from: a, reason: collision with root package name */
    public final Class f2982a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f2983b;

    public v(Class r12, CharSequence r22) {
        super(r22);
        this.f2983b = new ArrayList();
        A.q(r12, "watcherClass cannot be null");
        this.f2982a = r12;
    }

    public final void a() {
        int r02 = 0;
    L3:
        ArrayList r12 = this.f2983b;
        if (r02 >= r12.size()) goto L6;
        ((u) r12.get(r02)).f2981b.incrementAndGet();
        r02 = r02 + 1;
        goto L3
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence r12) {
        super.append(r12);
        return this;
    }

    public final void b() {
        e();
        int r12 = 0;
    L3:
        ArrayList r22 = this.f2983b;
        if (r12 >= r22.size()) goto L6;
        ((u) r22.get(r12)).onTextChanged(this, 0, length(), length());
        r12 = r12 + 1;
        goto L3
    }

    public final u c(Object r42) {
        int r02 = 0;
    L3:
        ArrayList r12 = this.f2983b;
        if (r02 >= r12.size()) goto L9;
        u r13 = (u) r12.get(r02);
        if (r13.f2980a == r42) goto L7;
        r02 = r02 + 1;
        goto L3
    L7:
        return r13;
    L9:
        return null;
    }

    public final boolean d(Object r22) {
        if (r22 == null) goto L6;
        Class<?> r23 = r22.getClass();
        if (this.f2982a != r23) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable delete(int r12, int r22) {
        super.delete(r12, r22);
        return this;
    }

    public final void e() {
        int r02 = 0;
    L3:
        ArrayList r12 = this.f2983b;
        if (r02 >= r12.size()) goto L6;
        ((u) r12.get(r02)).f2981b.decrementAndGet();
        r02 = r02 + 1;
        goto L3
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object r22) {
        if (d(r22) == false) goto L8;
        u r02 = c(r22);
        if (r02 == null) goto L8;
        r22 = r02;
    L8:
        return super.getSpanEnd(r22);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object r22) {
        if (d(r22) == false) goto L8;
        u r02 = c(r22);
        if (r02 == null) goto L8;
        r22 = r02;
    L8:
        return super.getSpanFlags(r22);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object r22) {
        if (d(r22) == false) goto L8;
        u r02 = c(r22);
        if (r02 == null) goto L8;
        r22 = r02;
    L8:
        return super.getSpanStart(r22);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final Object[] getSpans(int r22, int r32, Class r42) {
        if (this.f2982a != r42) goto L10;
        u[] r23 = (u[]) super.getSpans(r22, r32, u.class);
        Object[] r33 = (Object[]) Array.newInstance(r42, r23.length);
        int r43 = 0;
    L6:
        if (r43 >= r23.length) goto L8;
        r33[r43] = r23[r43].f2980a;
        r43 = r43 + 1;
        goto L6
    L8:
        return r33;
    L10:
        return super.getSpans(r22, r32, r42);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int r12, CharSequence r22) {
        super.insert(r12, r22);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int r22, int r32, Class r42) {
        if (r42 != null) goto L4;
    L5:
        r42 = u.class;
    L7:
        return super.nextSpanTransition(r22, r32, r42);
    L4:
        if (this.f2982a != r42) goto L7;
        goto L5
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object r22) {
        if (d(r22) == false) goto L7;
        u r02 = c(r22);
        if (r02 == null) goto L8;
        r22 = r02;
    L8:
        super.removeSpan(r22);
        if (r02 == null) goto L12;
        this.f2983b.remove(r02);
        return;
    L12:
        return;
    L7:
        r02 = null;
        goto L8
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int r12, int r22, CharSequence r32) {
        replace(r12, r22, r32);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object r22, int r32, int r42, int r52) {
        if (d(r22) == false) goto L5;
        u r02 = new u(r22);
        this.f2983b.add(r02);
        r22 = r02;
    L5:
        super.setSpan(r22, r32, r42, r52);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final CharSequence subSequence(int r32, int r42) {
        return new v(this.f2982a, this, r32, r42);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence r12) {
        super.append(r12);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder delete(int r12, int r22) {
        super.delete(r12, r22);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int r12, CharSequence r22) {
        super.insert(r12, r22);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int r12, int r22, CharSequence r32, int r42, int r52) {
        replace(r12, r22, r32, r42, r52);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence r12) {
        super.append(r12);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int r12, CharSequence r22, int r32, int r42) {
        super.insert(r12, r22, r32, r42);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int r12, int r22, CharSequence r32) {
        a();
        super.replace(r12, r22, r32);
        e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(char r12) {
        super.append(r12);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int r12, CharSequence r22, int r32, int r42) {
        super.insert(r12, r22, r32, r42);
        return this;
    }

    public v(Class r12, v r22, int r32, int r42) {
        super(r22, r32, r42);
        this.f2983b = new ArrayList();
        A.q(r12, "watcherClass cannot be null");
        this.f2982a = r12;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(char r12) {
        super.append(r12);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(char r12) {
        super.append(r12);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int r12, int r22, CharSequence r32, int r42, int r52) {
        a();
        super.replace(r12, r22, r32, r42, r52);
        e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence r12, int r22, int r32) {
        super.append(r12, r22, r32);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence r12, int r22, int r32) {
        super.append(r12, r22, r32);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence r12, int r22, int r32) {
        super.append(r12, r22, r32);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence r12, Object r22, int r32) {
        super.append(r12, r22, r32);
        return this;
    }
}
