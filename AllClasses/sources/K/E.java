package K;

import D0.AbstractC0124f;
import D1.C0159p;
import O.C0344a;
import O5.C0391q;
import O5.C0393t;
import O5.InterfaceC0383i;
import com.mapbox.geojson.Point;
import java.util.ArrayList;
import java.util.Arrays;
import k0.C1243c;
import l0.C1292u;
import o.v1;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u.C1750c;
import u5.AbstractC1789i;

/* loaded from: classes.dex */
public final class E implements InterfaceC0383i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3169a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3170b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3171c;

    public /* synthetic */ E(int r12, Object r22, Object r32) {
        this.f3169a = r12;
        this.f3171c = r22;
        this.f3170b = r32;
    }

    /* JADX WARN: Type inference failed for: r10v5, types: [B5.e, u5.i] */
    @Override // O5.InterfaceC0383i
    public final Object b(Object r22, InterfaceC1690d r23) {
        Object r12 = r22;
        boolean r6 = false;
        Object r7 = this.f3170b;
        C1514n r9 = C1514n.f14137a;
        Object r10 = this.f3171c;
        switch(this.f3169a) {
            case 0: goto L112;
            case 1: goto L93;
            case 2: goto L82;
            case 3: goto L54;
            case 4: goto L33;
            case 5: goto L16;
            case 6: goto L12;
            default: goto L4;
        };
    L4:
        z.i r13 = (z.i) r12;
        ArrayList r102 = (ArrayList) r10;
        if ((r13 instanceof z.d) == false) goto L8;
        r102.add(r13);
    L10:
        ((S.X) r7).setValue(Boolean.valueOf(!r102.isEmpty()));
        return r9;
    L8:
        if ((r13 instanceof z.e) == false) goto L10;
        r102.remove(((z.e) r13).f17123a);
        goto L10
    L12:
        Point r14 = (Point) r12;
        kotlin.jvm.internal.l.f(r14, "it");
        Point[] r24 = {r14};
        ((v1) r7).getClass();
        Q4.r r103 = (Q4.r) r10;
        r103.getClass();
        Q4.v r15 = r103.f5922c;
        if (r15 == null) goto L15;
        r15.c((Point[]) Arrays.copyOf(r24, 1));
    L15:
        return r9;
    L16:
        z.i r16 = (z.i) r12;
        kotlin.jvm.internal.v r104 = (kotlin.jvm.internal.v) r10;
        if ((r16 instanceof z.l) == false) goto L20;
        r104.f12979a++;
    L26:
        if (r104.f12979a <= 0) goto L28;
        r6 = true;
    L28:
        P.v1 r72 = (P.v1) r7;
        if (r72.f5467u == r6) goto L31;
        r72.f5467u = r6;
        AbstractC0124f.o(r72);
    L31:
        return r9;
    L20:
        if ((r16 instanceof z.m) == false) goto L23;
        r104.f12979a--;
        goto L26
    L23:
        if ((r16 instanceof z.k) == false) goto L26;
        r104.f12979a--;
        goto L26
    L82:
        z.i r17 = (z.i) r12;
        O.w r105 = (O.w) r10;
        if ((r17 instanceof z.n) == true) goto L85;
        O.D r25 = r105.f4449x;
        if (r25 != null) goto L91;
        r25 = new O.D(r105.f4448w, r105.f4445t);
        AbstractC0124f.n(r105);
        r105.f4449x = r25;
    L91:
        r25.i(r17, (L5.D) r7);
    L92:
        return r9;
    L85:
        if (r105.f4442A == false) goto L87;
        r105.w0((z.n) r17);
        goto L92
    L87:
        r105.f4443B.a(r17);
        goto L92
    L93:
        z.i r18 = (z.i) r12;
        C0344a r106 = (C0344a) r10;
        if ((r18 instanceof z.l) == false) goto L101;
        z.l r122 = (z.l) r18;
        O.r r19 = r106.f4375m;
        if (r19 != null) goto L99;
        r19 = O.A.a(r106.f4374l);
        r106.f4375m = r19;
        kotlin.jvm.internal.l.d(r19);
    L99:
        O.t r110 = r19.a(r106);
        r110.b(r122, r106.f4370c, r106.f4378p, r106.f4379q, ((C1292u) r106.f4372e.getValue()).f13072a, ((O.h) r106.f4373f.getValue()).f4399d, r106.f4380r);
        r106.f4376n.setValue(r110);
    L111:
        return r9;
    L101:
        if ((r18 instanceof z.m) == false) goto L106;
        z.l r111 = ((z.m) r18).f17131a;
        O.t r112 = (O.t) r106.f4376n.getValue();
        if (r112 == null) goto L111;
        r112.d();
        goto L111
    L106:
        if ((r18 instanceof z.k) == false) goto L110;
        z.l r113 = ((z.k) r18).f17129a;
        O.t r114 = (O.t) r106.f4376n.getValue();
        if (r114 == null) goto L111;
        r114.d();
        goto L111
    L110:
        r106.f4369b.i(r18, (L5.D) r7);
        goto L111
    L112:
        long r42 = ((C1243c) r12).f12873a;
        C1750c r107 = (C1750c) r10;
        if (I2.b.I(((C1243c) r107.c()).f12873a) == true) goto L115;
    L120:
        Object r115 = r107.d(new C1243c(r42), r23);
        if (r115 == EnumC1740a.f15587a) goto L123;
        return r9;
    L123:
        return r115;
    L115:
        if (I2.b.I(r42) == false) goto L120;
        if (C1243c.e(((C1243c) r107.c()).f12873a) == C1243c.e(r42)) goto L120;
        L5.F.x((L5.D) r7, null, new D(r107, r42, null), 3);
        return r9;
    L33:
        if ((r23 instanceof C0393t) == false) goto L37;
        C0393t r32 = (C0393t) r23;
        int r62 = r32.f4744c;
        if ((r62 & Integer.MIN_VALUE) == 0) goto L37;
        r32.f4744c = r62 - Integer.MIN_VALUE;
    L38:
        Object r26 = r32.f4743b;
        EnumC1740a r52 = EnumC1740a.f15587a;
        int r63 = r32.f4744c;
        if (r63 == 0) goto L44;
        if (r63 != 1) goto L43;
        r12 = r32.f4746e;
        E r33 = r32.f4742a;
        K2.h.R(r26);
    L49:
        if (((Boolean) r26).booleanValue() == false) goto L124;
        ((kotlin.jvm.internal.x) r33.f3170b).f12981a = r12;
        throw new P5.a(r33);
    L124:
        return r9;
    L43:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L44:
        K2.h.R(r26);
        r32.f4742a = this;
        r32.f4746e = r12;
        r32.f4744c = 1;
        r26 = ((AbstractC1789i) r10).invoke(r12, r32);
        if (r26 == r52) goto L50;
        r33 = this;
        goto L49
    L50:
        return r52;
    L37:
        r32 = new C0393t(this, r23);
        goto L38
    L54:
        if ((r23 instanceof C0391q) == false) goto L58;
        C0391q r73 = (C0391q) r23;
        int r11 = r73.f4734c;
        if ((r11 & Integer.MIN_VALUE) == 0) goto L58;
        r73.f4734c = r11 - Integer.MIN_VALUE;
    L59:
        Object r27 = r73.f4733b;
        EnumC1740a r53 = EnumC1740a.f15587a;
        int r116 = r73.f4734c;
        if (r116 == 0) goto L67;
        if (r116 == 1) goto L66;
        if (r116 != 2) goto L65;
        E r117 = r73.f4732a;
        K2.h.R(r27);
    L77:
        E r43 = r117;
        r6 = true;
    L78:
        if (r6 == false) goto L81;
        return r9;
    L81:
        throw new P5.a(r43);
    L65:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L66:
        r12 = r73.f4736e;
        r43 = r73.f4732a;
        K2.h.R(r27);
    L72:
        if (((Boolean) r27).booleanValue() == false) goto L78;
        InterfaceC0383i r28 = (InterfaceC0383i) r43.f3170b;
        r73.f4732a = r43;
        r73.f4736e = null;
        r73.f4734c = 2;
        if (r28.b(r12, r73) == r53) goto L79;
        r117 = r43;
    L79:
        return r53;
    L67:
        K2.h.R(r27);
        r73.f4732a = this;
        r73.f4736e = r12;
        r73.f4734c = 1;
        r27 = ((C0159p) r10).invoke(r12, r73);
        if (r27 == r53) goto L79;
        r43 = this;
    L58:
        r73 = new C0391q(this, r23);
        goto L59
    }

    /* JADX WARN: Multi-variable type inference failed */
    public E(B5.e r22, kotlin.jvm.internal.x r32) {
        this.f3169a = 4;
        this.f3171c = (AbstractC1789i) r22;
        this.f3170b = r32;
    }
}
