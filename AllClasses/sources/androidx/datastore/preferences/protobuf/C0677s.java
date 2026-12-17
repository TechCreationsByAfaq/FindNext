package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0677s implements L {

    /* renamed from: b, reason: collision with root package name */
    public static final C0677s f9284b = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9285a;

    static {
        f9284b = new C0677s(0);
    }

    public /* synthetic */ C0677s(int r12) {
        this.f9285a = r12;
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final W a(Class r42) {
        switch(this.f9285a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        throw new IllegalStateException("This should never be called.");
    L7:
        if (AbstractC0680v.class.isAssignableFrom(r42) == false) goto L14;
        return (W) AbstractC0680v.f(r42.asSubclass(AbstractC0680v.class)).e(3);
    L10:
        e = move-exception;
        throw new RuntimeException("Unable to get message info for ".concat(r42.getName()), e);
    L14:
        throw new IllegalArgumentException("Unsupported message type: ".concat(r42.getName()));
    }

    @Override // androidx.datastore.preferences.protobuf.L
    public final boolean b(Class r22) {
        switch(this.f9285a) {
            case 0: goto L7;
            default: goto L4;
        };
    L4:
        return false;
    L7:
        return AbstractC0680v.class.isAssignableFrom(r22);
    }
}
