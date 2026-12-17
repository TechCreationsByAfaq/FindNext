package C4;

import A.AbstractC0028w;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;
import java.util.List;
import u.AbstractC1756i;

/* loaded from: classes.dex */
public final class f extends g {
    public static final Parcelable.Creator<f> CREATOR = null;

    /* renamed from: A, reason: collision with root package name */
    public final String f966A;

    /* renamed from: B, reason: collision with root package name */
    public final String f967B;

    /* renamed from: a, reason: collision with root package name */
    public final String f968a;

    /* renamed from: b, reason: collision with root package name */
    public final List f969b;

    /* renamed from: c, reason: collision with root package name */
    public final float f970c;

    /* renamed from: d, reason: collision with root package name */
    public final List f971d;

    /* renamed from: e, reason: collision with root package name */
    public final String f972e;

    /* renamed from: f, reason: collision with root package name */
    public final List f973f;

    /* renamed from: l, reason: collision with root package name */
    public final List f974l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f975m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f976n;

    /* renamed from: o, reason: collision with root package name */
    public final int f977o;

    /* renamed from: p, reason: collision with root package name */
    public final float f978p;

    /* renamed from: q, reason: collision with root package name */
    public final String f979q;

    /* renamed from: r, reason: collision with root package name */
    public final String f980r;

    /* renamed from: s, reason: collision with root package name */
    public final String f981s;

    /* renamed from: t, reason: collision with root package name */
    public final int f982t;

    /* renamed from: u, reason: collision with root package name */
    public final String f983u;

    /* renamed from: v, reason: collision with root package name */
    public final float f984v;

    /* renamed from: w, reason: collision with root package name */
    public final String f985w;

    /* renamed from: x, reason: collision with root package name */
    public final List f986x;

    /* renamed from: y, reason: collision with root package name */
    public final List f987y;

    /* renamed from: z, reason: collision with root package name */
    public final int f988z;

    static {
        CREATOR = new B2.d(4);
    }

