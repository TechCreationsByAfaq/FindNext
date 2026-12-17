package J5;

import java.util.Iterator;
import o5.InterfaceC1503c;

/* loaded from: classes.dex */
public final class g implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3139a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3140b;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1503c f3141c;

    public /* synthetic */ g(Object r12, B5.c r22, int r32) {
        this.f3139a = r32;
        this.f3140b = r12;
        this.f3141c = r22;
    }

    @Override // J5.i
    public final Iterator iterator() {
        switch(this.f3139a) {
            case 0: goto L11;
            case 1: goto L9;
            case 2: goto L7;
            default: goto L5;
        };
    L5:
        return new K5.b(this);
    L7:
        return new q(this);
    L9:
        return new h(this);
    L11:
        return new f(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g(i r22, B5.c r32) {
        this.f3139a = 2;
        this.f3140b = r22;
        this.f3141c = (kotlin.jvm.internal.m) r32;
    }

    public g(String r22, K5.n r32) {
        this.f3139a = 3;
        kotlin.jvm.internal.l.g(r22, "input");
        this.f3140b = r22;
        this.f3141c = r32;
    }
}
