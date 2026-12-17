package a2;

import S.C0464d;
import java.util.List;
import o5.C1514n;
import p5.AbstractC1546l;

/* loaded from: classes.dex */
public final /* synthetic */ class A0 implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7659a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ S.X f7660b;

    public /* synthetic */ A0(S.X r12, int r22) {
        this.f7659a = r22;
        this.f7660b = r12;
    }

    @Override // B5.a
    public final Object invoke() {
        boolean r02 = true;
        C1514n r22 = C1514n.f14137a;
        S.X r32 = this.f7660b;
        switch(this.f7659a) {
            case 0: goto L36;
            case 1: goto L34;
            case 2: goto L32;
            case 3: goto L31;
            case 4: goto L25;
            case 5: goto L22;
            case 6: goto L20;
            case 7: goto L18;
            case 8: goto L16;
            case 9: goto L14;
            case 10: goto L12;
            case 11: goto L10;
            case 12: goto L8;
            case 13: goto L6;
            default: goto L4;
        };
    L4:
        List r03 = W2.f8096a;
        r32.setValue(Boolean.FALSE);
        return r22;
    L6:
        List r04 = W2.f8096a;
        r32.setValue(Boolean.FALSE);
        return r22;
    L8:
        List r05 = W2.f8096a;
        r32.setValue(Boolean.TRUE);
        return r22;
    L10:
        List r06 = W2.f8096a;
        r32.setValue(Boolean.TRUE);
        return r22;
    L12:
        r32.setValue(Boolean.FALSE);
        return r22;
    L14:
        r32.setValue(AbstractC1546l.e0(new P1[]{P1.f7951s, P1.f7955w}));
        return r22;
    L16:
        r32.setValue(Boolean.TRUE);
        return r22;
    L18:
        r32.setValue(Boolean.FALSE);
        return r22;
    L20:
        r32.setValue(Boolean.FALSE);
        return r22;
    L22:
        r32.setValue(EnumC0643w1.f8655e);
        return r22;
    L32:
        r32.setValue(Boolean.FALSE);
        return r22;
    L34:
        r32.setValue(EnumC0643w1.f8654d);
        return r22;
    L36:
        r32.setValue(EnumC0643w1.f8654d);
        return r22;
    L25:
        if (((c3) r32.getValue()) == c3.f8216c) goto L29;
        r02 = false;
    L29:
        return C0464d.M(Boolean.valueOf(r02), S.Q.f6396f);
    L31:
        return C0464d.M((String) r32.getValue(), S.Q.f6396f);
    }
}
