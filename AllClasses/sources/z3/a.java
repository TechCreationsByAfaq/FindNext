package Z3;

import K2.e;
import M1.B;
import R0.i;
import R0.k;
import R0.m;
import R0.n;
import S0.r;
import T0.b;
import T0.c;
import U1.d;
import android.content.Context;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.util.Log;
import androidx.lifecycle.U;
import androidx.lifecycle.X;
import androidx.lifecycle.Z;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.l;
import m2.InterfaceC1365a;

/* loaded from: classes.dex */
public final class a implements e, Z, n, c, d, InterfaceC1365a {

    /* renamed from: b, reason: collision with root package name */
    public static a f7622b;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7623a;

    public /* synthetic */ a(int r12) {
        this.f7623a = r12;
    }

    public static final float k(float r7, float[] r8, float[] r9) {
        float r02 = Math.abs(r7);
        float r12 = Math.signum(r7);
        int r22 = Arrays.binarySearch(r8, r02);
        if (r22 < 0) goto L5;
        float r13 = r12 * r9[r22];
    L21:
        return r13;
    L5:
        int r23 = -(r22 + 1);
        int r32 = r23 - 1;
        if (r32 < (r8.length - 1)) goto L12;
        float r03 = r8[r8.length - 1];
        float r82 = r9[r8.length - 1];
        if (r03 != 0.0f) goto L22;
        return 0.0f;
    L22:
        return (r82 / r03) * r7;
    L12:
        if (r32 != (-1)) goto L14;
        float r83 = r8[0];
        float r72 = r9[0];
        float r92 = r83;
        float r84 = 0.0f;
        float r33 = 0.0f;
    L16:
        if (r84 != r92) goto L18;
        float r04 = 0.0f;
    L19:
        r13 = r12 * (((r72 - r33) * Math.max(0.0f, Math.min(1.0f, r04))) + r33);
        goto L21
    L18:
        r04 = (r02 - r84) / (r92 - r84);
        goto L19
    L14:
        float r73 = r8[r32];
        float r85 = r8[r23];
        r33 = r9[r32];
        r84 = r73;
        r72 = r9[r23];
        r92 = r85;
        goto L16
    }

    public static Typeface l(String r22, k r32, int r42) {
        if (i.a(r42, 0) == true) goto L5;
    L11:
        if (r22 != null) goto L13;
        Typeface r23 = Typeface.DEFAULT;
    L15:
        return G2.d.e(r23, r32.f6251a, i.a(r42, 1));
    L13:
        r23 = Typeface.create(r22, 0);
        goto L15
    L5:
        if (l.c(r32, k.f6245c) == false) goto L11;
        if (r22 == null) goto L10;
        if (r22.length() != 0) goto L11;
    L10:
        return Typeface.DEFAULT;
    }

    @Override // androidx.lifecycle.Z
    public X a(Class r22) {
        switch(this.f7623a) {
            case 4: goto L7;
            default: goto L5;
        };
    L5:
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    L7:
        return new B(true);
    }

    @Override // m2.InterfaceC1365a
    public long b() {
        return SystemClock.elapsedRealtime();
    }

    @Override // U1.d
    public void c(int r42, Serializable r52) {
        switch(r42) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            case 7: goto L7;
            case 8: goto L6;
            case 9: goto L3;
            case 10: goto L5;
            case 11: goto L4;
            default: goto L3;
        };
    L3:
        String r02 = "";
    L15:
        if (r42 != 6) goto L17;
    L21:
        Log.e("ProfileInstaller", r02, (Throwable) r52);
        return;
    L17:
        if (r42 == 7) goto L21;
        if (r42 == 8) goto L21;
        Log.d("ProfileInstaller", r02);
        return;
    L4:
        r02 = "RESULT_DELETE_SKIP_FILE_SUCCESS";
        goto L15
    L5:
        r02 = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
        goto L15
    L6:
        r02 = "RESULT_PARSE_EXCEPTION";
        goto L15
    L7:
        r02 = "RESULT_IO_EXCEPTION";
        goto L15
    L8:
        r02 = "RESULT_BASELINE_PROFILE_NOT_FOUND";
        goto L15
    L9:
        r02 = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
        goto L15
    L10:
        r02 = "RESULT_NOT_WRITABLE";
        goto L15
    L11:
        r02 = "RESULT_UNSUPPORTED_ART_VERSION";
        goto L15
    L12:
        r02 = "RESULT_ALREADY_INSTALLED";
        goto L15
    L13:
        r02 = "RESULT_INSTALL_SUCCESS";
        goto L15
    }

    @Override // T0.c
    public b d() {
        return new b(v0.c.W(new T0.a(Locale.getDefault())));
    }

    @Override // R0.n
    public Typeface e(k r22, int r32) {
        return l(null, r22, r32);
    }

    @Override // androidx.lifecycle.Z
    public /* synthetic */ X f(kotlin.jvm.internal.e r22, P1.c r32) {
        int r02 = this.f7623a;
        return r.a(this, r22, r32);
    }

    @Override // K2.e
    public K2.d g(Context r42, String r52, K2.c r6) {
        K2.d r02 = new K2.d();
        int r22 = r6.d(r42, r52, true);
        r02.f3451b = r22;
        if (r22 == 0) goto L5;
        r02.f3452c = 1;
    L8:
        return r02;
    L5:
        int r43 = r6.e(r42, r52);
        r02.f3450a = r43;
        if (r43 == 0) goto L8;
        r02.f3452c = -1;
        goto L8
    }

    @Override // R0.n
    public Typeface h(m r12, k r22, int r32) {
        r12.getClass();
        return l("sans-serif", r22, r32);
    }

    @Override // androidx.lifecycle.Z
    public X i(Class r12, P1.c r22) {
        switch(this.f7623a) {
            case 4: goto L7;
            default: goto L5;
        };
    L5:
        return new U();
    L7:
        return a(r12);
    }

    @Override // T0.c
    public Locale j(String r42) {
        Locale r02 = Locale.forLanguageTag(r42);
        if (l.c(r02.toLanguageTag(), "und") == false) goto L5;
        Log.e("Locale", "The language tag " + r42 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtags delimiter and must be replaced with '-'.");
    L5:
        return r02;
    }

    @Override // U1.d
    public void q() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }
}
