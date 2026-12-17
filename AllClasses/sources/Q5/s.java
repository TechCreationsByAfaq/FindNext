package Q5;

import a.AbstractC0552a;
import o5.C1510j;
import u5.AbstractC1781a;

/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f5998a = 0;

    static {
        Exception r02 = new Exception();
        String r12 = AbstractC0552a.class.getSimpleName();
        StackTraceElement r03 = r02.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(r12), "_", r03.getFileName(), r03.getLineNumber());
        Object r04 = AbstractC1781a.class.getCanonicalName();     // Catch: Throwable -> L5
    L8:
        if (C1510j.a(r04) == null) goto L11;
        r04 = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
    L11:
        String r05 = (String) r04;
        Object r06 = s.class.getCanonicalName();     // Catch: Throwable -> L14
    L17:
        if (C1510j.a(r06) == null) goto L20;
        r06 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
    L20:
        String r07 = (String) r06;
        return;
    L14:
        th = move-exception;
        r06 = K2.h.s(th);
    L5:
        th = move-exception;
        r04 = K2.h.s(th);
        goto L8
    }
}