    public f(String r9, List r10, float r11, List r12, String r13, List r14, List r15, boolean r16, boolean r17, int r18, float r19, String r20, String r21, String r22, int r23, String r24, float r25, String r26, List r27, List r28, int r29, String r30, String r31) {
        kotlin.jvm.internal.l.g(r9, "modelUri");
        f5.f.x(r18, "modelScaleMode");
        kotlin.jvm.internal.l.g(r27, "materialOverrides");
        kotlin.jvm.internal.l.g(r28, "nodeOverrides");
        f5.f.x(r29, "modelElevationReference");
        kotlin.jvm.internal.l.g(r30, "modelColorUseTheme");
        this.f968a = r9;
        this.f969b = r10;
        this.f970c = r11;
        this.f971d = r12;
        this.f972e = r13;
        this.f973f = r14;
        this.f974l = r15;
        this.f975m = r16;
        this.f976n = r17;
        this.f977o = r18;
        this.f978p = r19;
        this.f979q = r20;
        this.f980r = r21;
        this.f981s = r22;
        this.f982t = r23;
        this.f983u = r24;
        this.f984v = r25;
        this.f985w = r26;
        this.f986x = r27;
        this.f987y = r28;
        this.f988z = r29;
        this.f966A = r30;
        this.f967B = r31;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object r52) {
        if (this != r52) goto L6;
        return true;
    L6:
        if ((r52 instanceof f) == true) goto L8;
        return false;
    L8:
        f r53 = (f) r52;
        String r12 = r53.f968a;
        if (kotlin.jvm.internal.l.c(this.f968a, r12) == true) goto L12;
        return false;
    L12:
        if (this.f969b.equals(r53.f969b) == true) goto L15;
        return false;
    L15:
        if (Float.compare(this.f970c, r53.f970c) == 0) goto L18;
        return false;
    L18:
        if (this.f971d.equals(r53.f971d) == true) goto L21;
        return false;
    L21:
        if (kotlin.jvm.internal.l.c(this.f972e, r53.f972e) == true) goto L24;
        return false;
    L24:
        if (this.f973f.equals(r53.f973f) == true) goto L27;
        return false;
    L27:
        if (this.f974l.equals(r53.f974l) == true) goto L30;
        return false;
    L30:
        if (this.f975m == r53.f975m) goto L33;
        return false;
    L33:
        if (this.f976n == r53.f976n) goto L36;
        return false;
    L36:
        if (this.f977o == r53.f977o) goto L39;
        return false;
    L39:
        if (Float.compare(this.f978p, r53.f978p) == 0) goto L42;
        return false;
    L42:
        if (kotlin.jvm.internal.l.c(this.f979q, r53.f979q) == true) goto L45;
        return false;
    L45:
        if (kotlin.jvm.internal.l.c(this.f980r, r53.f980r) == true) goto L48;
        return false;
    L48:
        if (kotlin.jvm.internal.l.c(this.f981s, r53.f981s) == true) goto L51;
        return false;
    L51:
        if (this.f982t == r53.f982t) goto L54;
        return false;
    L54:
        if (kotlin.jvm.internal.l.c(this.f983u, r53.f983u) == true) goto L57;
        return false;
    L57:
        if (Float.compare(this.f984v, r53.f984v) == 0) goto L60;
        return false;
    L60:
        if (kotlin.jvm.internal.l.c(this.f985w, r53.f985w) == true) goto L63;
        return false;
    L63:
        if (kotlin.jvm.internal.l.c(this.f986x, r53.f986x) == true) goto L66;
        return false;
    L66:
        if (kotlin.jvm.internal.l.c(this.f987y, r53.f987y) == true) goto L69;
        return false;
    L69:
        if (this.f988z == r53.f988z) goto L72;
        return false;
    L72:
        if (kotlin.jvm.internal.l.c(this.f966A, r53.f966A) == true) goto L75;
        return false;
    L75:
        if (kotlin.jvm.internal.l.c(this.f967B, r53.f967B) == true) goto L77;
        return false;
    L77:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int r22 = (this.f971d.hashCode() + f5.f.o(this.f970c, (this.f969b.hashCode() + (this.f968a.hashCode() * 31)) * 31, 31)) * 31;
        String r02 = this.f972e;
        int r32 = 0;
        if (r02 != null) goto L5;
        int r03 = 0;
    L6:
        int r23 = (this.f974l.hashCode() + ((this.f973f.hashCode() + ((r22 + r03) * 31)) * 31)) * 31;
        boolean r04 = this.f975m;
        int r42 = 1;
        int r05 = r04;
        if (r04 == 0) goto L9;
        r05 = 1;
    L9:
        int r24 = (r23 + r05) * 31;
        boolean r06 = this.f976n;
        if (r06 == true) goto L13;
        r42 = r06 ? 1 : 0;
    L13:
        int r07 = f5.f.o(this.f978p, (AbstractC1756i.e(this.f977o) + ((r24 + r42) * 31)) * 31, 31);
        String r25 = this.f979q;
        if (r25 != null) goto L16;
        int r26 = 0;
    L17:
        int r08 = (r07 + r26) * 31;
        String r27 = this.f980r;
        if (r27 != null) goto L20;
        int r28 = 0;
    L21:
        int r09 = (r08 + r28) * 31;
        String r29 = this.f981s;
        if (r29 != null) goto L24;
        int r210 = 0;
    L25:
        int r010 = (((r09 + r210) * 31) + this.f982t) * 31;
        String r211 = this.f983u;
        if (r211 != null) goto L28;
        int r212 = 0;
    L29:
        int r011 = f5.f.o(this.f984v, (r010 + r212) * 31, 31);
        String r213 = this.f985w;
        if (r213 != null) goto L32;
        int r214 = 0;
    L33:
        int r012 = AbstractC0028w.m((AbstractC1756i.e(this.f988z) + ((this.f987y.hashCode() + ((this.f986x.hashCode() + ((r011 + r214) * 31)) * 31)) * 31)) * 31, 31, this.f966A);
        String r12 = this.f967B;
        if (r12 == null) goto L38;
        r32 = r12.hashCode();
    L38:
        return r012 + r32;
    L32:
        r214 = r213.hashCode();
        goto L33
    L28:
        r212 = r211.hashCode();
        goto L29
    L24:
        r210 = r29.hashCode();
        goto L25
    L20:
        r28 = r27.hashCode();
        goto L21
    L16:
        r26 = r25.hashCode();
        goto L17
    L5:
        r03 = r02.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r02 = new StringBuilder("LocationPuck3D(modelUri=");
        r02.append(this.f968a);
        r02.append(", position=");
        r02.append(this.f969b);
        r02.append(", modelOpacity=");
        r02.append(this.f970c);
        r02.append(", modelScale=");
        r02.append(this.f971d);
        r02.append(", modelScaleExpression=");
        r02.append(this.f972e);
        r02.append(", modelTranslation=");
        r02.append(this.f973f);
        r02.append(", modelRotation=");
        r02.append(this.f974l);
        r02.append(", modelCastShadows=");
        r02.append(this.f975m);
        r02.append(", modelReceiveShadows=");
        r02.append(this.f976n);
        r02.append(", modelScaleMode=");
        int r12 = this.f977o;
        if (r12 != 1) goto L5;
        String r13 = "MAP";
    L9:
        r02.append(r13);
        r02.append(", modelEmissiveStrength=");
        r02.append(this.f978p);
        r02.append(", modelEmissiveStrengthExpression=");
        r02.append(this.f979q);
        r02.append(", modelOpacityExpression=");
        r02.append(this.f980r);
        r02.append(", modelRotationExpression=");
        r02.append(this.f981s);
        r02.append(", modelColor=");
        r02.append(this.f982t);
        r02.append(", modelColorExpression=");
        r02.append(this.f983u);
        r02.append(", modelColorMixIntensity=");
        r02.append(this.f984v);
        r02.append(", modelColorMixIntensityExpression=");
        r02.append(this.f985w);
        r02.append(", materialOverrides=");
        r02.append(this.f986x);
        r02.append(", nodeOverrides=");
        r02.append(this.f987y);
        r02.append(", modelElevationReference=");
        int r14 = this.f988z;
        if (r14 != 1) goto L12;
        String r15 = "SEA";
    L16:
        r02.append(r15);
        r02.append(", modelColorUseTheme=");
        r02.append(this.f966A);
        r02.append(", modelColorUseThemeExpression=");
        return AbstractC0028w.q(r02, this.f967B, ')');
    L12:
        if (r14 == 2) goto L14;
        r15 = "null";
        goto L16
    L14:
        r15 = "GROUND";
        goto L16
    L5:
        if (r12 == 2) goto L7;
        r13 = "null";
        goto L9
    L7:
        r13 = "VIEWPORT";
        goto L9
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r22, int r32) {
        kotlin.jvm.internal.l.g(r22, "out");
        r22.writeString(this.f968a);
        List r33 = this.f969b;
        r22.writeInt(r33.size());
        Iterator r34 = r33.iterator();
    L4:
        if (r34.hasNext() == false) goto L6;
        r22.writeFloat(((Number) r34.next()).floatValue());
        goto L4
    L6:
        r22.writeFloat(this.f970c);
        List r35 = this.f971d;
        r22.writeInt(r35.size());
        Iterator r36 = r35.iterator();
    L8:
        if (r36.hasNext() == false) goto L10;
        r22.writeFloat(((Number) r36.next()).floatValue());
        goto L8
    L10:
        r22.writeString(this.f972e);
        List r37 = this.f973f;
        r22.writeInt(r37.size());
        Iterator r38 = r37.iterator();
    L12:
        if (r38.hasNext() == false) goto L14;
        r22.writeFloat(((Number) r38.next()).floatValue());
        goto L12
    L14:
        List r39 = this.f974l;
        r22.writeInt(r39.size());
        Iterator r310 = r39.iterator();
    L16:
        if (r310.hasNext() == false) goto L18;
        r22.writeFloat(((Number) r310.next()).floatValue());
        goto L16
    L18:
        r22.writeInt(this.f975m ? 1 : 0);
        r22.writeInt(this.f976n ? 1 : 0);
        int r311 = this.f977o;
        if (r311 != 1) goto L21;
        String r312 = "MAP";
    L26:
        r22.writeString(r312);
        r22.writeFloat(this.f978p);
        r22.writeString(this.f979q);
        r22.writeString(this.f980r);
        r22.writeString(this.f981s);
        r22.writeInt(this.f982t);
        r22.writeString(this.f983u);
        r22.writeFloat(this.f984v);
        r22.writeString(this.f985w);
        r22.writeStringList(this.f986x);
        r22.writeStringList(this.f987y);
        int r313 = this.f988z;
        if (r313 != 1) goto L29;
        String r314 = "SEA";
    L34:
        r22.writeString(r314);
        r22.writeString(this.f966A);
        r22.writeString(this.f967B);
        return;
    L29:
        if (r313 != 2) goto L32;
        r314 = "GROUND";
        goto L34
    L32:
        throw null;
    L21:
        if (r311 != 2) goto L24;
        r312 = "VIEWPORT";
        goto L26
    L24:
        throw null;
    }
}
