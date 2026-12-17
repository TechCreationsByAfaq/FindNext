package x3;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import m3.AbstractC1368c;
import y3.AbstractC1968g;
import y3.C1969h;

/* renamed from: x3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1942c {

    /* renamed from: a, reason: collision with root package name */
    public final int f16891a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC1368c f16892b;

    public C1942c(int r12, AbstractC1368c r22) {
        this.f16891a = r12;
        this.f16892b = r22;
    }

    public static C1942c a(int r32, HashMap r42) {
        AbstractC1368c r02 = AbstractC1968g.f17069a;
        Iterator r43 = r42.entrySet().iterator();
    L4:
        if (r43.hasNext() == false) goto L7;
        Map.Entry r12 = (Map.Entry) r43.next();
        r02 = r02.k((C1969h) r12.getKey(), ((m) r12.getValue()).f16922a);
        goto L4
    L7:
        return new C1942c(r32, r02);
    }
}
