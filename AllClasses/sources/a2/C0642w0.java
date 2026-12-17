package a2;

import B3.C0098x;
import android.content.Context;
import android.content.Intent;
import com.findnext.app.LiveLocationService;
import com.google.firebase.firestore.FirebaseFirestore;
import t3.C1718f;

/* renamed from: a2.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0642w0 {

    /* renamed from: a, reason: collision with root package name */
    public static final O5.S f8647a = null;

    /* renamed from: b, reason: collision with root package name */
    public static final O5.S f8648b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final O5.S f8649c = null;

    /* renamed from: d, reason: collision with root package name */
    public static final O5.S f8650d = null;

    static {
        f8647a = O5.H.b(null);
        f8648b = O5.H.b(null);
        f8649c = O5.H.b(null);
        f8650d = O5.H.b(Boolean.FALSE);
    }

    public static void a(String r32, String r42) {
        kotlin.jvm.internal.l.g(r32, "uid");
        kotlin.jvm.internal.l.g(r42, "circle");
        Boolean r02 = Boolean.TRUE;
        O5.S r12 = f8650d;
        r12.getClass();
        r12.h(null, r02);
        FirebaseFirestore r03 = FirebaseFirestore.b();
        C1718f r43 = r03.a("findnextCircles").c(r42);
        r03.f10688i.m();
        K.K r13 = new K.K(r03);
        r13.h(r43.c("locations").c(r32));
        r13.h(r43.c("signals").c(r32));
        r13.f().addOnCompleteListener(new C0098x(13));
    }

    public static void b(Context r42, String r52) {
        kotlin.jvm.internal.l.g(r42, "context");
        O5.S r02 = f8647a;
        C0638v0 r12 = (C0638v0) r02.getValue();
        if (r12 != null) goto L5;
        return;
    L5:
        f8648b.g(null);
        r02.g(null);
        f8649c.g(r52);
        r42.stopService(new Intent(r42, LiveLocationService.class));
        a(r12.f8633a, r12.f8634b);
    }
}
