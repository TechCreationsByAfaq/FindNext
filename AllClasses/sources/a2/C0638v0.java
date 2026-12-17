package a2;

import A.AbstractC0028w;
import android.os.SystemClock;
import d4.AbstractC0984a;
import java.util.regex.Pattern;
import p5.AbstractC1546l;

/* renamed from: a2.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0638v0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f8633a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8634b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8635c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8636d;

    /* renamed from: e, reason: collision with root package name */
    public final String f8637e;

    /* renamed from: f, reason: collision with root package name */
    public final long f8638f;

    public C0638v0(String r11, String r12, int r13, int r14, String r15) {
        long r6 = (r14 * 60000) + SystemClock.elapsedRealtime();
        kotlin.jvm.internal.l.g(r11, "uid");
        kotlin.jvm.internal.l.g(r12, "circle");
        this.f8633a = r11;
        this.f8634b = r12;
        this.f8635c = r13;
        this.f8636d = r14;
        this.f8637e = r15;
        this.f8638f = r6;
        if (AbstractC1546l.e0(new Integer[]{15, 30, 60}).contains(Integer.valueOf(r13)) == false) goto L14;
        if (AbstractC1546l.e0(new Integer[]{15, 60, 480}).contains(Integer.valueOf(r14)) == false) goto L14;
        if (r15 == null) goto L12;
        Pattern r112 = Pattern.compile("[+][1-9][0-9]{7,14}");
        kotlin.jvm.internal.l.f(r112, "compile(...)");
        if (r112.matcher(r15).matches() == false) goto L11;
        return;
    L11:
        throw new IllegalArgumentException("Failed requirement.");
    L12:
        return;
    L14:
        throw new IllegalArgumentException("Failed requirement.");
    }

    public final long a() {
        return AbstractC0984a.q(this.f8638f - SystemClock.elapsedRealtime(), 0);
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C0638v0) == true) goto L8;
        return false;
    L8:
        C0638v0 r82 = (C0638v0) r8;
        String r12 = r82.f8633a;
        if (kotlin.jvm.internal.l.c(this.f8633a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f8634b, r82.f8634b) == true) goto L15;
        return false;
    L15:
        if (this.f8635c == r82.f8635c) goto L18;
        return false;
    L18:
        if (this.f8636d == r82.f8636d) goto L21;
        return false;
    L21:
        if (kotlin.jvm.internal.l.c(this.f8637e, r82.f8637e) == true) goto L24;
        return false;
    L24:
        if (this.f8638f == r82.f8638f) goto L26;
        return false;
    L26:
        return true;
    }

    public final int hashCode() {
        int r02 = (((AbstractC0028w.m(this.f8633a.hashCode() * 31, 31, this.f8634b) + this.f8635c) * 31) + this.f8636d) * 31;
        String r22 = this.f8637e;
        if (r22 != null) goto L5;
        int r23 = 0;
    L6:
        int r03 = (r02 + r23) * 31;
        long r24 = this.f8638f;
        return r03 + ((int) (r24 ^ (r24 >>> 32)));
    L5:
        r23 = r22.hashCode();
        goto L6
    }

    public final String toString() {
        return "LiveSession(uid=" + this.f8633a + ", circle=" + this.f8634b + ", interval=" + this.f8635c + ", minutes=" + this.f8636d + ", number=" + this.f8637e + ", until=" + this.f8638f + ")";
    }
}
