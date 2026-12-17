package S0;

import a.AbstractC0552a;
import androidx.lifecycle.X;
import androidx.lifecycle.Z;
import com.google.android.gms.internal.mlkit_code_scanner.zzad;
import com.google.android.gms.internal.mlkit_code_scanner.zzah;
import com.google.android.gms.internal.mlkit_common.zzbk;
import com.google.android.gms.internal.mlkit_common.zzbo;
import com.google.android.recaptcha.internal.zzln;
import com.mapbox.bindgen.RecordUtils;
import e0.C1000k;
import e0.C1003n;
import e0.InterfaceC1006q;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import k0.C1246f;
import s5.AbstractC1693g;

/* loaded from: classes.dex */
public abstract /* synthetic */ class r {
    public static /* synthetic */ String A(int r02) {
        switch(r02) {
            case 1: goto L27;
            case 2: goto L25;
            case 3: goto L23;
            case 4: goto L21;
            case 5: goto L19;
            case 6: goto L17;
            case 7: goto L15;
            case 8: goto L13;
            case 9: goto L11;
            case 10: goto L9;
            case 11: goto L7;
            case 12: goto L5;
            default: goto L3;
        };
    L3:
        return "null";
    L5:
        return "VALUETYPE_NOT_SET";
    L7:
        return "MAP_VALUE";
    L9:
        return "ARRAY_VALUE";
    L11:
        return "GEO_POINT_VALUE";
    L13:
        return "REFERENCE_VALUE";
    L15:
        return "BYTES_VALUE";
    L17:
        return "STRING_VALUE";
    L19:
        return "TIMESTAMP_VALUE";
    L21:
        return "DOUBLE_VALUE";
    L23:
        return "INTEGER_VALUE";
    L25:
        return "BOOLEAN_VALUE";
    L27:
        return "NULL_VALUE";
    }

    public static X a(Z r02, kotlin.jvm.internal.e r12, P1.c r22) {
        return r02.i(T3.A.y(r12), r22);
    }

    public static X0.n b(X0.n r42, X0.n r52) {
        boolean r02 = r52 instanceof X0.b;
        if (r02 == true) goto L5;
    L10:
        if (r02 == true) goto L12;
    L14:
        if (r02 == true) goto L19;
        if ((r42 instanceof X0.b) == false) goto L19;
        return r42;
    L19:
        return r52.e(new X0.m(r42, 1));
    L12:
        if ((r42 instanceof X0.b) == true) goto L14;
        return r52;
    L5:
        if ((r42 instanceof X0.b) == false) goto L10;
        X0.b r12 = (X0.b) r52;
        X0.m r22 = new X0.m(r42, 0);
        float r43 = ((X0.b) r52).f7258b;
        if (Float.isNaN(r43) == false) goto L20;
        r43 = ((Number) r22.invoke()).floatValue();
    L20:
        return new X0.b(r12.f7257a, r43);
    }

    public static int c(float r02, Y0.b r12) {
        float r03 = r12.t(r02);
        if (Float.isInfinite(r03) == false) goto L6;
        return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L6:
        return Math.round(r03);
    }

    public static InterfaceC1006q d(InterfaceC1006q r12, InterfaceC1006q r22) {
        if (r22 != C1003n.f11167a) goto L6;
        return r12;
    L6:
        return new C1000k(r12, r22);
    }

    public static float e(long r42, Y0.b r6) {
        if (Y0.n.a(Y0.m.b(r42), 4294967296L) == false) goto L14;
        float[] r02 = Z0.b.f7597a;
        if (r6.n() < 1.03f) goto L11;
        Z0.a r03 = Z0.b.a(r6.n());
        float r43 = Y0.m.c(r42);
        if (r03 != null) goto L10;
        return r6.n() * r43;
    L10:
        return r03.b(r43);
    L11:
        float r44 = Y0.m.c(r42);
        return r6.n() * r44;
    L14:
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    public static long f(long r32, Y0.b r52) {
        if (r32 != 9205357640488583168L) goto L5;
        return 9205357640488583168L;
    L5:
        return AbstractC1693g.e(r52.f0(C1246f.d(r32)), r52.f0(C1246f.b(r32)));
    }

    public static float g(long r42, Y0.b r6) {
        if (Y0.n.a(Y0.m.b(r42), 4294967296L) == false) goto L7;
        return r6.t(r6.z(r42));
    L7:
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    public static long h(long r32, Y0.b r52) {
        if (r32 != 9205357640488583168L) goto L5;
        return 9205357640488583168L;
    L5:
        return AbstractC0552a.r(r52.t(Float.intBitsToFloat((int) (r32 >> 32))), r52.t(Float.intBitsToFloat((int) (r32 & 4294967295L))));
    }

    public static long i(float r32, Y0.b r42) {
        float[] r02 = Z0.b.f7597a;
        if (r42.n() < 1.03f) goto L5;
        boolean r03 = true;
    L7:
        if (r03 == false) goto L9;
        Z0.a r04 = Z0.b.a(r42.n());
        if (r04 == null) goto L13;
        float r33 = r04.a(r32);
    L15:
        return K2.h.K(r33, 4294967296L);
    L13:
        r33 = r32 / r42.n();
        goto L15
    L9:
        return K2.h.K(r32 / r42.n(), 4294967296L);
    L5:
        r03 = false;
        goto L7
    }

    public static int j(int r02, int r12, int r22) {
        return (zzln.zzA(r02) + r12) + r22;
    }

    public static int k(int r02, int r12, int r22, int r32) {
        return ((r02 * r12) / r22) + r32;
    }

    public static zzah l(int r12) {
        zzad r02 = new zzad();
        r02.zza(r12);
        return r02.zzb();
    }

    public static zzbo m(int r12) {
        zzbk r02 = new zzbk();
        r02.zza(r12);
        return r02.zzb();
    }

    public static com.google.android.gms.internal.mlkit_vision_common.zzah n(int r12) {
        com.google.android.gms.internal.mlkit_vision_common.zzad r02 = new com.google.android.gms.internal.mlkit_vision_common.zzad();
        r02.zza(r12);
        return r02.zzb();
    }

    public static ClassCastException o(Iterator r02) {
        r02.next().getClass();
        return new ClassCastException();
    }

    public static String p(String r12, long r22) {
        return r12 + r22;
    }

    public static String q(String r12, String r22) {
        return r12 + r22;
    }

    public static String r(String r12, String r22, String r32) {
        return r12 + r22 + r32;
    }

    public static String s(String r02, StringBuilder r12, String r22) {
        r12.append(RecordUtils.fieldToString(r02));
        r12.append(r22);
        return r12.toString();
    }

    public static String t(StringBuilder r02, int r12, char r22) {
        r02.append(r12);
        r02.append(r22);
        return r02.toString();
    }

    public static String u(StringBuilder r02, String r12, String r22) {
        r02.append(r12);
        r02.append(r22);
        return r02.toString();
    }

    public static StringBuilder v(String r12, String r22, String r32) {
        StringBuilder r02 = new StringBuilder(r12);
        r02.append(r22);
        r02.append(r32);
        return r02;
    }

    public static Map w(HashMap r12) {
        return Collections.unmodifiableMap(new HashMap(r12));
    }

    public static void x(double r02, StringBuilder r22, String r32) {
        r22.append(RecordUtils.fieldToString(Double.valueOf(r02)));
        r22.append(r32);
    }

    public static void y(long r02, StringBuilder r22, String r32) {
        r22.append(RecordUtils.fieldToString(Long.valueOf(r02)));
        r22.append(r32);
    }

    public static void z(String r02, StringBuilder r12, String r22) {
        r12.append(RecordUtils.fieldToString(r02));
        r12.append(r22);
    }
}
