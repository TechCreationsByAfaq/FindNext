package com.google.protobuf;

/* loaded from: classes.dex */
public final class W implements InterfaceC0898d0 {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC0898d0[] f10779a;

    @Override // com.google.protobuf.InterfaceC0898d0
    public final C0920o0 a(Class r6) {
        InterfaceC0898d0[] r02 = this.f10779a;
        int r12 = r02.length;
        int r22 = 0;
    L3:
        if (r22 >= r12) goto L10;
        InterfaceC0898d0 r32 = r02[r22];
        if (r32.b(r6) == true) goto L7;
        r22 = r22 + 1;
        goto L3
    L7:
        return r32.a(r6);
    L10:
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(r6.getName()));
    }

    @Override // com.google.protobuf.InterfaceC0898d0
    public final boolean b(Class r6) {
        InterfaceC0898d0[] r02 = this.f10779a;
        int r12 = r02.length;
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L9;
        if (r02[r32].b(r6) == true) goto L6;
        r32 = r32 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }
}
