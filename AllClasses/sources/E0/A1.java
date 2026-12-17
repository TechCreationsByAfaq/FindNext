package E0;

import L5.AbstractC0283a;
import O5.InterfaceC0382h;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import com.neartrack.familygps.R;
import d4.AbstractC0984a;
import java.util.LinkedHashMap;
import s5.C1691e;
import s5.InterfaceC1696j;

/* loaded from: classes.dex */
public abstract class A1 {

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f1719a = null;

    static {
        f1719a = new LinkedHashMap();
    }

    public static final O5.P a(Context r12) {
        LinkedHashMap r02 = f1719a;
        monitor-enter(r02);
        Object r13 = r02.get(r12);     // Catch: Throwable -> L20
        if (r13 != null) goto L22;
        ContentResolver r32 = r12.getContentResolver();     // Catch: Throwable -> L20
        Uri r42 = Settings.Global.getUriFor("animator_duration_scale");     // Catch: Throwable -> L20
        N5.c r6 = I2.b.b(-1, 6, null);     // Catch: Throwable -> L20
        x2.i r22 = new x2.i(new z1(r32, r42, new A1.a(r6, T3.A.s(Looper.getMainLooper())), r6, r12, null));     // Catch: Throwable -> L20
        L5.E0 r14 = L5.F.c();     // Catch: Throwable -> L20
        S5.e r33 = L5.P.f3565a;     // Catch: Throwable -> L20
        InterfaceC1696j r15 = AbstractC0984a.M(r14, Q5.m.f5990a);     // Catch: Throwable -> L20
        O5.O r52 = O5.L.a(3);     // Catch: Throwable -> L20
        Float r8 = Float.valueOf(Settings.Global.getFloat(r12.getContentResolver(), "animator_duration_scale", 1.0f));     // Catch: Throwable -> L20
        O5.K r23 = O5.H.g(r22);     // Catch: Throwable -> L20
        O5.S r34 = O5.H.b(r8);     // Catch: Throwable -> L20
        InterfaceC1696j r10 = (InterfaceC1696j) r23.f4660d;     // Catch: Throwable -> L20
        InterfaceC0382h r62 = (InterfaceC0382h) r23.f4658b;     // Catch: Throwable -> L20
        if (r52.equals(O5.L.f4661a) == false) goto L9;
        L5.E r24 = L5.E.f3536a;     // Catch: Throwable -> L20
    L10:
        O5.y r11 = new O5.y(r52, r62, r34, r8, null);     // Catch: Throwable -> L20
        InterfaceC1696j r16 = L5.F.k(r15, r10, true);     // Catch: Throwable -> L20
        S5.e r53 = L5.P.f3565a;     // Catch: Throwable -> L20
        if (r16 == r53) goto L16;
        if (r16.get(C1691e.f15463a) != null) goto L16;
        r16 = r16.plus(r53);     // Catch: Throwable -> L20
    L16:
        if (r24 != L5.E.f3537b) goto L18;
        AbstractC0283a r43 = new L5.w0(r16, r11);     // Catch: Throwable -> L20
    L19:
        r43.Z(r24, r43, r11);     // Catch: Throwable -> L20
        r13 = new O5.C(r34);     // Catch: Throwable -> L20
        r02.put(r12, r13);     // Catch: Throwable -> L20
        goto L22
    L18:
        r43 = new L5.D0(r16, true);     // Catch: Throwable -> L20
        goto L19
    L9:
        r24 = L5.E.f3539d;     // Catch: Throwable -> L20
    L22:
        O5.P r17 = (O5.P) r13;     // Catch: Throwable -> L20
        monitor-exit(r02);
        return r17;
    L20:
        th = move-exception;
        throw th;
    }

    public static final S.r b(View r12) {
        Object r13 = r12.getTag(R.id.androidx_compose_ui_view_composition_context);
        if ((r13 instanceof S.r) == true) goto L7;
        return null;
    L7:
        return (S.r) r13;
    }
}
