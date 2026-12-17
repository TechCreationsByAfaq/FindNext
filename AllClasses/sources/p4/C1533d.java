package p4;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.l;
import o5.InterfaceC1501a;
import q4.EnumC1579d;

@InterfaceC1501a
/* renamed from: p4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1533d {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("begin")
    private final long f14892a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("end")
    private final Long f14893b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("type")
    private final EnumC1579d f14894c;

    public C1533d(long r22, Long r42, EnumC1579d r52) {
        l.g(r52, "type");
        this.f14892a = r22;
        this.f14893b = r42;
        this.f14894c = r52;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1533d) == true) goto L8;
        return false;
    L8:
        C1533d r82 = (C1533d) r8;
        if (this.f14892a == r82.f14892a) goto L12;
        return false;
    L12:
        if (l.c(this.f14893b, r82.f14893b) == true) goto L15;
        return false;
    L15:
        if (this.f14894c == r82.f14894c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        long r02 = this.f14892a;
        int r03 = ((int) (r02 ^ (r02 >>> 32))) * 31;
        Long r12 = this.f14893b;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        int r04 = (r03 + r13) * 31;
        return this.f14894c.hashCode() + r04;
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    public final String toString() {
        return "StyleDataLoadedEventData(begin=" + this.f14892a + ", end=" + this.f14893b + ", type=" + this.f14894c + ')';
    }
}
