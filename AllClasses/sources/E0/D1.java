package E0;

import S.C0464d;
import S.C0480l;
import S.C0488p;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.neartrack.familygps.R;
import d0.AbstractC0968b;
import java.util.Set;
import o5.C1514n;

/* loaded from: classes.dex */
public final class D1 extends kotlin.jvm.internal.m implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1800a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E1 f1801b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a0.a f1802c;

    public /* synthetic */ D1(E1 r12, a0.a r22, int r32) {
        this.f1800a = r32;
        this.f1801b = r12;
        this.f1802c = r22;
        super(2);
    }

    @Override // B5.e
    public final Object invoke(Object r7, Object r8) {
        switch(this.f1800a) {
            case 0: goto L52;
            default: goto L4;
        };
    L4:
        C0488p r72 = (C0488p) r7;
        if ((((Number) r8).intValue() & 3) == 2) goto L7;
    L10:
        E1 r82 = this.f1801b;
        Object r02 = r82.f1807a.getTag(R.id.inspection_slot_table_set);
        if ((r02 instanceof Set) == true) goto L13;
    L17:
        boolean r22 = false;
    L19:
        if (r22 == false) goto L21;
        Set r03 = (Set) r02;
    L22:
        B r23 = r82.f1807a;
        if (r03 != null) goto L39;
        Object r04 = r23.getParent();
        if ((r04 instanceof View) == false) goto L27;
        View r05 = (View) r04;
    L28:
        if (r05 == null) goto L30;
        Object r06 = r05.getTag(R.id.inspection_slot_table_set);
    L32:
        if ((r06 instanceof Set) == true) goto L34;
    L38:
        r03 = null;
        goto L39
    L34:
        if ((r06 instanceof C5.a) == true) goto L36;
    L37:
        r03 = (Set) r06;
        goto L39
    L36:
        if ((r06 instanceof C5.f) == false) goto L38;
    L30:
        r06 = null;
        goto L32
    L27:
        r05 = null;
    L39:
        if (r03 == null) goto L41;
        r03.add(r72.f6499c);
        r72.f6510p = true;
        r72.f6485B = true;
        r72.f6499c.e();
        r72.f6490G.e();
        S.A0 r12 = r72.f6491H;
        S.y0 r32 = r12.f6294a;
        r12.f6298e = r32.f6618n;
        r12.f6299f = r32.f6619o;
    L41:
        boolean r13 = r72.h(r82);
        Object r33 = r72.I();
        S.Q r52 = C0480l.f6456a;
        if (r13 == true) goto L44;
        if (r33 == r52) goto L44;
    L45:
        C0464d.f((B5.e) r33, r72, r23);
        boolean r14 = r72.h(r82);
        Object r34 = r72.I();
        if (r14 == true) goto L48;
        if (r34 == r52) goto L48;
    L49:
        C0464d.f((B5.e) r34, r72, r23);
        C0464d.a(AbstractC0968b.f11024a.a(r03), a0.f.b(-1193460702, new D1(r82, this.f1802c, 0), r72), r72, 56);
    L51:
        return C1514n.f14137a;
    L48:
        r34 = new C1(r82, null);
        r72.c0(r34);
    L44:
        r33 = new B1(r82, null);
        r72.c0(r33);
        goto L45
    L21:
        r03 = null;
        goto L22
    L13:
        if ((r02 instanceof C5.a) == true) goto L15;
    L16:
        r22 = true;
        goto L19
    L15:
        if ((r02 instanceof C5.f) == false) goto L17;
    L7:
        if (r72.z() == false) goto L10;
        r72.N();
        goto L51
    L52:
        C0488p r73 = (C0488p) r7;
        if ((((Number) r8).intValue() & 3) == 2) goto L55;
    L58:
        AndroidCompositionLocals_androidKt.a(this.f1801b.f1807a, this.f1802c, r73, 0);
    L60:
        return C1514n.f14137a;
    L55:
        if (r73.z() == false) goto L58;
        r73.N();
        goto L60
    }
}
