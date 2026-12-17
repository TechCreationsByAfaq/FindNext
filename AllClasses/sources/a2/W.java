package a2;

import com.findnext.app.LiveLocationService;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.ArrayList;
import java.util.Iterator;
import p5.AbstractC1545k;
import p5.C1553s;
import t3.C1714b;
import t3.C1718f;
import t3.C1719g;
import t3.C1727o;
import t3.C1734v;
import t3.InterfaceC1720h;
import y3.C1969h;
import y3.C1972k;

/* loaded from: classes.dex */
public final /* synthetic */ class W implements InterfaceC1720h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8086a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8087b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8088c;

    public /* synthetic */ W(int r12, Object r22, Object r32) {
        this.f8086a = r12;
        this.f8087b = r22;
        this.f8088c = r32;
    }

    @Override // t3.InterfaceC1720h
    public final void a(Object r19, C1727o r20) {
        boolean r32 = true;
        Object r6 = this.f8088c;
        Object r7 = this.f8087b;
        switch(this.f8086a) {
            case 0: goto L38;
            case 1: goto L28;
            case 2: goto L12;
            default: goto L4;
        };
    L4:
        v3.F r8 = (v3.F) r19;
        C1714b r72 = (C1714b) r7;
        r72.getClass();
        InterfaceC1720h r62 = (InterfaceC1720h) r6;
        if (r20 == null) goto L7;
        r62.a(null, r20);
        return;
    L7:
        if (r8 != null) goto L10;
        r32 = false;
    L10:
        D5.b.B(r32, "Got event without value or error set", new Object[0]);
        r62.a(new C1734v(r72, r8, r72.f15539b), null);
        return;
    L12:
        v3.F r82 = (v3.F) r19;
        C1718f r73 = (C1718f) r7;
        r73.getClass();
        InterfaceC1720h r63 = (InterfaceC1720h) r6;
        if (r20 == null) goto L15;
        r63.a(null, r20);
        return;
    L15:
        if (r82 == null) goto L17;
        boolean r12 = true;
    L18:
        D5.b.B(r12, "Got event without value or error set", new Object[0]);
        if (r82.f16169b.f17073a.size() <= 1) goto L22;
        r32 = false;
    L22:
        D5.b.B(r32, "Too many documents returned on a document query", new Object[0]);
        C1969h r11 = r73.f15547a;
        C1972k r15 = (C1972k) r82.f16169b.f17073a.c(r11);
        FirebaseFirestore r13 = r73.f15548b;
        boolean r14 = r82.f16172e;
        if (r15 == null) goto L25;
        C1719g r22 = new C1719g(r13, r15.f17077a, r15, r14, r82.f16173f.f13416a.a(r15.f17077a));
    L26:
        r63.a(r22, null);
        return;
    L25:
        r22 = new C1719g(r13, r11, null, r14, false);
        goto L26
    L17:
        r12 = false;
        goto L18
    L28:
        C1719g r23 = (C1719g) r19;
        int r33 = LiveLocationService.f10065d;
        O5.S r34 = C0642w0.f8647a;
        C0638v0 r74 = (C0638v0) r7;
        if (C0642w0.f8647a.getValue() != r74) goto L69;
        if (r20 != null) goto L36;
        if (r23 != null) goto L33;
        return;
    L33:
        if (r23.f15552d.f15586b == false) goto L35;
        return;
    L35:
        if (kotlin.jvm.internal.l.c(r23.b("circleId"), r74.f8634b) == false) goto L36;
        return;
    L36:
        C0642w0.b((LiveLocationService) r6, "Sharing ended because your circle changed.");
        return;
    L69:
        return;
    L38:
        C1734v r24 = (C1734v) r19;
        if (r20 != null) goto L41;
        String r16 = null;
    L42:
        ((S.X) r7).setValue(r16);
        if (r24 == null) goto L45;
        Iterable r17 = r24.a();
    L46:
        if (r17 != null) goto L48;
        r17 = C1553s.f14914a;
    L48:
        ArrayList r25 = new ArrayList();
        Iterator r18 = r17.iterator();
    L50:
        if (r18.hasNext() == false) goto L60;
        C1719g r35 = (C1719g) r18.next();
        String r75 = r35.b("name");
        if (r75 != null) goto L54;
        C0598l r83 = null;
    L58:
        if (r83 == null) goto L50;
        r25.add(r83);
        goto L50
    L54:
        String r9 = r35.f15550b.f17072a.f();
        kotlin.jvm.internal.l.f(r9, "getId(...)");
        String r36 = r35.b("role");
        if (r36 != null) goto L57;
        r36 = "";
    L57:
        r83 = new C0598l(r9, r75, r36);
        goto L58
    L60:
        ((S.X) r6).setValue(AbstractC1545k.E0(r25, new C0559b0(0)));
        return;
    L45:
        r17 = null;
        goto L46
    L41:
        r16 = "Could not load circle members.";
        goto L42
    }
}
