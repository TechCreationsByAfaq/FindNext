package D3;

import O5.S;
import a2.C0642w0;
import a2.X0;
import android.content.Context;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import k0.C1246f;
import l0.C1292u;
import n0.C1393h;
import n0.InterfaceC1389d;
import o5.C1514n;
import p5.AbstractC1535a;
import p5.AbstractC1539e;
import u.G;

/* loaded from: classes.dex */
public final /* synthetic */ class k implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1586a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1587b;

    public /* synthetic */ k(Object r12, int r22) {
        this.f1586a = r22;
        this.f1587b = r12;
    }

    @Override // B5.c
    public final Object invoke(Object r15) {
        C1514n r32 = C1514n.f14137a;
        Object r42 = this.f1587b;
        switch(this.f1586a) {
            case 0: goto L25;
            case 1: goto L22;
            case 2: goto L19;
            case 3: goto L15;
            default: goto L4;
        };
    L4:
        Map.Entry r152 = (Map.Entry) r15;
        kotlin.jvm.internal.l.g(r152, "it");
        AbstractC1539e r43 = (AbstractC1539e) r42;
        StringBuilder r02 = new StringBuilder();
        Object r12 = r152.getKey();
        String r22 = "(this Map)";
        if (r12 != r43) goto L7;
        String r13 = "(this Map)";
    L8:
        r02.append(r13);
        r02.append('=');
        Object r153 = r152.getValue();
        if (r153 == r43) goto L12;
        r22 = String.valueOf(r153);
    L12:
        r02.append(r22);
        return r02.toString();
    L7:
        r13 = String.valueOf(r12);
        goto L8
    L19:
        InterfaceC1389d r154 = (InterfaceC1389d) r15;
        kotlin.jvm.internal.l.g(r154, "$this$Canvas");
        float r03 = ((Number) ((G) r42).f15612d.getValue()).floatValue();
        f5.f.f(r154, C1292u.b((1.0f - r03) * 0.65f, X0.f8099a), ((r03 * 0.2f) + 0.176f) * C1246f.c(r154.e()), 0, new C1393h(r154.t(3), 0.0f, 0, 0, 30), 108);
        return r32;
    L25:
        H1.b r155 = (H1.b) r15;
        n r44 = (n) r42;
        r44.getClass();
        Iterator r33 = r155.a().entrySet().iterator();
        long r7 = 0;
    L27:
        if (r33.hasNext() == false) goto L38;
        Map.Entry r9 = (Map.Entry) r33.next();
        if ((r9.getValue() instanceof Set) == false) goto L27;
        H1.e r10 = (H1.e) r9.getKey();
        Set r92 = (Set) r9.getValue();
        String r11 = r44.d(System.currentTimeMillis());
        if (r92.contains(r11) == true) goto L32;
        r155.c(r10);
        goto L27
    L32:
        Object[] r93 = {r11};
        HashSet r112 = new HashSet(1);
        Object r94 = r93[0];
        Objects.requireNonNull(r94);
        if (r112.add(r94) == false) goto L36;
        r155.d(r10, Collections.unmodifiableSet(r112));
        r7 = r7 + 1;
        goto L27
    L36:
        throw new IllegalArgumentException("duplicate element: " + r94);
    L38:
        H1.e r14 = n.f1593c;
        if (r7 != 0) goto L41;
        r155.c(r14);
    L42:
        return null;
    L41:
        r155.d(r14, Long.valueOf(r7));
        goto L42
    L15:
        if (r15 != ((AbstractC1535a) r42)) goto L18;
        return "(this Collection)";
    L18:
        return String.valueOf(r15);
    L22:
        if (((Boolean) r15).booleanValue() == true) goto L24;
        S r156 = C0642w0.f8647a;
        C0642w0.b((Context) r42, null);
    L24:
        return r32;
    }
}
