package s4;

import com.mapbox.bindgen.Value;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.l;
import p5.AbstractC1545k;
import p5.AbstractC1546l;

/* renamed from: s4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1684a {

    /* renamed from: a, reason: collision with root package name */
    public final String f15456a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f15457b;

    public C1684a(String r12) {
        this.f15456a = r12;
        this.f15457b = new ArrayList();
    }

    public final void a(C1686c r22) {
        l.g(r22, "expression");
        this.f15457b.add(r22);
    }

    public final C1686c b() {
        if (this.f15456a.equals("match") == false) goto L28;
        C1684a r02 = new C1684a("match");
        ArrayList r12 = this.f15457b;
        int r22 = r12.size() - 1;
        Iterator r13 = r12.iterator();
        int r42 = 0;
    L6:
        if (r13.hasNext() == false) goto L26;
        Object r52 = r13.next();
        int r6 = r42 + 1;
        String r7 = null;
        if (r42 < 0) goto L23;
        C1686c r53 = (C1686c) r52;
        if ((r42 % 2) != 1) goto L22;
        if (r42 == r22) goto L22;
        l.g(r53, "<this>");
        if ((r53.getContents() instanceof List) == false) goto L22;
        Object r43 = r53.getContents();
        l.e(r43, "null cannot be cast to non-null type kotlin.collections.List<com.mapbox.bindgen.Value>");
        List r44 = (List) r43;
        Object r8 = ((Value) AbstractC1545k.u0(r44)).getContents();
        if ((r8 instanceof String) == false) goto L18;
        r7 = (String) r8;
    L18:
        if ("literal".equals(r7) == false) goto L22;
        Object r45 = ((Value) AbstractC1545k.A0(r44)).getContents();
        if ((r45 instanceof List) == false) goto L22;
        r53 = new C1686c((List) r45);
    L22:
        r02.a(r53);
        r42 = r6;
        goto L6
    L23:
        AbstractC1546l.h0();
        throw null;
    L26:
        return new C1686c(r02);
    L28:
        return new C1686c(this);
    }
}
