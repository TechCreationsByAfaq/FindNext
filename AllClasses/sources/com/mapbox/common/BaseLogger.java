package com.mapbox.common;

import kotlin.jvm.internal.l;
import n4.InterfaceC1405a;
import o4.C1499a;
import o4.C1500b;
import o5.InterfaceC1505e;

/* loaded from: classes.dex */
public final class BaseLogger {
    public static final BaseLogger INSTANCE = null;
    private static final InterfaceC1505e loggerInstance$delegate = null;

    static {
        INSTANCE = new BaseLogger();
        loggerInstance$delegate = I2.b.L(BaseLogger$loggerInstance$2.INSTANCE);
    }

    private BaseLogger() {
    }

    public static final void debug(String r22, String r32) {
        l.g(r22, "tag");
        l.g(r32, "message");
        INSTANCE.getLoggerInstance().d(new C1500b(r22), new C1499a(r32), null);
    }

    public static final void error(String r22, String r32) {
        l.g(r22, "tag");
        l.g(r32, "message");
        INSTANCE.getLoggerInstance().e(new C1500b(r22), new C1499a(r32), null);
    }

    private final InterfaceC1405a getLoggerInstance() {
        return (InterfaceC1405a) loggerInstance$delegate.getValue();
    }

    public static final void info(String r22, String r32) {
        l.g(r22, "tag");
        l.g(r32, "message");
        INSTANCE.getLoggerInstance().i(new C1500b(r22), new C1499a(r32), null);
    }

    public static final void warning(String r22, String r32) {
        l.g(r22, "tag");
        l.g(r32, "message");
        INSTANCE.getLoggerInstance().w(new C1500b(r22), new C1499a(r32), null);
    }
}
