package q4;

import com.google.gson.annotations.SerializedName;
import o5.InterfaceC1501a;

@InterfaceC1501a
/* renamed from: q4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1580e {

    /* renamed from: a, reason: collision with root package name */
    @SerializedName("z")
    private final long f14970a;

    /* renamed from: b, reason: collision with root package name */
    @SerializedName("x")
    private final long f14971b;

    /* renamed from: c, reason: collision with root package name */
    @SerializedName("y")
    private final long f14972c;

    public C1580e(long r12, long r32, long r52) {
        this.f14970a = r12;
        this.f14971b = r32;
        this.f14972c = r52;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C1580e) == true) goto L8;
        return false;
    L8:
        C1580e r82 = (C1580e) r8;
        if (this.f14970a == r82.f14970a) goto L12;
        return false;
    L12:
        if (this.f14971b == r82.f14971b) goto L15;
        return false;
    L15:
        if (this.f14972c == r82.f14972c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        long r02 = this.f14970a;
        int r03 = ((int) (r02 ^ (r02 >>> 32))) * 31;
        long r32 = this.f14971b;
        int r04 = (r03 + ((int) (r32 ^ (r32 >>> 32)))) * 31;
        long r33 = this.f14972c;
        return r04 + ((int) ((r33 >>> 32) ^ r33));
    }

    public final String toString() {
        return "TileID(zoom=" + this.f14970a + ", x=" + this.f14971b + ", y=" + this.f14972c + ')';
    }
}
