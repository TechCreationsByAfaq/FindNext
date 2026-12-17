package com.mapbox.common;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.l;
import o5.C1514n;

/* loaded from: classes.dex */
public abstract class BaseMapboxInitializer<T> implements W1.b {
    public static final Companion Companion = null;
    private static final long LOCK_WAIT_TIME_MS = 50;
    private static final String TAG = "MapboxInitializer";
    private static Context appContext;
    private static final ReentrantLock globalLock = null;
    private static final HashMap<Class<? extends W1.b>, InitializerData> initializersMap = null;

    public static final class Companion {
        public /* synthetic */ Companion(f r12) {
            this();
        }

        public static final /* synthetic */ void access$init(Companion r02, Class r12, boolean r22) {
            r02.init(r12, r22);
        }

        public static final /* synthetic */ void access$updateState(Companion r02, Class r12, InitializerData r22, InitializerState r32) {
            r02.updateState(r12, r22, r32);
        }

        private final void getAllDependencies(Class<? extends W1.b> r32, Set<Class<? extends W1.b>> r42) {
            W1.b r33 = r32.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
            l.f(r33, "parentInitializerClass.g…nstructor().newInstance()");
            W1.b r34 = r33;
            if (r34.dependencies().isEmpty() == false) goto L5;
            return;
        L5:
            List r35 = r34.dependencies();
            l.f(r35, "instance.dependencies()");
            Iterator<T> r36 = r35.iterator();
        L7:
            if (r36.hasNext() == false) goto L9;
            Class<? extends W1.b> r02 = (Class) r36.next();
            l.f(r02, "childInitializerClass");
            r42.add(r02);
            BaseMapboxInitializer.Companion.getAllDependencies(r02, r42);
            goto L7
        }

        private final Context getApplicationContextFromActivityThread() {
            if ("robolectric".equals(Build.FINGERPRINT) == true) goto L16;
            Class<?> r02 = Class.forName("android.app.ActivityThread");     // Catch: Throwable -> L7
            Object r22 = r02.getMethod("currentActivityThread", new Class[0]).invoke(null, new Object[0]);     // Catch: Throwable -> L7
            Object r03 = r02.getMethod("getApplication", new Class[0]).invoke(r22, new Object[0]);     // Catch: Throwable -> L7
            l.e(r03, "null cannot be cast to non-null type android.content.Context");     // Catch: Throwable -> L7
            return (Context) r03;
        L7:
            th = move-exception;
            android.util.Log.w(BaseMapboxInitializer.TAG, "Unable to get application context from ActivityThread", th);     // Catch: Throwable -> L10
            return null;
        L17:
            return null;
        L16:
            return null;
        }

        public static /* synthetic */ void getInitializersMap$annotations() {
        }

        private final void runCatchingEnhanced(Context r22, InitializerData r32, B5.a r42) {
            r42.invoke();     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            throw new MapboxInitializerException(r32, r22, th);
        }

        private final void updateState(Class<? extends W1.b> r12, InitializerData r13, InitializerState r14) {
            LinkedHashSet r02 = new LinkedHashSet();
            getAllDependencies(r12, r02);
            Iterator<T> r03 = r02.iterator();
        L4:
            if (r03.hasNext() == false) goto L14;
            Class<? extends W1.b> r15 = (Class) r03.next();
            Companion r22 = BaseMapboxInitializer.Companion;
            InitializerData r42 = r22.getInitializersMap().get(r15);
            if (r42 != null) goto L8;
            C1514n r32 = null;
        L12:
            if (r32 != null) goto L4;
            r22.getInitializersMap().put(r15, new InitializerData(r13.getFirstInitElapsedTimeMs(), r14, r13.getCurrentInitAttempt()));
            goto L4
        L8:
            if (r42.getState() == InitializerState.SUCCESS) goto L10;
            r22.getInitializersMap().put(r15, InitializerData.copy$default(r42, 0, r14, 0, 5, null));
        L10:
            r32 = C1514n.f14137a;
            goto L12
        L14:
            getInitializersMap().put(r12, InitializerData.copy$default(r13, 0, r14, 0, 5, null));
        }

        public final HashMap<Class<? extends W1.b>, InitializerData> getInitializersMap() {
            return BaseMapboxInitializer.access$getInitializersMap$cp();
        }

        public final <T> void init(Class<? extends W1.b> r22) {
            l.g(r22, "initializerClass");
            init(r22, false);
        }

        private Companion() {
        }

