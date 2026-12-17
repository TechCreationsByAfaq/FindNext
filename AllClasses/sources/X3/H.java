package x3;

import B3.W;
import com.google.protobuf.AbstractC0911k;
import java.util.Objects;
import v3.C1824A;
import y3.C1975n;

/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public final C1824A f16874a;

    /* renamed from: b, reason: collision with root package name */
    public final int f16875b;

    /* renamed from: c, reason: collision with root package name */
    public final long f16876c;

    /* renamed from: d, reason: collision with root package name */
    public final n f16877d;

    /* renamed from: e, reason: collision with root package name */
    public final C1975n f16878e;

    /* renamed from: f, reason: collision with root package name */
    public final C1975n f16879f;
    public final AbstractC0911k g;

    /* renamed from: h, reason: collision with root package name */
    public final Integer f16880h;

    public H(C1824A r12, int r22, long r32, n r52, C1975n r6, C1975n r7, AbstractC0911k r8, Integer r9) {
        r12.getClass();
        this.f16874a = r12;
        this.f16875b = r22;
        this.f16876c = r32;
        this.f16879f = r7;
        this.f16877d = r52;
        r6.getClass();
        this.f16878e = r6;
        r8.getClass();
        this.g = r8;
        this.f16880h = r9;
    }

    public final H a(AbstractC0911k r12, C1975n r13) {
        C1975n r7 = this.f16879f;
        return new H(this.f16874a, this.f16875b, this.f16876c, this.f16877d, r13, r7, r12, null);
    }

    public final H b(long r12) {
        AbstractC0911k r8 = this.g;
        Integer r9 = this.f16880h;
        return new H(this.f16874a, this.f16875b, r12, this.f16877d, this.f16878e, this.f16879f, r8, r9);
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L29:
        return false;
    L8:
        if (H.class != r7.getClass()) goto L29;
        H r72 = (H) r7;
        if (this.f16874a.equals(r72.f16874a) == false) goto L28;
        if (this.f16875b != r72.f16875b) goto L28;
        if (this.f16876c != r72.f16876c) goto L28;
        if (this.f16877d.equals(r72.f16877d) == false) goto L28;
        if (this.f16878e.equals(r72.f16878e) == false) goto L28;
        if (this.f16879f.equals(r72.f16879f) == false) goto L28;
        if (this.g.equals(r72.g) == false) goto L28;
        if (Objects.equals(this.f16880h, r72.f16880h) == false) goto L28;
        return true;
    L28:
        return false;
    }

    public final int hashCode() {
        int r02 = ((((this.f16874a.hashCode() * 31) + this.f16875b) * 31) + ((int) this.f16876c)) * 31;
        int r12 = (this.f16877d.hashCode() + r02) * 31;
        int r03 = (this.f16878e.f17089a.hashCode() + r12) * 31;
        int r13 = (this.f16879f.f17089a.hashCode() + r03) * 31;
        int r04 = (this.g.hashCode() + r13) * 31;
        return Objects.hashCode(this.f16880h) + r04;
    }

    public final String toString() {
        return "TargetData{target=" + this.f16874a + ", targetId=" + this.f16875b + ", sequenceNumber=" + this.f16876c + ", purpose=" + this.f16877d + ", snapshotVersion=" + this.f16878e + ", lastLimboFreeSnapshotVersion=" + this.f16879f + ", resumeToken=" + this.g + ", expectedCount=" + this.f16880h + '}';
    }

    public H(C1824A r11, int r12, long r13, n r15) {
        C1975n r7 = C1975n.f17088b;
        this(r11, r12, r13, r15, r7, r7, W.f592s, null);
    }
}
