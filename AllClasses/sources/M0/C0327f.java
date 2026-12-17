package M0;

import java.util.ArrayList;
import java.util.List;
import p5.AbstractC1545k;
import p5.C1553s;

/* renamed from: M0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0327f implements CharSequence {

    /* renamed from: a, reason: collision with root package name */
    public final String f3739a;

    /* renamed from: b, reason: collision with root package name */
    public final List f3740b;

    /* renamed from: c, reason: collision with root package name */
    public final List f3741c;

    /* renamed from: d, reason: collision with root package name */
    public final List f3742d;

    static {
        I.v r02 = A.f3655a;
    }

    public C0327f(String r32, List r42, List r52, List r6) {
        this.f3739a = r32;
        this.f3740b = r42;
        this.f3741c = r52;
        this.f3742d = r6;
        if (r52 == null) goto L15;
        List r33 = AbstractC1545k.E0(r52, new C0326e());
        int r43 = r33.size();
        int r53 = -1;
        int r62 = 0;
    L5:
        if (r62 >= r43) goto L19;
        C0325d r02 = (C0325d) r33.get(r62);
        if (r02.f3736b < r53) goto L14;
        int r54 = this.f3739a.length();
        int r12 = r02.f3737c;
        if (r12 > r54) goto L12;
        r62 = r62 + 1;
        r53 = r12;
        goto L5
    L12:
        throw new IllegalArgumentException(("ParagraphStyle range [" + r02.f3736b + ", " + r12 + ") is out of boundary").toString());
    L14:
        throw new IllegalArgumentException("ParagraphStyle should not overlap");
    L19:
        return;
    }

    public final List a() {
        List r02 = this.f3740b;
        if (r02 == null) goto L5;
        return r02;
    L5:
        return C1553s.f14914a;
    }

    public final C0327f b(int r6, int r7) {
        if (r6 > r7) goto L11;
        String r02 = this.f3739a;
        if (r6 == 0) goto L6;
    L8:
        String r03 = r02.substring(r6, r7);
        kotlin.jvm.internal.l.f(r03, "this as java.lang.String…ing(startIndex, endIndex)");
        return new C0327f(r03, AbstractC0328g.a(this.f3740b, r6, r7), AbstractC0328g.a(this.f3741c, r6, r7), AbstractC0328g.a(this.f3742d, r6, r7));
    L6:
        if (r7 != r02.length()) goto L8;
        return this;
    L11:
        throw new IllegalArgumentException(("start (" + r6 + ") should be less or equal to end (" + r7 + ')').toString());
    }

    @Override // java.lang.CharSequence
    public final char charAt(int r22) {
        return this.f3739a.charAt(r22);
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof C0327f) == true) goto L8;
        return false;
    L8:
        C0327f r53 = (C0327f) r52;
        String r12 = r53.f3739a;
        if (kotlin.jvm.internal.l.c(this.f3739a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f3740b, r53.f3740b) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f3741c, r53.f3741c) == true) goto L18;
        return false;
    L18:
        if (kotlin.jvm.internal.l.c(this.f3742d, r53.f3742d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f3739a.hashCode() * 31;
        int r12 = 0;
        List r22 = this.f3740b;
        if (r22 == null) goto L5;
        int r23 = r22.hashCode();
    L6:
        int r03 = (r02 + r23) * 31;
        List r24 = this.f3741c;
        if (r24 == null) goto L9;
        int r25 = r24.hashCode();
    L10:
        int r04 = (r03 + r25) * 31;
        List r26 = this.f3742d;
        if (r26 == null) goto L14;
        r12 = r26.hashCode();
    L14:
        return r04 + r12;
    L9:
        r25 = 0;
        goto L10
    L5:
        r23 = 0;
        goto L6
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f3739a.length();
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ /* synthetic */ CharSequence subSequence(int r12, int r22) {
        return b(r12, r22);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f3739a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [p5.s] */
    public C0327f(int r22, String r32, ArrayList r42) {
        int r23 = r22 & 2;
        ?? r02 = C1553s.f14914a;
        if (r23 == 0) goto L6;
        r42 = r02;
    L6:
        if (r42.isEmpty() == false) goto L8;
        r42 = null;
    L8:
        this(r32, r42, null, null);
    }
}
