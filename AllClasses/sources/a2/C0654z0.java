package a2;

import E0.C0206p;
import S.C0480l;
import S.C0488p;
import android.content.SharedPreferences;
import com.findnext.app.MainActivity;
import o5.C1514n;

/* renamed from: a2.z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0654z0 implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8706a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MainActivity f8707b;

    public /* synthetic */ C0654z0(MainActivity r12, int r22) {
        this.f8706a = r22;
        this.f8707b = r12;
    }

    @Override // B5.e
    public final Object invoke(Object r11, Object r12) {
        switch(this.f8706a) {
            case 0: goto L13;
            default: goto L4;
        };
    L4:
        C0488p r112 = (C0488p) r11;
        if ((((Number) r12).intValue() & 3) == 2) goto L7;
    L10:
        X0.e(a0.f.b(-1407318040, new C0654z0(this.f8707b, 0), r112), r112, 6);
    L12:
        return C1514n.f14137a;
    L7:
        if (r112.z() == false) goto L10;
        r112.N();
        goto L12
    L13:
        C0488p r113 = (C0488p) r11;
        if ((((Number) r12).intValue() & 3) == 2) goto L16;
    L19:
        MainActivity r22 = this.f8707b;
        SharedPreferences r122 = r22.getSharedPreferences("findnext", 0);
        kotlin.jvm.internal.l.f(r122, "getSharedPreferences(...)");
        r113.T(-695784635);
        boolean r02 = r113.f(r22);
        Object r13 = r113.I();
        if (r02 == false) goto L22;
    L23:
        C0206p r9 = new C0206p(0, r22, MainActivity.class, "finish", "finish()V", 0, 3);
        r113.c0(r9);
        r13 = r9;
    L24:
        r113.p(false);
        X0.d(r122, (B5.a) ((I5.e) r13), r113, 0);
    L26:
        return C1514n.f14137a;
    L22:
        if (r13 != C0480l.f6456a) goto L24;
    L16:
        if (r113.z() == false) goto L19;
        r113.N();
        goto L26
    }
}
