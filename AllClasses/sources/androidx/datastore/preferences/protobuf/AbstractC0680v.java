package androidx.datastore.preferences.protobuf;

import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: androidx.datastore.preferences.protobuf.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0680v extends AbstractC0660a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC0680v> defaultInstanceMap;
    private int memoizedSerializedSize;
    protected e0 unknownFields;

    static {
        defaultInstanceMap = new ConcurrentHashMap();
    }

    public AbstractC0680v() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = e0.f9231f;
    }

    public static AbstractC0680v f(Class r32) {
        AbstractC0680v r02 = defaultInstanceMap.get(r32);
        if (r02 == null) goto L16;
    L9:
        if (r02 != null) goto L15;
        r02 = (AbstractC0680v) ((AbstractC0680v) k0.d(r32)).e(6);
        if (r02 == null) goto L14;
        defaultInstanceMap.put(r32, r02);
        goto L15
    L14:
        throw new IllegalStateException();
    L15:
        return r02;
    L16:
        Class.forName(r32.getName(), true, r32.getClassLoader());     // Catch: ClassNotFoundException -> L6
        r02 = defaultInstanceMap.get(r32);
    L6:
        e = move-exception;
        throw new IllegalStateException("Class initialization cannot fail.", e);
    }

    public static Object g(Method r02, AbstractC0660a r12, Object... r22) {
        return r02.invoke(r12, r22);
    L15:
        e = move-exception;
        throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
    L4:
        e = move-exception;
        Throwable r03 = e.getCause();
        if ((r03 instanceof RuntimeException) == true) goto L14;
        if ((r03 instanceof Error) == false) goto L12;
        throw ((Error) r03);
    L12:
        throw new RuntimeException("Unexpected exception thrown by generated accessor method.", r03);
    L14:
        throw ((RuntimeException) r03);
    }

    public static final boolean h(AbstractC0680v r22, boolean r32) {
        byte r12 = ((Byte) r22.e(1)).byteValue();
        if (r12 != 1) goto L5;
        return true;
    L5:
        if (r12 != 0) goto L8;
        return false;
    L8:
        U r02 = U.f9195c;
        r02.getClass();
        boolean r03 = r02.a(r22.getClass()).c(r22);
        if (r32 == false) goto L11;
        r22.e(2);
    L11:
        return r03;
    }

    public static void l(Class r12, AbstractC0680v r22) {
        r22.j();
        defaultInstanceMap.put(r12, r22);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0660a
    public final int a(X r42) {
        if (i() == false) goto L11;
        if (r42 != null) goto L6;
        U r43 = U.f9195c;
        r43.getClass();
        int r44 = r43.a(getClass()).i(this);
    L7:
        if (r44 < 0) goto L10;
        return r44;
    L10:
        throw new IllegalStateException(f5.f.q(r44, "serialized size must be non-negative, was "));
    L6:
        r44 = r42.i(this);
        goto L7
    L11:
        int r02 = this.memoizedSerializedSize;
        if ((r02 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER) != Integer.MAX_VALUE) goto L14;
        if (r42 != null) goto L17;
        U r45 = U.f9195c;
        r45.getClass();
        int r46 = r45.a(getClass()).i(this);
    L18:
        m(r46);
        return r46;
    L17:
        r46 = r42.i(this);
        goto L18
    L14:
        return r02 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0660a
    public final void b(C0671l r32) {
        U r02 = U.f9195c;
        r02.getClass();
        X r03 = r02.a(getClass());
        F r12 = r32.f9266e;
        if (r12 != null) goto L6;
        r12 = new F(r32);
    L6:
        r03.e(this, r12);
    }

    public final void c() {
        this.memoizedHashCode = 0;
    }

    public final void d() {
        m(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
    }

    public abstract Object e(int r12);

    public final boolean equals(Object r42) {
        if (this != r42) goto L6;
        return true;
    L6:
        if (r42 != null) goto L9;
        return false;
    L9:
        if (getClass() == r42.getClass()) goto L11;
        return false;
    L11:
        U r02 = U.f9195c;
        r02.getClass();
        return r02.a(getClass()).g(this, (AbstractC0680v) r42);
    }

    public final int hashCode() {
        if (i() == false) goto L7;
        U r02 = U.f9195c;
        r02.getClass();
        return r02.a(getClass()).f(this);
    L7:
        if (this.memoizedHashCode != 0) goto L10;
        U r03 = U.f9195c;
        r03.getClass();
        this.memoizedHashCode = r03.a(getClass()).f(this);
    L10:
        return this.memoizedHashCode;
    }

    public final boolean i() {
        if ((this.memoizedSerializedSize & MUTABLE_FLAG_MASK) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void j() {
        this.memoizedSerializedSize &= com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    }

    public final AbstractC0680v k() {
        return (AbstractC0680v) e(4);
    }

    public final void m(int r32) {
        if (r32 < 0) goto L6;
        int r02 = this.memoizedSerializedSize & MUTABLE_FLAG_MASK;
        this.memoizedSerializedSize = (r32 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER) | r02;
        return;
    L6:
        throw new IllegalStateException(f5.f.q(r32, "serialized size must be non-negative, was "));
    }

    public final String toString() {
        String r02 = super.toString();
        char[] r12 = M.f9176a;
        StringBuilder r13 = new StringBuilder();
        r13.append("# ");
        r13.append(r02);
        M.c(this, r13, 0);
        return r13.toString();
    }
}
