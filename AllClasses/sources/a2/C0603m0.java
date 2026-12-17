package a2;

import S.C0461b0;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import d.C0966h;
import g1.AbstractC1126h;
import java.util.List;
import o5.C1514n;

/* renamed from: a2.m0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0603m0 implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8428a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8429b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8430c;

    public /* synthetic */ C0603m0(int r12, Object r22, Object r32) {
        this.f8428a = r12;
        this.f8429b = r22;
        this.f8430c = r32;
    }

    @Override // B5.a
    public final Object invoke() {
        C1514n r02 = C1514n.f14137a;
        Object r12 = this.f8429b;
        Object r22 = this.f8430c;
        switch(this.f8428a) {
            case 0: goto L23;
            case 1: goto L21;
            case 2: goto L18;
            case 3: goto L15;
            case 4: goto L13;
            case 5: goto L6;
            default: goto L4;
        };
    L4:
        B5.c r13 = (B5.c) r12;
        r13.invoke(((C0622r0) r22).f8532a);
        return r02;
    L6:
        Context r14 = (Context) r12;
        if (Build.VERSION.SDK_INT >= 33) goto L9;
    L11:
        r14.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", r14.getPackageName(), null)));
    L12:
        return r02;
    L9:
        if (AbstractC1126h.checkSelfPermission(r14, "android.permission.POST_NOTIFICATIONS") == 0) goto L11;
        ((C0966h) r22).a("android.permission.POST_NOTIFICATIONS");
        goto L12
    L13:
        List r32 = AbstractC0639v1.f8639a;
        B5.c r15 = (B5.c) r12;
        r15.invoke((String) ((S.X) r22).getValue());
        return r02;
    L15:
        String r16 = ((O1) r12).f7927a;
        List r33 = AbstractC0639v1.f8639a;
        ((S.X) r22).setValue(r16);
        return r02;
    L21:
        ((S.X) r22).setValue(Boolean.FALSE);
        ((B5.a) r12).invoke();
        return r02;
    L23:
        B5.c r17 = (B5.c) r12;
        r17.invoke(((C0571e0) r22).f8250a);
        return r02;
    L18:
        if (((Boolean) ((S.X) r12).getValue()).booleanValue() == true) goto L20;
        C0461b0 r23 = (C0461b0) r22;
        r23.g(r23.f() + 1);
    L20:
        return r02;
    }
}
