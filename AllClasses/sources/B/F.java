package B;

import b0.InterfaceC0722j;
import java.util.Map;

/* loaded from: classes.dex */
public final class F extends kotlin.jvm.internal.m implements B5.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f280a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0722j f281b;

    public /* synthetic */ F(InterfaceC0722j r12, int r22) {
        this.f280a = r22;
        this.f281b = r12;
        super(1);
    }

    @Override // B5.c
    public final Object invoke(Object r32) {
        switch(this.f280a) {
            case 0: goto L6;
            default: goto L4;
        };
    L4:
        InterfaceC0722j r12 = this.f281b;
        return new I(r12, (Map) r32);
    L6:
        InterfaceC0722j r02 = this.f281b;
        if (r02 == null) goto L9;
        boolean r33 = r02.b(r32);
    L11:
        return Boolean.valueOf(r33);
    L9:
        r33 = true;
        goto L11
    }
}
