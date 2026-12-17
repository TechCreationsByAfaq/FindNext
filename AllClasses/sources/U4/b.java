package U4;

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
    public final boolean f7052a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7053b;

    /* renamed from: c, reason: collision with root package name */
    public final float f7054c;

    /* renamed from: d, reason: collision with root package name */
    public final float f7055d;

    /* renamed from: e, reason: collision with root package name */
    public final float f7056e;

    /* renamed from: f, reason: collision with root package name */
    public final float f7057f;

    static {
        CREATOR = new c(5);
    }

    public b(boolean r12, int r22, float r32, float r42, float r52, float r6) {
        this.f7052a = r12;
        this.f7053b = r22;
        this.f7054c = r32;
        this.f7055d = r42;
        this.f7056e = r52;
        this.f7057f = r6;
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
        l.e(r52, "null cannot be cast to non-null type com.mapbox.maps.plugin.logo.generated.LogoSettings");
        b r53 = (b) r52;
        if (this.f7052a != r53.f7052a) goto L25;
        if (this.f7053b != r53.f7053b) goto L25;
        if (Float.compare(this.f7054c, r53.f7054c) != 0) goto L25;
        if (Float.compare(this.f7055d, r53.f7055d) != 0) goto L25;
        if (Float.compare(this.f7056e, r53.f7056e) != 0) goto L25;
        if (Float.compare(this.f7057f, r53.f7057f) != 0) goto L25;
        return true;
    L25:
        return false;
    L7:
        r12 = null;
        goto L9
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(this.f7052a), Integer.valueOf(this.f7053b), Float.valueOf(this.f7054c), Float.valueOf(this.f7055d), Float.valueOf(this.f7056e), Float.valueOf(this.f7057f)});
    }

    public final String toString() {
        return g.b0("LogoSettings(enabled=" + this.f7052a + ", position=" + this.f7053b + ",\n      marginLeft=" + this.f7054c + ", marginTop=" + this.f7055d + ", marginRight=" + this.f7056e + ",\n      marginBottom=" + this.f7057f + ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r12, int r22) {
        l.g(r12, "out");
        r12.writeInt(this.f7052a ? 1 : 0);
        r12.writeInt(this.f7053b);
        r12.writeFloat(this.f7054c);
        r12.writeFloat(this.f7055d);
        r12.writeFloat(this.f7056e);
        r12.writeFloat(this.f7057f);
    }
}
