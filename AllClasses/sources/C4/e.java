package C4;

import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.maps.ImageHolder;

/* loaded from: classes.dex */
public final class e extends g {
    public static final Parcelable.Creator<e> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final ImageHolder f961a;

    /* renamed from: b, reason: collision with root package name */
    public final ImageHolder f962b;

    /* renamed from: c, reason: collision with root package name */
    public final ImageHolder f963c;

    /* renamed from: d, reason: collision with root package name */
    public final String f964d;

    /* renamed from: e, reason: collision with root package name */
    public final float f965e;

    static {
        CREATOR = new B2.d(3);
    }

    public e(ImageHolder r12, ImageHolder r22, ImageHolder r32, String r42, float r52) {
        this.f961a = r12;
        this.f962b = r22;
        this.f963c = r32;
        this.f964d = r42;
        this.f965e = r52;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof e) == true) goto L8;
        return false;
    L8:
        e r53 = (e) r52;
        ImageHolder r12 = r53.f961a;
        if (kotlin.jvm.internal.l.c(this.f961a, r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(this.f962b, r53.f962b) == true) goto L15;
        return false;
    L15:
        if (kotlin.jvm.internal.l.c(this.f963c, r53.f963c) == true) goto L18;
        return false;
    L18:
        if (kotlin.jvm.internal.l.c(this.f964d, r53.f964d) == true) goto L21;
        return false;
    L21:
        if (Float.compare(this.f965e, r53.f965e) == 0) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        int r02 = 0;
        ImageHolder r12 = this.f961a;
        if (r12 != null) goto L5;
        int r13 = 0;
    L6:
        int r14 = r13 * 31;
        ImageHolder r22 = this.f962b;
        if (r22 != null) goto L9;
        int r23 = 0;
    L10:
        int r15 = (r14 + r23) * 31;
        ImageHolder r24 = this.f963c;
        if (r24 != null) goto L13;
        int r25 = 0;
    L14:
        int r16 = (r15 + r25) * 31;
        String r26 = this.f964d;
        if (r26 == null) goto L19;
        r02 = r26.hashCode();
    L19:
        return Float.floatToIntBits(this.f965e) + ((r16 + r02) * 31);
    L13:
        r25 = r24.hashCode();
        goto L14
    L9:
        r23 = r22.hashCode();
        goto L10
    L5:
        r13 = r12.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("LocationPuck2D(topImage=");
        r02.append(this.f961a);
        r02.append(", bearingImage=");
        r02.append(this.f962b);
        r02.append(", shadowImage=");
        r02.append(this.f963c);
        r02.append(", scaleExpression=");
        r02.append(this.f964d);
        r02.append(", opacity=");
        return f5.f.t(r02, this.f965e, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r42, int r52) {
        kotlin.jvm.internal.l.g(r42, "out");
        ImageHolder r22 = this.f961a;
        if (r22 != null) goto L5;
        r42.writeInt(0);
    L6:
        ImageHolder r23 = this.f962b;
        if (r23 != null) goto L9;
        r42.writeInt(0);
    L10:
        ImageHolder r24 = this.f963c;
        if (r24 != null) goto L13;
        r42.writeInt(0);
    L14:
        r42.writeString(this.f964d);
        r42.writeFloat(this.f965e);
        return;
    L13:
        r42.writeInt(1);
        r24.writeToParcel(r42, r52);
        goto L14
    L9:
        r42.writeInt(1);
        r23.writeToParcel(r42, r52);
        goto L10
    L5:
        r42.writeInt(1);
        r22.writeToParcel(r42, r52);
        goto L6
    }
}
