package c5;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;

/* renamed from: c5.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0807A {

    /* renamed from: d, reason: collision with root package name */
    public static final Logger f9870d = null;

    /* renamed from: e, reason: collision with root package name */
    public static final C0807A f9871e = null;

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentSkipListMap f9872a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f9873b;

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f9874c;

    static {
        f9870d = Logger.getLogger(C0807A.class.getName());
        f9871e = new C0807A();
    }

    public C0807A() {
        new ConcurrentSkipListMap();
        this.f9872a = new ConcurrentSkipListMap();
        this.f9873b = new ConcurrentHashMap();
        this.f9874c = new ConcurrentHashMap();
        new ConcurrentHashMap();
    }
}