        private final <T> void init(Class<? extends W1.b> r19, boolean r20) {
            if (BaseMapboxInitializerKt.access$skipFurtherInitialization(r19) == false) goto L7;
            if (r20 == false) goto L57;
            android.util.Log.i(BaseMapboxInitializer.TAG, "Already initialized " + r19.getSimpleName() + " before successfully");     // Catch: Throwable -> L45
            return;
        L58:
            return;
        L57:
            return;
        L7:
            Context r12 = BaseMapboxInitializer.access$getAppContext$cp();
            if (r12 != null) goto L14;
            android.util.Log.w(BaseMapboxInitializer.TAG, "Trying to call static BaseMapboxInitializer.init() before running BaseMapboxInitializer.create()! Please make sure that Mapbox SDK is initialized before any APIs are called.");     // Catch: Throwable -> L46
        L10:
            r12 = getApplicationContextFromActivityThread();
            if (r12 != null) goto L14;
            return;
        L14:
            if (BaseMapboxInitializer.access$getGlobalLock$cp().tryLock(50, TimeUnit.MILLISECONDS) == false) goto L16;
            InitializerData r22 = getInitializersMap().get(r19);     // Catch: Throwable -> L23
            if (l.c(Looper.myLooper(), Looper.getMainLooper()) == true) goto L29;
            InitializerData r42 = r22;     // Catch: Throwable -> L23
            if (r42 == null) goto L25;
            InitializerState r43 = r42.getState();     // Catch: Throwable -> L23
        L27:
            if (r43 == InitializerState.IN_PROGRESS) goto L29;
            android.util.Log.w(BaseMapboxInitializer.TAG, "Init for " + r19.getSimpleName() + " is happening from non-main thread!");     // Catch: Throwable -> L23
            goto L29
        L25:
            r43 = null;
        L29:
            if (r22 != null) goto L32;
            r22 = new InitializerData(0, null, 0, 7, null);     // Catch: Throwable -> L23
            getInitializersMap().put(r19, r22);     // Catch: Throwable -> L23
        L35:
            InitializerData r11 = InitializerData.copy$default(r22, 0, null, r22.getCurrentInitAttempt() + 1, 3, null);     // Catch: Throwable -> L23
            getInitializersMap().put(r19, r11);     // Catch: Throwable -> L23
            android.util.Log.i(BaseMapboxInitializer.TAG, "MapboxInitializer started " + r19.getSimpleName() + " initialization, attempt " + r11.getCurrentInitAttempt());     // Catch: Throwable -> L23
            BaseMapboxInitializer.Companion.updateState(r19, r11, InitializerState.IN_PROGRESS);     // Catch: Throwable -> L40
            W1.a.c(r12).d(r19);     // Catch: Throwable -> L40
            android.util.Log.i(BaseMapboxInitializer.TAG, "Initialized " + r19.getSimpleName() + " successfully");     // Catch: Throwable -> L40
            getInitializersMap().put(r19, InitializerData.copy$default(r11, 0, InitializerState.SUCCESS, 0, 5, null));     // Catch: Throwable -> L23
            BaseMapboxInitializer.access$getGlobalLock$cp().unlock();
            return;
        L40:
            th = move-exception;
            throw new MapboxInitializerException(r11, r12, th);     // Catch: Throwable -> L23
        L32:
            if (BaseMapboxInitializerKt.access$skipFurtherInitialization(r19) == false) goto L35;
            BaseMapboxInitializer.access$getGlobalLock$cp().unlock();
            return;
        L23:
            th = move-exception;
            BaseMapboxInitializer.access$getGlobalLock$cp().unlock();
            throw th;
        L16:
            if (BaseMapboxInitializerKt.access$skipFurtherInitialization(r19) == false) goto L14;
        }
    }

    static {
        Companion = new Companion(null);
        initializersMap = new HashMap();
        globalLock = new ReentrantLock();
    }

    public BaseMapboxInitializer() {
    }

    public static final /* synthetic */ Context access$getAppContext$cp() {
        return appContext;
    }

    public static final /* synthetic */ ReentrantLock access$getGlobalLock$cp() {
        return globalLock;
    }

    public static final /* synthetic */ HashMap access$getInitializersMap$cp() {
        return initializersMap;
    }

    public static final HashMap<Class<? extends W1.b>, InitializerData> getInitializersMap() {
        return Companion.getInitializersMap();
    }

    public static final <T> void init(Class<? extends W1.b> r12) {
        Companion.init(r12);
    }

    @Override // W1.b
    public /* bridge */ /* synthetic */ Object create(Context r12) {
        return create(r12);
    }

    @Override // W1.b
    public final List<Class<? extends W1.b>> dependencies() {
        return new ArrayList();
    }

    public abstract Class<? extends W1.b> getInitializerClass();

    @Override // W1.b
    public final Boolean create(Context r52) {
        l.g(r52, "context");
        android.util.Log.i(TAG, getClass().getSimpleName().concat(" create() is called"));
        appContext = r52.getApplicationContext();
        Companion.access$init(Companion, getInitializerClass(), true);     // Catch: Throwable -> L5
    L12:
        return Boolean.TRUE;
    L5:
        th = move-exception;
        android.util.Log.w(TAG, "Exception occurred when initializing " + getInitializerClass().getSimpleName() + ": " + th.getMessage());
        InitializerData r02 = initializersMap.get(getInitializerClass());
        if (r02 == null) goto L9;
        Companion.access$updateState(Companion, getInitializerClass(), r02, InitializerState.FAILURE);
        C1514n r03 = C1514n.f14137a;
    L10:
        if (r03 != null) goto L12;
        throw th;
    L9:
        r03 = null;
        goto L10
    }
}
