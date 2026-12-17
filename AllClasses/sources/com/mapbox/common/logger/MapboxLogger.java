package com.mapbox.common.logger;

import B5.a;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import n4.InterfaceC1405a;
import o4.C1499a;
import o4.C1500b;
import o5.C1514n;

/* loaded from: classes.dex */
public final class MapboxLogger implements InterfaceC1405a {
    private static final String DEFAULT_TAG = "MapboxLogger";
    public static final MapboxLogger INSTANCE = null;
    private static volatile int logLevel;
    private static final AtomicReference<LoggerObserver> observer = null;

    /* renamed from: com.mapbox.common.logger.MapboxLogger$d$1, reason: invalid class name */
    public static final class AnonymousClass1 extends m implements a {
        final /* synthetic */ C1499a $msg;
        final /* synthetic */ C1500b $tag;
        final /* synthetic */ Throwable $tr;

        public AnonymousClass1(C1500b r12, C1499a r22, Throwable r32) {
            this.$tag = r12;
            this.$msg = r22;
            this.$tr = r32;
            super(0);
        }

        @Override // B5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m22invoke();
            return C1514n.f14137a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m22invoke() {
            C1500b r02 = this.$tag;
            if (r02 == null) goto L6;
            String r03 = r02.f14120a;
            if (r03 == null) goto L6;
        L7:
            Log.d(r03, this.$msg.f14119a, this.$tr);
            return;
        L6:
            r03 = MapboxLogger.DEFAULT_TAG;
            goto L7
        }
    }

    /* renamed from: com.mapbox.common.logger.MapboxLogger$e$1, reason: invalid class name and case insensitive filesystem */
    public static final class C09421 extends m implements a {
        final /* synthetic */ C1499a $msg;
        final /* synthetic */ C1500b $tag;
        final /* synthetic */ Throwable $tr;

        public C09421(C1500b r12, C1499a r22, Throwable r32) {
            this.$tag = r12;
            this.$msg = r22;
            this.$tr = r32;
            super(0);
        }

        @Override // B5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m23invoke();
            return C1514n.f14137a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m23invoke() {
            C1500b r02 = this.$tag;
            if (r02 == null) goto L6;
            String r03 = r02.f14120a;
            if (r03 == null) goto L6;
        L7:
            Log.e(r03, this.$msg.f14119a, this.$tr);
            return;
        L6:
            r03 = MapboxLogger.DEFAULT_TAG;
            goto L7
        }
    }

    /* renamed from: com.mapbox.common.logger.MapboxLogger$i$1, reason: invalid class name and case insensitive filesystem */
    public static final class C09431 extends m implements a {
        final /* synthetic */ C1499a $msg;
        final /* synthetic */ C1500b $tag;
        final /* synthetic */ Throwable $tr;

        public C09431(C1500b r12, C1499a r22, Throwable r32) {
            this.$tag = r12;
            this.$msg = r22;
            this.$tr = r32;
            super(0);
        }

        @Override // B5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m24invoke();
            return C1514n.f14137a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m24invoke() {
            C1500b r02 = this.$tag;
            if (r02 == null) goto L6;
            String r03 = r02.f14120a;
            if (r03 == null) goto L6;
        L7:
            Log.i(r03, this.$msg.f14119a, this.$tr);
            return;
        L6:
            r03 = MapboxLogger.DEFAULT_TAG;
            goto L7
        }
    }

    /* renamed from: com.mapbox.common.logger.MapboxLogger$v$1, reason: invalid class name and case insensitive filesystem */
    public static final class C09441 extends m implements a {
        final /* synthetic */ C1499a $msg;
        final /* synthetic */ C1500b $tag;
        final /* synthetic */ Throwable $tr;

        public C09441(C1500b r12, C1499a r22, Throwable r32) {
            this.$tag = r12;
            this.$msg = r22;
            this.$tr = r32;
            super(0);
        }

        @Override // B5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m25invoke();
            return C1514n.f14137a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m25invoke() {
            C1500b r02 = this.$tag;
            if (r02 == null) goto L6;
            String r03 = r02.f14120a;
            if (r03 == null) goto L6;
        L7:
            Log.v(r03, this.$msg.f14119a, this.$tr);
            return;
        L6:
            r03 = MapboxLogger.DEFAULT_TAG;
            goto L7
        }
    }

    /* renamed from: com.mapbox.common.logger.MapboxLogger$w$1, reason: invalid class name and case insensitive filesystem */
    public static final class C09451 extends m implements a {
        final /* synthetic */ C1499a $msg;
        final /* synthetic */ C1500b $tag;
        final /* synthetic */ Throwable $tr;

        public C09451(C1500b r12, C1499a r22, Throwable r32) {
            this.$tag = r12;
            this.$msg = r22;
            this.$tr = r32;
            super(0);
        }

        @Override // B5.a
        public /* bridge */ /* synthetic */ Object invoke() {
            m26invoke();
            return C1514n.f14137a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m26invoke() {
            C1500b r02 = this.$tag;
            if (r02 == null) goto L6;
            String r03 = r02.f14120a;
            if (r03 == null) goto L6;
        L7:
            Log.w(r03, this.$msg.f14119a, this.$tr);
            return;
        L6:
            r03 = MapboxLogger.DEFAULT_TAG;
            goto L7
        }
    }

