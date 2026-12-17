package K4;

import B2.d;
import K5.g;
import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.maps.ImageHolder;
import java.util.Objects;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3483a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3484b;

    /* renamed from: c, reason: collision with root package name */
    public final float f3485c;

    /* renamed from: d, reason: collision with root package name */
    public final float f3486d;

    /* renamed from: e, reason: collision with root package name */
    public final float f3487e;

    /* renamed from: f, reason: collision with root package name */
    public final float f3488f;

    /* renamed from: l, reason: collision with root package name */
    public final float f3489l;

    /* renamed from: m, reason: collision with root package name */
    public final float f3490m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f3491n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f3492o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f3493p;

    /* renamed from: q, reason: collision with root package name */
    public final ImageHolder f3494q;

    static {
        CREATOR = new d(13);
    }

    public b(boolean r12, int r22, float r32, float r42, float r52, float r6, float r7, float r8, boolean r9, boolean r10, boolean r11, ImageHolder r122) {
        this.f3483a = r12;
        this.f3484b = r22;
        this.f3485c = r32;
        this.f3486d = r42;
        this.f3487e = r52;
        this.f3488f = r6;
        this.f3489l = r7;
        this.f3490m = r8;
        this.f3491n = r9;
        this.f3492o = r10;
        this.f3493p = r11;
        this.f3494q = r122;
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
        if (b.class.equals(r12) == true) goto L11;
        return false;
    L11:
        l.e(r52, "null cannot be cast to non-null type com.mapbox.maps.plugin.compass.generated.CompassSettings");
        b r53 = (b) r52;
        if (this.f3483a != r53.f3483a) goto L37;
        if (this.f3484b != r53.f3484b) goto L37;
        if (Float.compare(this.f3485c, r53.f3485c) != 0) goto L37;
        if (Float.compare(this.f3486d, r53.f3486d) != 0) goto L37;
        if (Float.compare(this.f3487e, r53.f3487e) != 0) goto L37;
        if (Float.compare(this.f3488f, r53.f3488f) != 0) goto L37;
        if (Float.compare(this.f3489l, r53.f3489l) != 0) goto L37;
        if (Float.compare(this.f3490m, r53.f3490m) != 0) goto L37;
        if (this.f3491n != r53.f3491n) goto L37;
        if (this.f3492o != r53.f3492o) goto L37;
        if (this.f3493p != r53.f3493p) goto L37;
        if (l.c(this.f3494q, r53.f3494q) == false) goto L37;
        return true;
    L37:
        return false;
    L7:
        r12 = null;
        goto L9
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(this.f3483a), Integer.valueOf(this.f3484b), Float.valueOf(this.f3485c), Float.valueOf(this.f3486d), Float.valueOf(this.f3487e), Float.valueOf(this.f3488f), Float.valueOf(this.f3489l), Float.valueOf(this.f3490m), Boolean.valueOf(this.f3491n), Boolean.valueOf(this.f3492o), Boolean.valueOf(this.f3493p), this.f3494q});
    }

    public final String toString() {
        return g.b0("CompassSettings(enabled=" + this.f3483a + ", position=" + this.f3484b + ",\n      marginLeft=" + this.f3485c + ", marginTop=" + this.f3486d + ", marginRight=" + this.f3487e + ",\n      marginBottom=" + this.f3488f + ", opacity=" + this.f3489l + ", rotation=" + this.f3490m + ", visibility=" + this.f3491n + ",\n      fadeWhenFacingNorth=" + this.f3492o + ", clickable=" + this.f3493p + ", image=" + this.f3494q + ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r32, int r42) {
        l.g(r32, "out");
        r32.writeInt(this.f3483a ? 1 : 0);
        r32.writeInt(this.f3484b);
        r32.writeFloat(this.f3485c);
        r32.writeFloat(this.f3486d);
        r32.writeFloat(this.f3487e);
        r32.writeFloat(this.f3488f);
        r32.writeFloat(this.f3489l);
        r32.writeFloat(this.f3490m);
        r32.writeInt(this.f3491n ? 1 : 0);
        r32.writeInt(this.f3492o ? 1 : 0);
        r32.writeInt(this.f3493p ? 1 : 0);
        ImageHolder r02 = this.f3494q;
        if (r02 != null) goto L5;
        r32.writeInt(0);
        return;
    L5:
        r32.writeInt(1);
        r02.writeToParcel(r32, r42);
    }
}
