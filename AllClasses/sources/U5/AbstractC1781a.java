package u5;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.internal.l;
import o.c1;
import s5.InterfaceC1690d;
import t5.EnumC1740a;

/* renamed from: u5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1781a implements InterfaceC1690d, InterfaceC1784d, Serializable {
    private final InterfaceC1690d completion;

    public AbstractC1781a(InterfaceC1690d r12) {
        this.completion = r12;
    }

    public InterfaceC1690d create(InterfaceC1690d r22) {
        l.g(r22, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public InterfaceC1784d getCallerFrame() {
        InterfaceC1690d r02 = this.completion;
        if ((r02 instanceof InterfaceC1784d) == true) goto L7;
        return null;
    L7:
        return (InterfaceC1784d) r02;
    }

    public final InterfaceC1690d getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        InterfaceC1785e r02 = (InterfaceC1785e) getClass().getAnnotation(InterfaceC1785e.class);
        String r12 = null;
        if (r02 == null) goto L56;
        int r22 = r02.v();
        if (r22 > 1) goto L51;
        int r23 = -1;
        Field r52 = getClass().getDeclaredField("label");     // Catch: Exception -> L17
        r52.setAccessible(true);     // Catch: Exception -> L17
        Object r53 = r52.get(this);     // Catch: Exception -> L17
        if ((r53 instanceof Integer) == false) goto L11;
        Integer r54 = (Integer) r53;     // Catch: Exception -> L17
    L12:
        if (r54 == null) goto L15;
        int r55 = r54.intValue();     // Catch: Exception -> L17
    L16:
        int r56 = r55 - 1;
    L18:
        if (r56 < 0) goto L21;
        r23 = r02.l()[r56];
    L21:
        c1 r32 = AbstractC1786f.f15881b;
        c1 r57 = AbstractC1786f.f15880a;
        if (r32 == null) goto L54;
    L26:
        if (r32 == r57) goto L45;
        Method r58 = r32.f13774a;
        if (r58 == null) goto L45;
        Object r59 = r58.invoke(getClass(), new Object[0]);
        if (r59 == null) goto L45;
        Method r6 = r32.f13775b;
        if (r6 == null) goto L45;
        Object r510 = r6.invoke(r59, new Object[0]);
        if (r510 == null) goto L45;
        Method r33 = r32.f13776c;
        if (r33 == null) goto L41;
        Object r34 = r33.invoke(r510, new Object[0]);
    L43:
        if ((r34 instanceof String) == false) goto L45;
        r12 = (String) r34;
        goto L45
    L41:
        r34 = null;
    L45:
        if (r12 != null) goto L47;
        String r13 = r02.c();
    L49:
        return new StackTraceElement(r13, r02.m(), r02.f(), r23);
    L47:
        r13 = r12 + '/' + r02.c();
        goto L49
    L54:
        c1 r8 = new c1(Class.class.getDeclaredMethod("getModule", new Class[0]), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", new Class[0]));     // Catch: Exception -> L25
        AbstractC1786f.f15881b = r8;     // Catch: Exception -> L25
        r32 = r8;
    L25:
        AbstractC1786f.f15881b = r57;
        r32 = r57;
        goto L26
    L15:
        r55 = 0;
        goto L16
    L11:
        r54 = null;
    L17:
        r56 = -1;
        goto L18
    L51:
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + r22 + ". Please update the Kotlin standard library.").toString());
    L56:
        return null;
    }

    public abstract Object invokeSuspend(Object r12);

    @Override // s5.InterfaceC1690d
    public final void resumeWith(Object r42) {
        InterfaceC1690d r02 = this;
    L3:
        AbstractC1781a r03 = (AbstractC1781a) r02;
        InterfaceC1690d r12 = r03.completion;
        l.d(r12);
        r42 = r03.invokeSuspend(r42);     // Catch: Throwable -> L7
        if (r42 == EnumC1740a.f15587a) goto L6;
    L9:
        r03.releaseIntercepted();
        if ((r12 instanceof AbstractC1781a) == false) goto L12;
        r02 = r12;
        goto L3
    L12:
        r12.resumeWith(r42);
        return;
    L6:
        return;
    L7:
        th = move-exception;
        r42 = K2.h.s(th);
        goto L9
    }

    public String toString() {
        StringBuilder r02 = new StringBuilder("Continuation at ");
        Object r12 = getStackTraceElement();
        if (r12 != null) goto L6;
        r12 = getClass().getName();
    L6:
        r02.append(r12);
        return r02.toString();
    }

    public InterfaceC1690d create(Object r12, InterfaceC1690d r22) {
        l.g(r22, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
