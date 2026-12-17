package I4;

import B2.d;
import K5.g;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f3013a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3014b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3015c;

    /* renamed from: d, reason: collision with root package name */
    public final float f3016d;

    /* renamed from: e, reason: collision with root package name */
    public final float f3017e;

    /* renamed from: f, reason: collision with root package name */
    public final float f3018f;

    /* renamed from: l, reason: collision with root package name */
    public final float f3019l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3020m;

    static {
        CREATOR = new d(12);
    }

    public c(boolean r12, int r22, int r32, float r42, float r52, float r6, float r7, boolean r8) {
        this.f3013a = r12;
        this.f3014b = r22;
        this.f3015c = r32;
        this.f3016d = r42;
        this.f3017e = r52;
        this.f3018f = r6;
        this.f3019l = r7;
        this.f3020m = r8;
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
        if (c.class.equals(r12) == true) goto L11;
        return false;
    L11:
        l.e(r52, "null cannot be cast to non-null type com.mapbox.maps.plugin.attribution.generated.AttributionSettings");
        c r53 = (c) r52;
        if (this.f3013a != r53.f3013a) goto L29;
        if (this.f3014b != r53.f3014b) goto L29;
        if (this.f3015c != r53.f3015c) goto L29;
        if (Float.compare(this.f3016d, r53.f3016d) != 0) goto L29;
        if (Float.compare(this.f3017e, r53.f3017e) != 0) goto L29;
        if (Float.compare(this.f3018f, r53.f3018f) != 0) goto L29;
        if (Float.compare(this.f3019l, r53.f3019l) != 0) goto L29;
        if (this.f3020m != r53.f3020m) goto L29;
        return true;
    L29:
        return false;
    L7:
        r12 = null;
        goto L9
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(this.f3013a), Integer.valueOf(this.f3014b), Integer.valueOf(this.f3015c), Float.valueOf(this.f3016d), Float.valueOf(this.f3017e), Float.valueOf(this.f3018f), Float.valueOf(this.f3019l), Boolean.valueOf(this.f3020m)});
    }

    public final String toString() {
        return g.b0("AttributionSettings(enabled=" + this.f3013a + ", iconColor=" + this.f3014b + ",\n      position=" + this.f3015c + ", marginLeft=" + this.f3016d + ", marginTop=" + this.f3017e + ", marginRight=" + this.f3018f + ",\n      marginBottom=" + this.f3019l + ", clickable=" + this.f3020m + ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        l.g(r12, "out");
        r12.writeInt(this.f3013a ? 1 : 0);
        r12.writeInt(this.f3014b);
        r12.writeInt(this.f3015c);
        r12.writeFloat(this.f3016d);
        r12.writeFloat(this.f3017e);
        r12.writeFloat(this.f3018f);
        r12.writeFloat(this.f3019l);
        r12.writeInt(this.f3020m ? 1 : 0);
    }
}
