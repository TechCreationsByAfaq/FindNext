package M0;

import java.util.ArrayList;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final class o extends kotlin.jvm.internal.m implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3768a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ B3.G f3769b;

    public /* synthetic */ o(B3.G r12, int r22) {
        this.f3768a = r22;
        this.f3769b = r12;
        super(0);
    }

    @Override // B5.a
    public final Object invoke() {
        switch(this.f3768a) {
            case 0: goto L21;
            default: goto L4;
        };
    L4:
        ArrayList r02 = (ArrayList) this.f3769b.f541f;
        if (r02.isEmpty() == false) goto L7;
        Object r03 = null;
    L15:
        q r04 = (q) r03;
        if (r04 == null) goto L18;
        float r05 = r04.f3776a.a();
    L20:
        return Float.valueOf(r05);
    L18:
        r05 = 0.0f;
        goto L20
    L7:
        Object r12 = r02.get(0);
        float r22 = ((q) r12).f3776a.a();
        int r32 = AbstractC1546l.d0(r02);
        int r42 = 1;
        if (1 > r32) goto L14;
    L9:
        Object r52 = r02.get(r42);
        float r6 = ((q) r52).f3776a.a();
        if (Float.compare(r22, r6) >= 0) goto L12;
        r12 = r52;
        r22 = r6;
    L12:
        if (r42 == r32) goto L14;
        r42 = r42 + 1;
    L14:
        r03 = r12;
        goto L15
    L21:
        ArrayList r06 = (ArrayList) this.f3769b.f541f;
        if (r06.isEmpty() == false) goto L24;
        Object r07 = null;
    L32:
        q r08 = (q) r07;
        if (r08 == null) goto L35;
        float r09 = r08.f3776a.f6978n.b();
    L37:
        return Float.valueOf(r09);
    L35:
        r09 = 0.0f;
        goto L37
    L24:
        Object r13 = r06.get(0);
        float r23 = ((q) r13).f3776a.f6978n.b();
        int r33 = AbstractC1546l.d0(r06);
        int r43 = 1;
        if (1 > r33) goto L31;
    L26:
        Object r53 = r06.get(r43);
        float r62 = ((q) r53).f3776a.f6978n.b();
        if (Float.compare(r23, r62) >= 0) goto L29;
        r13 = r53;
        r23 = r62;
    L29:
        if (r43 == r33) goto L31;
        r43 = r43 + 1;
    L31:
        r07 = r13;
        goto L32
    }
}
