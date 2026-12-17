package com.google.protobuf;

/* loaded from: classes.dex */
public final class A implements InterfaceC0898d0 {

    /* renamed from: b, reason: collision with root package name */
    public static final A f10705b = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10706a;

    static {
        f10705b = new A(0);
    }

    public /* synthetic */ A(int r12) {
        this.f10706a = r12;
    }

    @Override // com.google.protobuf.InterfaceC0898d0
    public final C0920o0 a(Class r42) {
        switch(this.f10706a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        throw new IllegalStateException("This should never be called.");
    L7:
        if (D.class.isAssignableFrom(r42) == false) goto L14;
        return (C0920o0) D.k(r42.asSubclass(D.class)).j(3);
    L10:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for ".concat(r42.getName()), e);
    L14:
        throw new IllegalArgumentException("Unsupported message type: ".concat(r42.getName()));
    }

    @Override // com.google.protobuf.InterfaceC0898d0
    public final boolean b(Class r22) {
        switch(this.f10706a) {
            case 0: goto L7;
            default: goto L4;
        };
    L4:
        return false;
    L7:
        return D.class.isAssignableFrom(r22);
    }
}