    static {
        INSTANCE = new MapboxLogger();
        logLevel = 2;
        observer = new AtomicReference();
    }

    private MapboxLogger() {
    }

    public static /* synthetic */ void getLogLevel$annotations() {
    }

    private final void log(int r22, String r32, String r42, Throwable r52, a r6) {
        if (logLevel > r22) goto L8;
        r6.invoke();
        LoggerObserver r62 = observer.get();
        if (r62 == null) goto L9;
        r62.log(r22, new LogEntry(r32, r42, r52));
        return;
    L9:
        return;
    }

    public final void d(C1499a r22) {
        l.g(r22, "msg");
        d(null, r22, null);
    }

    public final void e(C1499a r22) {
        l.g(r22, "msg");
        e(null, r22, null);
    }

    public final int getLogLevel() {
        return logLevel;
    }

    public final void i(C1499a r22) {
        l.g(r22, "msg");
        i(null, r22, null);
    }

    public final void removeObserver() {
        observer.set(null);
    }

    public final void setLogLevel(int r12) {
        logLevel = r12;
    }

    public final void setObserver(LoggerObserver r22) {
        l.g(r22, "observer");
        observer.set(r22);
    }

    public final void v(C1499a r22) {
        l.g(r22, "msg");
        v(null, r22, null);
    }

    public final void w(C1499a r22) {
        l.g(r22, "msg");
        w(null, r22, null);
    }

    public final void d(C1499a r22, Throwable r32) {
        l.g(r22, "msg");
        l.g(r32, "tr");
        d(null, r22, r32);
    }

    public final void e(C1499a r22, Throwable r32) {
        l.g(r22, "msg");
        l.g(r32, "tr");
        e(null, r22, r32);
    }

    public final void i(C1499a r22, Throwable r32) {
        l.g(r22, "msg");
        l.g(r32, "tr");
        i(null, r22, r32);
    }

    public final void v(C1499a r22, Throwable r32) {
        l.g(r22, "msg");
        l.g(r32, "tr");
        v(null, r22, r32);
    }

    public final void w(C1499a r22, Throwable r32) {
        l.g(r22, "msg");
        l.g(r32, "tr");
        w(null, r22, r32);
    }

    public final void d(C1500b r22, C1499a r32) {
        l.g(r22, "tag");
        l.g(r32, "msg");
        d(r22, r32, null);
    }

    public final void e(C1500b r22, C1499a r32) {
        l.g(r22, "tag");
        l.g(r32, "msg");
        e(r22, r32, null);
    }

    public final void i(C1500b r22, C1499a r32) {
        l.g(r22, "tag");
        l.g(r32, "msg");
        i(r22, r32, null);
    }

    public final void v(C1500b r22, C1499a r32) {
        l.g(r22, "tag");
        l.g(r32, "msg");
        v(r22, r32, null);
    }

    public final void w(C1500b r22, C1499a r32) {
        l.g(r22, "tag");
        l.g(r32, "msg");
        w(r22, r32, null);
    }

    @Override // n4.InterfaceC1405a
    public void d(C1500b r8, C1499a r9, Throwable r10) {
        l.g(r9, "msg");
        if (r8 == null) goto L6;
        String r02 = r8.f14120a;
    L5:
        String r32 = r02;
        AnonymousClass1 r6 = new AnonymousClass1(r8, r9, r10);
        log(3, r32, r9.f14119a, r10, r6);
        return;
    L6:
        r02 = null;
        goto L5
    }

    @Override // n4.InterfaceC1405a
    public void e(C1500b r8, C1499a r9, Throwable r10) {
        l.g(r9, "msg");
        if (r8 == null) goto L6;
        String r02 = r8.f14120a;
    L5:
        String r32 = r02;
        C09421 r6 = new C09421(r8, r9, r10);
        log(6, r32, r9.f14119a, r10, r6);
        return;
    L6:
        r02 = null;
        goto L5
    }

    @Override // n4.InterfaceC1405a
    public void i(C1500b r8, C1499a r9, Throwable r10) {
        l.g(r9, "msg");
        if (r8 == null) goto L6;
        String r02 = r8.f14120a;
    L5:
        String r32 = r02;
        C09431 r6 = new C09431(r8, r9, r10);
        log(4, r32, r9.f14119a, r10, r6);
        return;
    L6:
        r02 = null;
        goto L5
    }

    public void v(C1500b r8, C1499a r9, Throwable r10) {
        l.g(r9, "msg");
        if (r8 == null) goto L6;
        String r02 = r8.f14120a;
    L5:
        String r32 = r02;
        C09441 r6 = new C09441(r8, r9, r10);
        log(2, r32, r9.f14119a, r10, r6);
        return;
    L6:
        r02 = null;
        goto L5
    }

    @Override // n4.InterfaceC1405a
    public void w(C1500b r8, C1499a r9, Throwable r10) {
        l.g(r9, "msg");
        if (r8 == null) goto L6;
        String r02 = r8.f14120a;
    L5:
        String r32 = r02;
        C09451 r6 = new C09451(r8, r9, r10);
        log(5, r32, r9.f14119a, r10, r6);
        return;
    L6:
        r02 = null;
        goto L5
    }
}
