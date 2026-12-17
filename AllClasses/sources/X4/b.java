package X4;

import K5.g;
import S4.c;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f7319a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7320b;

    /* renamed from: c, reason: collision with root package name */
    public final float f7321c;

    /* renamed from: d, reason: collision with root package name */
    public final float f7322d;

    /* renamed from: e, reason: collision with root package name */
    public final float f7323e;

    /* renamed from: f, reason: collision with root package name */
    public final float f7324f;

    /* renamed from: l, reason: collision with root package name */
    public final int f7325l;

    /* renamed from: m, reason: collision with root package name */
    public final int f7326m;

    /* renamed from: n, reason: collision with root package name */
    public final int f7327n;

    /* renamed from: o, reason: collision with root package name */
    public final float f7328o;

    /* renamed from: p, reason: collision with root package name */
    public final float f7329p;

    /* renamed from: q, reason: collision with root package name */
    public final float f7330q;

    /* renamed from: r, reason: collision with root package name */
    public final float f7331r;

    /* renamed from: s, reason: collision with root package name */
    public final float f7332s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f7333t;

    /* renamed from: u, reason: collision with root package name */
    public final long f7334u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f7335v;

    /* renamed from: w, reason: collision with root package name */
    public final float f7336w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f7337x;

    static {
        CREATOR = new c(6);
    }

    public b(boolean r42, int r52, float r6, float r7, float r8, float r9, int r10, int r11, int r12, float r13, float r14, float r15, float r16, float r17, boolean r18, long r19, boolean r21, float r22, boolean r23) {
        this.f7319a = r42;
        this.f7320b = r52;
        this.f7321c = r6;
        this.f7322d = r7;
        this.f7323e = r8;
        this.f7324f = r9;
        this.f7325l = r10;
        this.f7326m = r11;
        this.f7327n = r12;
        this.f7328o = r13;
        this.f7329p = r14;
        this.f7330q = r15;
        this.f7331r = r16;
        this.f7332s = r17;
        this.f7333t = r18;
        this.f7334u = r19;
        this.f7335v = r21;
        this.f7336w = r22;
        this.f7337x = r23;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L5;
        return true;
    L5:
        if (r8 == null) goto L7;
        Class<?> r12 = r8.getClass();
    L9:
        if (b.class.equals(r12) == true) goto L11;
        return false;
    L11:
        l.e(r8, "null cannot be cast to non-null type com.mapbox.maps.plugin.scalebar.generated.ScaleBarSettings");
        b r82 = (b) r8;
        if (this.f7319a != r82.f7319a) goto L51;
        if (this.f7320b != r82.f7320b) goto L51;
        if (Float.compare(this.f7321c, r82.f7321c) != 0) goto L51;
        if (Float.compare(this.f7322d, r82.f7322d) != 0) goto L51;
        if (Float.compare(this.f7323e, r82.f7323e) != 0) goto L51;
        if (Float.compare(this.f7324f, r82.f7324f) != 0) goto L51;
        if (this.f7325l != r82.f7325l) goto L51;
        if (this.f7326m != r82.f7326m) goto L51;
        if (this.f7327n != r82.f7327n) goto L51;
        if (Float.compare(this.f7328o, r82.f7328o) != 0) goto L51;
        if (Float.compare(this.f7329p, r82.f7329p) != 0) goto L51;
        if (Float.compare(this.f7330q, r82.f7330q) != 0) goto L51;
        if (Float.compare(this.f7331r, r82.f7331r) != 0) goto L51;
        if (Float.compare(this.f7332s, r82.f7332s) != 0) goto L51;
        if (this.f7333t != r82.f7333t) goto L51;
        if (this.f7334u != r82.f7334u) goto L51;
        if (this.f7335v != r82.f7335v) goto L51;
        if (Float.compare(this.f7336w, r82.f7336w) != 0) goto L51;
        if (this.f7337x != r82.f7337x) goto L51;
        return true;
    L51:
        return false;
    L7:
        r12 = null;
        goto L9
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(this.f7319a), Integer.valueOf(this.f7320b), Float.valueOf(this.f7321c), Float.valueOf(this.f7322d), Float.valueOf(this.f7323e), Float.valueOf(this.f7324f), Integer.valueOf(this.f7325l), Integer.valueOf(this.f7326m), Integer.valueOf(this.f7327n), Float.valueOf(this.f7328o), Float.valueOf(this.f7329p), Float.valueOf(this.f7330q), Float.valueOf(this.f7331r), Float.valueOf(this.f7332s), Boolean.valueOf(this.f7333t), Long.valueOf(this.f7334u), Boolean.valueOf(this.f7335v), Float.valueOf(this.f7336w), Boolean.valueOf(this.f7337x)});
    }

    public final String toString() {
        return g.b0("ScaleBarSettings(enabled=" + this.f7319a + ", position=" + this.f7320b + ",\n      marginLeft=" + this.f7321c + ", marginTop=" + this.f7322d + ", marginRight=" + this.f7323e + ",\n      marginBottom=" + this.f7324f + ", textColor=" + this.f7325l + ", primaryColor=" + this.f7326m + ",\n      secondaryColor=" + this.f7327n + ", borderWidth=" + this.f7328o + ", height=" + this.f7329p + ",\n      textBarMargin=" + this.f7330q + ", textBorderWidth=" + this.f7331r + ", textSize=" + this.f7332s + ",\n      isMetricUnits=" + this.f7333t + ", refreshInterval=" + this.f7334u + ",\n      showTextBorder=" + this.f7335v + ", ratio=" + this.f7336w + ",\n      useContinuousRendering=" + this.f7337x + ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        l.g(r32, "out");
        r32.writeInt(this.f7319a ? 1 : 0);
        r32.writeInt(this.f7320b);
        r32.writeFloat(this.f7321c);
        r32.writeFloat(this.f7322d);
        r32.writeFloat(this.f7323e);
        r32.writeFloat(this.f7324f);
        r32.writeInt(this.f7325l);
        r32.writeInt(this.f7326m);
        r32.writeInt(this.f7327n);
        r32.writeFloat(this.f7328o);
        r32.writeFloat(this.f7329p);
        r32.writeFloat(this.f7330q);
        r32.writeFloat(this.f7331r);
        r32.writeFloat(this.f7332s);
        r32.writeInt(this.f7333t ? 1 : 0);
        r32.writeLong(this.f7334u);
        r32.writeInt(this.f7335v ? 1 : 0);
        r32.writeFloat(this.f7336w);
        r32.writeInt(this.f7337x ? 1 : 0);
    }
}
