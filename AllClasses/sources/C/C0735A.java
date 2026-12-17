package c;

import java.util.ListIterator;
import o5.C1514n;
import p5.C1543i;

/* renamed from: c.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0735A extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9546a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0741G f9547b;

    public /* synthetic */ C0735A(C0741G r12, int r22) {
        this.f9546a = r22;
        this.f9547b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r42) {
        switch(this.f9546a) {
            case 0: goto L16;
            default: goto L4;
        };
    L4:
        kotlin.jvm.internal.l.g((C0746b) r42, "backEvent");
        C0741G r43 = this.f9547b;
        if (r43.f9564c != null) goto L15;
        C1543i r44 = r43.f9563b;
        ListIterator r45 = r44.listIterator(r44.c());
    L8:
        if (r45.hasPrevious() == false) goto L12;
        Object r02 = r45.previous();
        if (((AbstractC0770z) r02).f9631a == false) goto L8;
    L13:
        AbstractC0770z r03 = (AbstractC0770z) r02;
        goto L15
    L12:
        r02 = null;
    L15:
        return C1514n.f14137a;
    L16:
        kotlin.jvm.internal.l.g((C0746b) r42, "backEvent");
        C0741G r46 = this.f9547b;
        C1543i r04 = r46.f9563b;
        ListIterator r05 = r04.listIterator(r04.c());
    L18:
        if (r05.hasPrevious() == false) goto L22;
        Object r12 = r05.previous();
        if (((AbstractC0770z) r12).f9631a == false) goto L18;
    L23:
        AbstractC0770z r13 = (AbstractC0770z) r12;
        if (r46.f9564c == null) goto L26;
        r46.b();
    L26:
        r46.f9564c = r13;
        return C1514n.f14137a;
    L22:
        r12 = null;
        goto L23
    }
}
