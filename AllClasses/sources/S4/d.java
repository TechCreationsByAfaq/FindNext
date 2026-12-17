package S4;

import C4.g;
import C4.s;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class d implements Parcelable {
    public static final Parcelable.Creator<d> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f6753a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f6754b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6755c;

    /* renamed from: d, reason: collision with root package name */
    public final float f6756d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f6757e;

    /* renamed from: f, reason: collision with root package name */
    public final int f6758f;

    /* renamed from: l, reason: collision with root package name */
    public final int f6759l;

    /* renamed from: m, reason: collision with root package name */
    public final String f6760m;

    /* renamed from: n, reason: collision with root package name */
    public final String f6761n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f6762o;

    /* renamed from: p, reason: collision with root package name */
    public final s f6763p;

    /* renamed from: q, reason: collision with root package name */
    public final String f6764q;

    /* renamed from: r, reason: collision with root package name */
    public final g f6765r;

    static {
        CREATOR = new c(0);
    }

    public d(boolean r12, boolean r22, int r32, float r42, boolean r52, int r6, int r7, String r8, String r9, boolean r10, s r11, String r122, g r13) {
        this.f6753a = r12;
        this.f6754b = r22;
        this.f6755c = r32;
        this.f6756d = r42;
        this.f6757e = r52;
        this.f6758f = r6;
        this.f6759l = r7;
        this.f6760m = r8;
        this.f6761n = r9;
        this.f6762o = r10;
        this.f6763p = r11;
        this.f6764q = r122;
        this.f6765r = r13;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L5;
        return true;
    L5:
        if (r52 == null) goto L7;
        Class<?> r12 = r52.getClass();
    L9:
        if (d.class.equals(r12) == true) goto L11;
        return false;
    L11:
        l.e(r52, "null cannot be cast to non-null type com.mapbox.maps.plugin.locationcomponent.generated.LocationComponentSettings");
        d r53 = (d) r52;
        if (this.f6753a != r53.f6753a) goto L39;
        if (this.f6754b != r53.f6754b) goto L39;
        if (this.f6755c != r53.f6755c) goto L39;
        if (Float.compare(this.f6756d, r53.f6756d) != 0) goto L39;
        if (this.f6757e != r53.f6757e) goto L39;
        if (this.f6758f != r53.f6758f) goto L39;
        if (this.f6759l != r53.f6759l) goto L39;
        if (l.c(this.f6760m, r53.f6760m) == false) goto L39;
        if (l.c(this.f6761n, r53.f6761n) == false) goto L39;
        if (this.f6762o != r53.f6762o) goto L39;
        if (this.f6763p != r53.f6763p) goto L39;
        if (l.c(this.f6764q, r53.f6764q) == false) goto L39;
        if (l.c(this.f6765r, r53.f6765r) == false) goto L39;
        return true;
    L39:
        return false;
    L7:
        r12 = null;
        goto L9
    }

    public final int hashCode() {
        Boolean r02 = Boolean.valueOf(this.f6753a);
        Boolean r12 = Boolean.valueOf(this.f6754b);
        Integer r22 = Integer.valueOf(this.f6755c);
        Float r32 = Float.valueOf(this.f6756d);
        Boolean r42 = Boolean.valueOf(this.f6757e);
        Integer r52 = Integer.valueOf(this.f6758f);
        Integer r6 = Integer.valueOf(this.f6759l);
        Boolean r7 = Boolean.valueOf(this.f6762o);
        String r8 = this.f6764q;
        g r9 = this.f6765r;
        return Objects.hash(new Object[]{r02, r12, r22, r32, r42, r52, r6, this.f6760m, this.f6761n, r7, this.f6763p, r8, r9});
    }

    public final String toString() {
        return K5.g.b0("LocationComponentSettings(enabled=" + this.f6753a + ",\n      pulsingEnabled=" + this.f6754b + ", pulsingColor=" + this.f6755c + ",\n      pulsingMaxRadius=" + this.f6756d + ", showAccuracyRing=" + this.f6757e + ",\n      accuracyRingColor=" + this.f6758f + ", accuracyRingBorderColor=" + this.f6759l + ",\n      layerAbove=" + this.f6760m + ", layerBelow=" + this.f6761n + ", puckBearingEnabled=" + this.f6762o + ",\n      puckBearing=" + this.f6763p + ", slot=" + this.f6764q + ", locationPuck=" + this.f6765r + ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r22, int r32) {
        l.g(r22, "out");
        r22.writeInt(this.f6753a ? 1 : 0);
        r22.writeInt(this.f6754b ? 1 : 0);
        r22.writeInt(this.f6755c);
        r22.writeFloat(this.f6756d);
        r22.writeInt(this.f6757e ? 1 : 0);
        r22.writeInt(this.f6758f);
        r22.writeInt(this.f6759l);
        r22.writeString(this.f6760m);
        r22.writeString(this.f6761n);
        r22.writeInt(this.f6762o ? 1 : 0);
        r22.writeString(this.f6763p.name());
        r22.writeString(this.f6764q);
        r22.writeParcelable(this.f6765r, r32);
    }
}
