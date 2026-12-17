package O4;

import K5.g;
import O2.U;
import android.os.Parcel;
import android.os.Parcelable;
import com.mapbox.maps.ScreenCoordinate;
import java.util.Objects;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4610a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4611b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4612c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f4613d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f4614e;

    /* renamed from: f, reason: collision with root package name */
    public final int f4615f;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f4616l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f4617m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f4618n;

    /* renamed from: o, reason: collision with root package name */
    public final ScreenCoordinate f4619o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f4620p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f4621q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f4622r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f4623s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f4624t;

    /* renamed from: u, reason: collision with root package name */
    public final float f4625u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f4626v;

    static {
        CREATOR = new U(29);
    }

    public b(boolean r32, boolean r42, boolean r52, boolean r6, boolean r7, int r8, boolean r9, boolean r10, boolean r11, ScreenCoordinate r12, boolean r13, boolean r14, boolean r15, boolean r16, boolean r17, float r18, boolean r19) {
        this.f4610a = r32;
        this.f4611b = r42;
        this.f4612c = r52;
        this.f4613d = r6;
        this.f4614e = r7;
        this.f4615f = r8;
        this.f4616l = r9;
        this.f4617m = r10;
        this.f4618n = r11;
        this.f4619o = r12;
        this.f4620p = r13;
        this.f4621q = r14;
        this.f4622r = r15;
        this.f4623s = r16;
        this.f4624t = r17;
        this.f4625u = r18;
        this.f4626v = r19;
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
        l.e(r52, "null cannot be cast to non-null type com.mapbox.maps.plugin.gestures.generated.GesturesSettings");
        b r53 = (b) r52;
        if (this.f4610a != r53.f4610a) goto L47;
        if (this.f4611b != r53.f4611b) goto L47;
        if (this.f4612c != r53.f4612c) goto L47;
        if (this.f4613d != r53.f4613d) goto L47;
        if (this.f4614e != r53.f4614e) goto L47;
        if (this.f4615f != r53.f4615f) goto L47;
        if (this.f4616l != r53.f4616l) goto L47;
        if (this.f4617m != r53.f4617m) goto L47;
        if (this.f4618n != r53.f4618n) goto L47;
        if (l.c(this.f4619o, r53.f4619o) == false) goto L47;
        if (this.f4620p != r53.f4620p) goto L47;
        if (this.f4621q != r53.f4621q) goto L47;
        if (this.f4622r != r53.f4622r) goto L47;
        if (this.f4623s != r53.f4623s) goto L47;
        if (this.f4624t != r53.f4624t) goto L47;
        if (Float.compare(this.f4625u, r53.f4625u) != 0) goto L47;
        if (this.f4626v != r53.f4626v) goto L47;
        return true;
    L47:
        return false;
    L7:
        r12 = null;
        goto L9
    }

    public final int hashCode() {
        Boolean r22 = Boolean.valueOf(this.f4610a);
        Boolean r32 = Boolean.valueOf(this.f4611b);
        Boolean r42 = Boolean.valueOf(this.f4612c);
        Boolean r52 = Boolean.valueOf(this.f4613d);
        Boolean r6 = Boolean.valueOf(this.f4614e);
        Boolean r7 = Boolean.valueOf(this.f4616l);
        Boolean r8 = Boolean.valueOf(this.f4617m);
        Boolean r9 = Boolean.valueOf(this.f4618n);
        Boolean r10 = Boolean.valueOf(this.f4620p);
        Boolean r11 = Boolean.valueOf(this.f4621q);
        Boolean r12 = Boolean.valueOf(this.f4622r);
        Boolean r13 = Boolean.valueOf(this.f4623s);
        Boolean r14 = Boolean.valueOf(this.f4624t);
        Float r15 = Float.valueOf(this.f4625u);
        Boolean r16 = Boolean.valueOf(this.f4626v);
        ScreenCoordinate r17 = this.f4619o;
        int r152 = this.f4615f;
        if (r152 != 0) goto L5;
        Integer r153 = null;
        char r162 = 1;
    L6:
        Object[] r02 = new Object[17];
        r02[0] = r22;
        r02[r162] = r32;
        r02[2] = r42;
        r02[3] = r52;
        r02[4] = r6;
        r02[5] = r153;
        r02[6] = r7;
        r02[7] = r8;
        r02[8] = r9;
        r02[9] = r17;
        r02[10] = r10;
        r02[11] = r11;
        r02[12] = r12;
        r02[13] = r13;
        r02[14] = r14;
        r02[15] = r15;
        r02[16] = r16;
        return Objects.hash(r02);
    L5:
        r162 = 1;
        r153 = Integer.valueOf(r152 - 1);
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("GesturesSettings(rotateEnabled=");
        r02.append(this.f4610a);
        r02.append(",\n      pinchToZoomEnabled=");
        r02.append(this.f4611b);
        r02.append(", scrollEnabled=");
        r02.append(this.f4612c);
        r02.append(",\n      simultaneousRotateAndPinchToZoomEnabled=");
        r02.append(this.f4613d);
        r02.append(",\n      pitchEnabled=");
        r02.append(this.f4614e);
        r02.append(", scrollMode=");
        int r12 = this.f4615f;
        if (r12 != 1) goto L5;
        String r13 = "HORIZONTAL";
    L12:
        r02.append(r13);
        r02.append(",\n      doubleTapToZoomInEnabled=");
        r02.append(this.f4616l);
        r02.append(",\n      doubleTouchToZoomOutEnabled=");
        r02.append(this.f4617m);
        r02.append(", quickZoomEnabled=");
        r02.append(this.f4618n);
        r02.append(",\n      focalPoint=");
        r02.append(this.f4619o);
        r02.append(", pinchToZoomDecelerationEnabled=");
        r02.append(this.f4620p);
        r02.append(",\n      rotateDecelerationEnabled=");
        r02.append(this.f4621q);
        r02.append(",\n      scrollDecelerationEnabled=");
        r02.append(this.f4622r);
        r02.append(",\n      increaseRotateThresholdWhenPinchingToZoom=");
        r02.append(this.f4623s);
        r02.append(",\n      increasePinchToZoomThresholdWhenRotating=");
        r02.append(this.f4624t);
        r02.append(",\n      zoomAnimationAmount=");
        r02.append(this.f4625u);
        r02.append(",\n      pinchScrollEnabled=");
        r02.append(this.f4626v);
        r02.append(')');
        return g.b0(r02.toString());
    L5:
        if (r12 != 2) goto L7;
        r13 = "VERTICAL";
        goto L12
    L7:
        if (r12 == 3) goto L9;
        r13 = "null";
        goto L12
    L9:
        r13 = "HORIZONTAL_AND_VERTICAL";
        goto L12
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r22, int r32) {
        l.g(r22, "out");
        r22.writeInt(this.f4610a ? 1 : 0);
        r22.writeInt(this.f4611b ? 1 : 0);
        r22.writeInt(this.f4612c ? 1 : 0);
        r22.writeInt(this.f4613d ? 1 : 0);
        r22.writeInt(this.f4614e ? 1 : 0);
        int r33 = this.f4615f;
        if (r33 != 1) goto L5;
        String r34 = "HORIZONTAL";
    L13:
        r22.writeString(r34);
        r22.writeInt(this.f4616l ? 1 : 0);
        r22.writeInt(this.f4617m ? 1 : 0);
        r22.writeInt(this.f4618n ? 1 : 0);
        r22.writeSerializable(this.f4619o);
        r22.writeInt(this.f4620p ? 1 : 0);
        r22.writeInt(this.f4621q ? 1 : 0);
        r22.writeInt(this.f4622r ? 1 : 0);
        r22.writeInt(this.f4623s ? 1 : 0);
        r22.writeInt(this.f4624t ? 1 : 0);
        r22.writeFloat(this.f4625u);
        r22.writeInt(this.f4626v ? 1 : 0);
        return;
    L5:
        if (r33 != 2) goto L7;
        r34 = "VERTICAL";
        goto L13
    L7:
        if (r33 != 3) goto L10;
        r34 = "HORIZONTAL_AND_VERTICAL";
        goto L13
    L10:
        throw null;
    }
}
