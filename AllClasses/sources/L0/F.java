package l0;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Build;
import java.util.List;
import k0.C1243c;
import k0.C1246f;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class F extends P {

    /* renamed from: c, reason: collision with root package name */
    public final List f12989c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12990d;

    /* renamed from: e, reason: collision with root package name */
    public final long f12991e;

    public F(List r12, long r22, long r42) {
        this.f12989c = r12;
        this.f12990d = r22;
        this.f12991e = r42;
    }

    @Override // l0.P
    public final Shader b(long r23) {
        long r12 = this.f12990d;
        if (C1243c.d(r12) != Float.POSITIVE_INFINITY) goto L5;
        float r32 = C1246f.d(r23);
    L7:
        if (C1243c.e(r12) != Float.POSITIVE_INFINITY) goto L9;
        float r13 = C1246f.b(r23);
    L10:
        long r52 = this.f12991e;
        if (C1243c.d(r52) != Float.POSITIVE_INFINITY) goto L13;
        float r22 = C1246f.d(r23);
    L15:
        if (C1243c.e(r52) != Float.POSITIVE_INFINITY) goto L17;
        float r42 = C1246f.b(r23);
    L18:
        long r53 = I2.b.j(r32, r13);
        long r14 = I2.b.j(r22, r42);
        List r33 = this.f12989c;
        if (r33.size() < 2) goto L79;
        int r10 = 1;
        if (Build.VERSION.SDK_INT < 26) goto L23;
        int r132 = 0;
    L29:
        float r15 = C1243c.d(r53);
        float r16 = C1243c.e(r53);
        float r17 = C1243c.d(r14);
        float r18 = C1243c.e(r14);
        if (Build.VERSION.SDK_INT < 26) goto L35;
        int r19 = r33.size();
        int[] r24 = new int[r19];
        int r54 = 0;
    L32:
        if (r54 >= r19) goto L34;
        r24[r54] = M.D(((C1292u) r33.get(r54)).f13072a);
        r54 = r54 + 1;
        goto L32
    L34:
        int[] r192 = r24;
    L48:
        if (r132 != 0) goto L51;
        float[] r110 = null;
    L50:
        float[] r20 = r110;
        if (M.t(0, 0) == false) goto L64;
        Shader.TileMode r111 = Shader.TileMode.CLAMP;
    L77:
        return new LinearGradient(r15, r16, r17, r18, r192, r20, r111);
    L64:
        if (M.t(0, 1) == false) goto L67;
        r111 = Shader.TileMode.REPEAT;
        goto L77
    L67:
        if (M.t(0, 2) == false) goto L70;
        r111 = Shader.TileMode.MIRROR;
        goto L77
    L70:
        if (M.t(0, 3) == true) goto L72;
        r111 = Shader.TileMode.CLAMP;
        goto L77
    L72:
        if (Build.VERSION.SDK_INT < 31) goto L74;
        r111 = V.f13034a.b();
        goto L77
    L74:
        r111 = Shader.TileMode.CLAMP;
        goto L77
    L51:
        r110 = new float[r33.size() + r132];
        r110[0] = 0.0f;
        int r25 = AbstractC1546l.d0(r33);
        int r55 = 1;
        int r6 = 1;
    L52:
        if (r55 >= r25) goto L58;
        long r7 = ((C1292u) r33.get(r55)).f13072a;
        float r102 = r55 / AbstractC1546l.d0(r33);
        int r11 = r6 + 1;
        r110[r6] = r102;
        if (C1292u.d(r7) != 0.0f) goto L56;
        r6 = r6 + 2;
        r110[r11] = r102;
    L57:
        r55 = r55 + 1;
        goto L52
    L56:
        r6 = r11;
        goto L57
    L58:
        r110[r6] = 1.0f;
        goto L50
    L35:
        int[] r112 = new int[r33.size() + r132];
        int r26 = AbstractC1546l.d0(r33);
        int r56 = r33.size();
        int r62 = 0;
        int r113 = 0;
    L36:
        if (r62 >= r56) goto L47;
        long r72 = ((C1292u) r33.get(r62)).f13072a;
        if (C1292u.d(r72) != 0.0f) goto L45;
        if (r62 != 0) goto L41;
        r112[r113] = M.D(C1292u.b(0.0f, ((C1292u) r33.get(r10)).f13072a));
        r113 = r113 + 1;
    L46:
        r62 = r62 + 1;
        r10 = 1;
        goto L36
    L41:
        int r142 = r113;
        if (r62 != r26) goto L44;
        r113 = r142 + 1;
        r112[r142] = M.D(C1292u.b(0.0f, ((C1292u) r33.get(r62 - 1)).f13072a));
        goto L46
    L44:
        r112[r142] = M.D(C1292u.b(0.0f, ((C1292u) r33.get(r62 - 1)).f13072a));
        r112[r142 + 1] = M.D(C1292u.b(0.0f, ((C1292u) r33.get(r62 + 1)).f13072a));
        r113 = r142 + 2;
        goto L46
    L45:
        int r143 = r113;
        r113 = r143 + 1;
        r112[r143] = M.D(r72);
        goto L46
    L47:
        r192 = r112;
        goto L48
    L23:
        int r43 = AbstractC1546l.d0(r33);
        int r122 = 1;
        r132 = 0;
    L24:
        if (r122 >= r43) goto L29;
        if (C1292u.d(((C1292u) r33.get(r122)).f13072a) != 0.0f) goto L28;
        r132 = r132 + 1;
    L28:
        r122 = r122 + 1;
        goto L24
    L79:
        throw new IllegalArgumentException("colors must have length of at least 2 if colorStops is omitted.");
    L17:
        r42 = C1243c.e(r52);
        goto L18
    L13:
        r22 = C1243c.d(r52);
        goto L15
    L9:
        r13 = C1243c.e(r12);
        goto L10
    L5:
        r32 = C1243c.d(r12);
        goto L7
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof F) == true) goto L8;
        return false;
    L8:
        F r82 = (F) r8;
        List r12 = r82.f12989c;
        if (this.f12989c.equals(r12) == true) goto L12;
        return false;
    L12:
        if (kotlin.jvm.internal.l.c(null, null) == true) goto L15;
        return false;
    L15:
        if (C1243c.b(this.f12990d, r82.f12990d) == true) goto L18;
        return false;
    L18:
        if (C1243c.b(this.f12991e, r82.f12991e) == true) goto L21;
        return false;
    L21:
        if (M.t(0, 0) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public final int hashCode() {
        int r02 = this.f12989c.hashCode() * 961;
        int r12 = (C1243c.f(this.f12990d) + r02) * 31;
        return (C1243c.f(this.f12991e) + r12) * 31;
    }

    public final String toString() {
        long r02 = this.f12990d;
        String r32 = "";
        if (I2.b.G(r02) == false) goto L5;
        String r03 = "start=" + C1243c.k(r02) + ", ";
    L6:
        long r12 = this.f12991e;
        if (I2.b.G(r12) == false) goto L9;
        r32 = "end=" + C1243c.k(r12) + ", ";
    L9:
        StringBuilder r13 = new StringBuilder("LinearGradient(colors=");
        r13.append(this.f12989c);
        r13.append(", stops=null, ");
        r13.append(r03);
        r13.append(r32);
        r13.append("tileMode=");
        if (M.t(0, 0) == false) goto L13;
        String r04 = "Clamp";
    L22:
        r13.append(r04);
        r13.append(')');
        return r13.toString();
    L13:
        if (M.t(0, 1) == false) goto L16;
        r04 = "Repeated";
        goto L22
    L16:
        if (M.t(0, 2) == false) goto L19;
        r04 = "Mirror";
        goto L22
    L19:
        if (M.t(0, 3) == false) goto L21;
        r04 = "Decal";
        goto L22
    L21:
        r04 = "Unknown";
        goto L22
    L5:
        r03 = "";
        goto L6
    }
}
