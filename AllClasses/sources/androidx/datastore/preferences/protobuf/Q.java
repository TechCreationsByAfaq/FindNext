package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public abstract class Q {

    /* renamed from: a, reason: collision with root package name */
    public static final P f9193a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final P f9194b = null;

    static {
        U r02 = U.f9195c;
        P r03 = (P) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);     // Catch: Exception -> L5
    L6:
        f9193a = r03;
        f9194b = new P();
        return;
    L5:
        r03 = null;
        goto L6
    }
}
