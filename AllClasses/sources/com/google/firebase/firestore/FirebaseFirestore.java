package com.google.firebase.firestore;

import B3.C0091p;
import B3.C0094t;
import T3.A;
import android.content.Context;
import c3.C0794f;
import k3.o;
import k3.p;
import l0.C1278f;
import t3.C1714b;
import t3.C1718f;
import t3.C1728p;
import t3.C1729q;
import u3.C1778a;
import u3.d;
import x2.i;
import y3.C1967f;
import y3.C1974m;

/* loaded from: classes.dex */
public class FirebaseFirestore {

    /* renamed from: a, reason: collision with root package name */
    public final o f10681a;

    /* renamed from: b, reason: collision with root package name */
    public final Context f10682b;

    /* renamed from: c, reason: collision with root package name */
    public final C1967f f10683c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10684d;

    /* renamed from: e, reason: collision with root package name */
    public final d f10685e;

    /* renamed from: f, reason: collision with root package name */
    public final C1778a f10686f;
    public final i g;

    /* renamed from: h, reason: collision with root package name */
    public final C1728p f10687h;

    /* renamed from: i, reason: collision with root package name */
    public final C1278f f10688i;
    public final C0094t j;

    public FirebaseFirestore(Context r22, C1967f r32, String r42, d r52, C1778a r6, o r7, C0094t r8) {
        r22.getClass();
        this.f10682b = r22;
        this.f10683c = r32;
        this.g = new i(r32, 26);
        r42.getClass();
        this.f10684d = r42;
        this.f10685e = r52;
        this.f10686f = r6;
        this.f10681a = r7;
        this.f10688i = new C1278f(new C0091p(this, 20));
        this.j = r8;
        this.f10687h = new C1728p();
    }

    public static FirebaseFirestore b() {
        C0794f r02 = C0794f.c();
        r02.a();
        C1729q r03 = (C1729q) r02.f9840d.b(C1729q.class);
        A.p(r03, "Firestore component is not present.");
        monitor-enter(r03);
        FirebaseFirestore r22 = (FirebaseFirestore) r03.f15571a.get("(default)");     // Catch: Throwable -> L8
        if (r22 != null) goto L10;
        r22 = c(r03.f15573c, r03.f15572b, r03.f15574d, r03.f15575e, r03.f15576f);     // Catch: Throwable -> L8
        r03.f15571a.put("(default)", r22);     // Catch: Throwable -> L8
    L10:
        monitor-exit(r03);
        return r22;
    L8:
        th = move-exception;
        throw th;
    }

    public static FirebaseFirestore c(Context r9, C0794f r10, p r11, p r12, C0094t r13) {
        r10.a();
        String r02 = r10.f9839c.g;
        if (r02 == null) goto L7;
        C1967f r32 = new C1967f(r02, "(default)");
        d r52 = new d(r11);
        C1778a r6 = new C1778a();
        r12.a(new C0091p(r6, 22));
        r10.a();
        o r7 = new o(10);
        return new FirebaseFirestore(r9, r32, r10.f9838b, r52, r6, r7, r13);
    L7:
        throw new IllegalArgumentException("FirebaseOptions.getProjectId() cannot be null");
    }

    public static void setClientLanguage(String r02) {
        B3.A.j = r02;
    }

    public final C1714b a(String r22) {
        this.f10688i.m();
        return new C1714b(C1974m.k(r22), this);
    }

    public final void d(C1718f r22) {
        A.p(r22, "Provided DocumentReference must not be null.");
        if (r22.f15548b != this) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("Provided document reference is from a different Cloud Firestore instance.");
    }
}
