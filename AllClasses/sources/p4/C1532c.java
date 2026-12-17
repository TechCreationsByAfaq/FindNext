package p4;

import A.AbstractC0028w;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.l;
import o5.InterfaceC1501a;
import q4.C1580e;
import q4.EnumC1578c;

@InterfaceC1501a
/* renamed from: p4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1532c {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("begin")
    private final long f14886a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("end")
    private final Long f14887b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("id")
    private final String f14888c;

    /* renamed from: d, reason: collision with root package name */
    @SerializedName("type")
    private final EnumC1578c f14889d;

    /* renamed from: e, reason: collision with root package name */
    @SerializedName("loaded")
    private final Boolean f14890e;

    /* renamed from: f, reason: collision with root package name */
    @SerializedName("tile-id")
    private final C1580e f14891f;

    public C1532c(long r22, Long r42, String r52, EnumC1578c r6, Boolean r7, C1580e r8) {
        l.g(r6, "type");
        this.f14886a = r22;
        this.f14887b = r42;
        this.f14888c = r52;
        this.f14889d = r6;
        this.f14890e = r7;
        this.f14891f = r8;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1532c) == true) goto L8;
        return false;
    L8:
        C1532c r82 = (C1532c) r8;
        if (this.f14886a == r82.f14886a) goto L12;
        return false;
    L12:
        if (l.c(this.f14887b, r82.f14887b) == true) goto L15;
        return false;
    L15:
        if (l.c(this.f14888c, r82.f14888c) == true) goto L18;
        return false;
    L18:
        if (this.f14889d == r82.f14889d) goto L21;
        return false;
    L21:
        if (l.c(this.f14890e, r82.f14890e) == true) goto L24;
        return false;
    L24:
        if (l.c(this.f14891f, r82.f14891f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public final int hashCode() {
        long r02 = this.f14886a;
        int r03 = ((int) (r02 ^ (r02 >>> 32))) * 31;
        Long r22 = this.f14887b;
        int r32 = 0;
        if (r22 != null) goto L5;
        int r23 = 0;
    L6:
        int r24 = (this.f14889d.hashCode() + AbstractC0028w.m((r03 + r23) * 31, 31, this.f14888c)) * 31;
        Boolean r04 = this.f14890e;
        if (r04 != null) goto L9;
        int r05 = 0;
    L10:
        int r25 = (r24 + r05) * 31;
        C1580e r06 = this.f14891f;
        if (r06 == null) goto L15;
        r32 = r06.hashCode();
    L15:
        return r25 + r32;
    L9:
        r05 = r04.hashCode();
        goto L10
    L5:
        r23 = r22.hashCode();
        goto L6
    }

    public final String toString() {
        return "SourceDataLoadedEventData(begin=" + this.f14886a + ", end=" + this.f14887b + ", id=" + this.f14888c + ", type=" + this.f14889d + ", loaded=" + this.f14890e + ", tileID=" + this.f14891f + ')';
    }
}
