package a2;

import S.C0461b0;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import d.C0966h;
import java.util.List;
import o5.C1514n;

/* loaded from: classes.dex */
public final /* synthetic */ class E0 implements B5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7736a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7737b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7738c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7739d;

    public /* synthetic */ E0(B5.c r22, String r32, S.X r42) {
        this.f7736a = 4;
        this.f7738c = r22;
        this.f7739d = r32;
        this.f7737b = r42;
    }

    @Override // B5.a
    public final Object invoke() {
        C1514n r32 = C1514n.f14137a;
        Object r42 = this.f7737b;
        Object r52 = this.f7739d;
        Object r6 = this.f7738c;
        switch(this.f7736a) {
            case 0: goto L21;
            case 1: goto L19;
            case 2: goto L15;
            case 3: goto L6;
            default: goto L4;
        };
    L4:
        ((B5.c) r6).invoke((String) r52);
        List r02 = W2.f8096a;
        S.X r43 = (S.X) r42;
        r43.setValue(Boolean.FALSE);
        return r32;
    L6:
        Context r44 = (Context) r42;
        if (AbstractC0623r1.j(r44) == EnumC0554a.f8163c) goto L10;
        C0966h r62 = (C0966h) r6;
        r62.a(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
    L13:
        return r32;
    L10:
        if (Build.VERSION.SDK_INT != 29) goto L12;
        ((C0966h) r52).a("android.permission.ACCESS_BACKGROUND_LOCATION");
        goto L13
    L12:
        r44.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", r44.getPackageName(), null)));
        goto L13
    L19:
        S.X r63 = (S.X) r6;
        r63.setValue((String) ((S.X) r42).getValue());
        S.X r53 = (S.X) r52;
        r53.setValue(EnumC0643w1.f8652b);
        return r32;
    L21:
        ((S.X) r42).setValue(Boolean.TRUE);
        S.X r64 = (S.X) r6;
        if (((String) r64.getValue()) == null) goto L24;
        r64.setValue(null);
        C0461b0 r54 = (C0461b0) r52;
        r54.g(r54.f() + 1);
    L24:
        return r32;
    L15:
        if (((EnumC0554a) ((S.X) r42).getValue()) != EnumC0554a.f8161a) goto L17;
        C0966h r65 = (C0966h) r6;
        r65.a(new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"});
    L18:
        return r32;
    L17:
        C0461b0 r55 = (C0461b0) r52;
        r55.g(r55.f() + 1);
        goto L18
    }

    public /* synthetic */ E0(Object r12, Object r22, Object r32, int r42) {
        this.f7736a = r42;
        this.f7737b = r12;
        this.f7738c = r22;
        this.f7739d = r32;
    }
}
