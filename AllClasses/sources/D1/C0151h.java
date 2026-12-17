package D1;

import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1789i;

/* renamed from: D1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0151h extends AbstractC1789i implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public Iterator f1471a;

    /* renamed from: b, reason: collision with root package name */
    public F1.c f1472b;

    /* renamed from: c, reason: collision with root package name */
    public Object f1473c;

    /* renamed from: d, reason: collision with root package name */
    public int f1474d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f1475e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f1476f;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ ArrayList f1477l;

    public C0151h(List r12, ArrayList r22, InterfaceC1690d r32) {
        this.f1476f = r12;
        this.f1477l = r22;
        super(2, r32);
    }

    @Override // u5.AbstractC1781a
    public final InterfaceC1690d create(Object r42, InterfaceC1690d r52) {
        ArrayList r12 = this.f1477l;
        C0151h r02 = new C0151h(this.f1476f, r12, r52);
        r02.f1475e = r42;
        return r02;
    }

    @Override // B5.e
    public final Object invoke(Object r12, Object r22) {
        return ((C0151h) create(r12, (InterfaceC1690d) r22)).invokeSuspend(C1514n.f14137a);
    }

    @Override // u5.AbstractC1781a
    public final Object invokeSuspend(Object r11) {
        EnumC1740a r02 = EnumC1740a.f15587a;
        int r12 = this.f1474d;
        if (r12 == 0) goto L10;
        if (r12 == 1) goto L9;
        if (r12 != 2) goto L8;
        Iterator r13 = this.f1471a;
        List r42 = (List) this.f1475e;
        K2.h.R(r11);
    L12:
        if (r13.hasNext() == false) goto L24;
        F1.c r52 = (F1.c) r13.next();
        this.f1475e = r42;
        this.f1471a = r13;
        this.f1472b = r52;
        this.f1473c = r11;
        this.f1474d = 1;
        Object r6 = r52.a(r11, this);
        if (r6 != r02) goto L16;
        return r02;
    L16:
        Iterator r9 = r13;
        Object r14 = r11;
        r11 = r6;
        F1.c r62 = r52;
        Iterator r53 = r9;
    L18:
        if (((Boolean) r11).booleanValue() == false) goto L23;
        r42.add(new C0150g(r62, null));
        this.f1475e = r42;
        this.f1471a = r53;
        this.f1472b = null;
        this.f1473c = null;
        this.f1474d = 2;
        F1.e r112 = new F1.e((SharedPreferences) r62.f2245e.getValue(), r62.f2246f);
        r11 = r62.f2242b.invoke(r112, r14, this);
        if (r11 != r02) goto L22;
        return r02;
    L22:
        r13 = r53;
        goto L12
    L23:
        r11 = r14;
        r13 = r53;
        goto L12
    L24:
        return r11;
    L8:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L9:
        r14 = this.f1473c;
        F1.c r43 = this.f1472b;
        r53 = this.f1471a;
        List r63 = (List) this.f1475e;
        K2.h.R(r11);
        r62 = r43;
        r42 = r63;
        goto L18
    L10:
        K2.h.R(r11);
        r11 = this.f1475e;
        r13 = this.f1476f.iterator();
        r42 = this.f1477l;
        goto L12
    }
}
