package p4;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.l;
import o5.InterfaceC1501a;
import q4.EnumC1577b;

@InterfaceC1501a
/* renamed from: p4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1531b {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("begin")
    private final long f14881a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("end")
    private final Long f14882b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("render-mode")
    private final EnumC1577b f14883c;

    /* renamed from: d, reason: collision with root package name */
    @SerializedName("needs-repaint")
    private final boolean f14884d;

    /* renamed from: e, reason: collision with root package name */
    @SerializedName("placement-changed")
    private final boolean f14885e;

    public C1531b(long r22, Long r42, EnumC1577b r52, boolean r6, boolean r7) {
        l.g(r52, "renderMode");
        this.f14881a = r22;
        this.f14882b = r42;
        this.f14883c = r52;
        this.f14884d = r6;
        this.f14885e = r7;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1531b) == true) goto L8;
        return false;
    L8:
        C1531b r82 = (C1531b) r8;
        if (this.f14881a == r82.f14881a) goto L12;
        return false;
    L12:
        if (l.c(this.f14882b, r82.f14882b) == true) goto L15;
        return false;
    L15:
        if (this.f14883c == r82.f14883c) goto L18;
        return false;
    L18:
        if (this.f14884d == r82.f14884d) goto L21;
        return false;
    L21:
        if (this.f14885e == r82.f14885e) goto L23;
        return false;
    L23:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        long r02 = this.f14881a;
        int r03 = ((int) (r02 ^ (r02 >>> 32))) * 31;
        Long r12 = this.f14882b;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        int r14 = (this.f14883c.hashCode() + ((r03 + r13) * 31)) * 31;
        boolean r04 = this.f14884d;
        int r22 = 1;
        int r05 = r04;
        if (r04 == 0) goto L9;
        r05 = 1;
    L9:
        int r15 = (r14 + r05) * 31;
        boolean r06 = this.f14885e;
        if (r06 == true) goto L14;
        r22 = r06 ? 1 : 0;
    L14:
        return r15 + r22;
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    public final String toString() {
        return "RenderFrameFinishedEventData(begin=" + this.f14881a + ", end=" + this.f14882b + ", renderMode=" + this.f14883c + ", needsRepaint=" + this.f14884d + ", placementChanged=" + this.f14885e + ')';
    }
}
