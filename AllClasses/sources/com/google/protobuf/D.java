package com.google.protobuf;

import K.C0272m;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class D extends AbstractC0891a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, D> defaultInstanceMap;
    private int memoizedSerializedSize;
    protected C0 unknownFields;

    static {
        defaultInstanceMap = new ConcurrentHashMap();
    }

    public D() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = C0.f10710f;
    }

    public static void f(D r12) {
        if (m(r12, true) == false) goto L6;
        return;
    L6:
        throw new M(new B0().getMessage());
    }

    public static D k(Class r32) {
        D r02 = defaultInstanceMap.get(r32);
        if (r02 == null) goto L16;
    L9:
        if (r02 != null) goto L15;
        r02 = (D) ((D) L0.b(r32)).j(6);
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

    public static Object l(Method r02, AbstractC0891a r12, Object... r22) {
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

    public static final boolean m(D r22, boolean r32) {
        byte r12 = ((Byte) r22.j(1)).byteValue();
        if (r12 != 1) goto L5;
        return true;
    L5:
        if (r12 != 0) goto L8;
        return false;
    L8:
        C0916m0 r02 = C0916m0.f10840c;
        r02.getClass();
        boolean r03 = r02.a(r22.getClass()).c(r22);
        if (r32 == false) goto L11;
        r22.j(2);
    L11:
        return r03;
    }

    public static J p(J r12) {
        int r02 = r12.size();
        if (r02 != 0) goto L5;
        int r03 = 10;
    L7:
        return r12.f(r03);
    L5:
        r03 = r02 * 2;
        goto L7
    }

    public static D r(D r7, byte[] r8) {
        int r42 = r8.length;
        C0930u r02 = C0930u.a();
        D r72 = r7.q();
        C0916m0 r12 = C0916m0.f10840c;     // Catch: IOException -> L6 B0 -> L8 M -> L10 IndexOutOfBoundsException -> L12
        r12.getClass();     // Catch: IOException -> L6 B0 -> L8 M -> L10 IndexOutOfBoundsException -> L12
        InterfaceC0927s0 r6 = r12.a(r72.getClass());     // Catch: IOException -> L6 B0 -> L8 M -> L10 IndexOutOfBoundsException -> L12
        A.G r52 = new A.G();     // Catch: IOException -> L6 B0 -> L8 M -> L10 IndexOutOfBoundsException -> L12
        r02.getClass();     // Catch: IOException -> L6 B0 -> L8 M -> L10 IndexOutOfBoundsException -> L12
        r6.f(r72, r8, 0, r42, r52);     // Catch: IOException -> L6 B0 -> L8 M -> L10 IndexOutOfBoundsException -> L12
        r6.b(r72);     // Catch: IOException -> L6 B0 -> L8 M -> L10 IndexOutOfBoundsException -> L12
        f(r72);
        return r72;
    L8:
        e = move-exception;
        throw new M(e.getMessage());
    L10:
        e = move-exception;
        if (e.f10734a == true) goto L25;
        throw e;
    L25:
        throw new M(e.getMessage(), e);
    L6:
        e = move-exception;
        if ((e.getCause() instanceof M) == false) goto L19;
        throw ((M) e.getCause());
    L19:
        throw new M(e.getMessage(), e);
    L13:
        throw M.h();
    }

    public static D s(D r22, AbstractC0919o r32, C0930u r42) {
        D r23 = r22.q();
        C0916m0 r02 = C0916m0.f10840c;     // Catch: RuntimeException -> L9 IOException -> L11 B0 -> L13 M -> L15
        r02.getClass();     // Catch: RuntimeException -> L9 IOException -> L11 B0 -> L13 M -> L15
        InterfaceC0927s0 r03 = r02.a(r23.getClass());     // Catch: RuntimeException -> L9 IOException -> L11 B0 -> L13 M -> L15
        C0272m r12 = r32.f10854c;     // Catch: RuntimeException -> L9 IOException -> L11 B0 -> L13 M -> L15
        if (r12 != null) goto L7;
        r12 = new C0272m(r32);     // Catch: RuntimeException -> L9 IOException -> L11 B0 -> L13 M -> L15
    L7:
        r03.i(r23, r12, r42);     // Catch: RuntimeException -> L9 IOException -> L11 B0 -> L13 M -> L15
        r03.b(r23);     // Catch: RuntimeException -> L9 IOException -> L11 B0 -> L13 M -> L15
        return r23;
    L13:
        e = move-exception;
        throw new M(e.getMessage());
    L15:
        e = move-exception;
        if (e.f10734a == true) goto L33;
        throw e;
    L33:
        throw new M(e.getMessage(), e);
    L11:
        e = move-exception;
        if ((e.getCause() instanceof M) == false) goto L27;
        throw ((M) e.getCause());
    L27:
        throw new M(e.getMessage(), e);
    L9:
        e = move-exception;
        if ((e.getCause() instanceof M) == true) goto L20;
        throw e;
    L20:
        throw ((M) e.getCause());
    }

    public static void t(Class r12, D r22) {
        r22.o();
        defaultInstanceMap.put(r12, r22);
    }

    @Override // com.google.protobuf.AbstractC0891a
    public final int c(InterfaceC0927s0 r42) {
        if (n() == false) goto L11;
        if (r42 != null) goto L6;
        C0916m0 r43 = C0916m0.f10840c;
        r43.getClass();
        int r44 = r43.a(getClass()).e(this);
    L7:
        if (r44 < 0) goto L10;
        return r44;
    L10:
        throw new IllegalStateException(f5.f.q(r44, "serialized size must be non-negative, was "));
    L6:
        r44 = r42.e(this);
        goto L7
    L11:
        int r02 = this.memoizedSerializedSize;
        if ((r02 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER) != Integer.MAX_VALUE) goto L14;
        if (r42 != null) goto L17;
        C0916m0 r45 = C0916m0.f10840c;
        r45.getClass();
        int r46 = r45.a(getClass()).e(this);
    L18:
        u(r46);
        return r46;
    L17:
        r46 = r42.e(this);
        goto L18
    L14:
        return r02 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    }

    @Override // com.google.protobuf.AbstractC0891a
    public final void e(r r32) {
        C0916m0 r02 = C0916m0.f10840c;
        r02.getClass();
        InterfaceC0927s0 r03 = r02.a(getClass());
        X r12 = r32.f10871c;
        if (r12 != null) goto L6;
        r12 = new X(r32);
    L6:
        r03.g(this, r12);
    }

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
        C0916m0 r02 = C0916m0.f10840c;
        r02.getClass();
        return r02.a(getClass()).h(this, (D) r42);
    }

    public final void g() {
        this.memoizedHashCode = 0;
    }

    public final void h() {
        u(com.google.android.gms.common.api.f.API_PRIORITY_OTHER);
    }

    public final int hashCode() {
        if (n() == false) goto L7;
        C0916m0 r02 = C0916m0.f10840c;
        r02.getClass();
        return r02.a(getClass()).j(this);
    L7:
        if (this.memoizedHashCode != 0) goto L10;
        C0916m0 r03 = C0916m0.f10840c;
        r03.getClass();
        this.memoizedHashCode = r03.a(getClass()).j(this);
    L10:
        return this.memoizedHashCode;
    }

    public final B i() {
        return (B) j(5);
    }

    public abstract Object j(int r12);

    public final boolean n() {
        if ((this.memoizedSerializedSize & MUTABLE_FLAG_MASK) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final void o() {
        this.memoizedSerializedSize &= com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    }

    public final D q() {
        return (D) j(4);
    }

    public final String toString() {
        String r02 = super.toString();
        char[] r12 = AbstractC0900e0.f10794a;
        StringBuilder r13 = new StringBuilder();
        r13.append("# ");
        r13.append(r02);
        AbstractC0900e0.c(this, r13, 0);
        return r13.toString();
    }

    public final void u(int r32) {
        if (r32 < 0) goto L6;
        int r02 = this.memoizedSerializedSize & MUTABLE_FLAG_MASK;
        this.memoizedSerializedSize = (r32 & com.google.android.gms.common.api.f.API_PRIORITY_OTHER) | r02;
        return;
    L6:
        throw new IllegalStateException(f5.f.q(r32, "serialized size must be non-negative, was "));
    }
}
