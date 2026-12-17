package p4;

import A.AbstractC0028w;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.l;
import o5.InterfaceC1501a;
import q4.C1580e;
import q4.EnumC1576a;

@InterfaceC1501a
/* renamed from: p4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1530a {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("begin")
    private final long f14875a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("end")
    private final Long f14876b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("type")
    private final EnumC1576a f14877c;

    /* renamed from: d, reason: collision with root package name */
    @SerializedName("message")
    private final String f14878d;

    /* renamed from: e, reason: collision with root package name */
    @SerializedName("source-id")
    private final String f14879e;

    /* renamed from: f, reason: collision with root package name */
    @SerializedName("tile-id")
    private final C1580e f14880f;

    public C1530a(long r22, Long r42, EnumC1576a r52, String r6, String r7, C1580e r8) {
        l.g(r52, "type");
        this.f14875a = r22;
        this.f14876b = r42;
        this.f14877c = r52;
        this.f14878d = r6;
        this.f14879e = r7;
        this.f14880f = r8;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1530a) == true) goto L8;
        return false;
    L8:
        C1530a r82 = (C1530a) r8;
        if (this.f14875a == r82.f14875a) goto L12;
        return false;
    L12:
        if (l.c(this.f14876b, r82.f14876b) == true) goto L15;
        return false;
    L15:
        if (this.f14877c == r82.f14877c) goto L18;
        return false;
    L18:
        if (l.c(this.f14878d, r82.f14878d) == true) goto L21;
        return false;
    L21:
        if (l.c(this.f14879e, r82.f14879e) == true) goto L24;
        return false;
    L24:
        if (l.c(this.f14880f, r82.f14880f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public final int hashCode() {
        long r02 = this.f14875a;
        int r03 = ((int) (r02 ^ (r02 >>> 32))) * 31;
        Long r22 = this.f14876b;
        int r32 = 0;
        if (r22 != null) goto L5;
        int r23 = 0;
    L6:
        int r04 = AbstractC0028w.m((this.f14877c.hashCode() + ((r03 + r23) * 31)) * 31, 31, this.f14878d);
        String r24 = this.f14879e;
        if (r24 != null) goto L9;
        int r25 = 0;
    L10:
        int r05 = (r04 + r25) * 31;
        C1580e r12 = this.f14880f;
        if (r12 == null) goto L15;
        r32 = r12.hashCode();
    L15:
        return r05 + r32;
    L9:
        r25 = r24.hashCode();
        goto L10
    L5:
        r23 = r22.hashCode();
        goto L6
    }

    public final String toString() {
        return "MapLoadingErrorEventData(begin=" + this.f14875a + ", end=" + this.f14876b + ", type=" + this.f14877c + ", message=" + this.f14878d + ", sourceId=" + this.f14879e + ", tileId=" + this.f14880f + ')';
    }
}
