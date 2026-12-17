package a2;

import java.util.Comparator;
import java.util.Locale;

/* renamed from: a2.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0559b0 implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8192a;

    public /* synthetic */ C0559b0(int r12) {
        this.f8192a = r12;
    }

    @Override // java.util.Comparator
    public final int compare(Object r32, Object r42) {
        switch(this.f8192a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        String r33 = ((C0594k) r32).f8377b;
        Locale r02 = Locale.ROOT;
        String r34 = r33.toLowerCase(r02);
        kotlin.jvm.internal.l.f(r34, "toLowerCase(...)");
        String r43 = ((C0594k) r42).f8377b.toLowerCase(r02);
        kotlin.jvm.internal.l.f(r43, "toLowerCase(...)");
        return K2.h.o(r34, r43);
    L6:
        String r35 = ((C0598l) r32).f8399b;
        Locale r03 = Locale.ROOT;
        String r36 = r35.toLowerCase(r03);
        kotlin.jvm.internal.l.f(r36, "toLowerCase(...)");
        String r44 = ((C0598l) r42).f8399b.toLowerCase(r03);
        kotlin.jvm.internal.l.f(r44, "toLowerCase(...)");
        return K2.h.o(r36, r44);
    }
}
