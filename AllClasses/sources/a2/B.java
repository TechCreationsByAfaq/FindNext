package a2;

import S.C0464d;
import S.C0488p;
import com.mapbox.geojson.Point;
import e0.InterfaceC1006q;
import java.io.Serializable;
import o5.C1514n;

/* loaded from: classes.dex */
public final /* synthetic */ class B implements B5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7671a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7672b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7673c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7674d;

    public /* synthetic */ B(String r12, B5.a r22, B5.c r32, int r42) {
        this.f7671a = 2;
        this.f7672b = r12;
        this.f7674d = r22;
        this.f7673c = r32;
    }

    @Override // B5.e
    public final Object invoke(Object r42, Object r52) {
        int r02 = this.f7671a;
        C0488p r43 = (C0488p) r42;
        ((Integer) r52).getClass();
        switch(r02) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L4;
        };
    L4:
        int r53 = C0464d.W(1);
        B5.a r03 = (B5.a) this.f7674d;
        B5.c r12 = (B5.c) this.f7673c;
        AbstractC0639v1.a(this.f7672b, r03, r12, r43, r53);
        return C1514n.f14137a;
    L6:
        int r54 = C0464d.W(385);
        Point r04 = (Point) this.f7673c;
        InterfaceC1006q r13 = (InterfaceC1006q) this.f7674d;
        AbstractC0623r1.g(this.f7672b, r04, r13, r43, r54);
        return C1514n.f14137a;
    L8:
        int r55 = C0464d.W(55);
        I2.b.e(this.f7672b, (String) this.f7673c, (B5.a) this.f7674d, r43, r55);
        return C1514n.f14137a;
    }

    public /* synthetic */ B(String r12, Serializable r22, Object r32, int r42, int r52) {
        this.f7671a = r52;
        this.f7672b = r12;
        this.f7673c = r22;
        this.f7674d = r32;
    }
}
