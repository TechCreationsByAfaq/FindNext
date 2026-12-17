package E0;

import M0.C0325d;
import M0.C0327f;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import java.util.List;
import k0.C1243c;
import l0.C1292u;

/* renamed from: E0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0190h implements InterfaceC0222x0 {

    /* renamed from: a, reason: collision with root package name */
    public final ClipboardManager f2047a;

    public C0190h(Context r22) {
        Object r23 = r22.getSystemService("clipboard");
        kotlin.jvm.internal.l.e(r23, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.f2047a = (ClipboardManager) r23;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(C0327f r18) {
        boolean r02 = r18.a().isEmpty();
        String r22 = r18.f3739a;
        if (r02 == true) goto L63;
        SpannableString r03 = new SpannableString(r22);
        x2.i r23 = new x2.i(2, false);
        r23.f16851b = Parcel.obtain();
        List r12 = r18.a();
        int r32 = r12.size();
        int r52 = 0;
    L6:
        if (r52 >= r32) goto L62;
        C0325d r6 = (C0325d) r12.get(r52);
        M0.B r7 = (M0.B) r6.f3735a;
        ((Parcel) r23.f16851b).recycle();
        r23.f16851b = Parcel.obtain();
        long r8 = r7.f3673a.b();
        long r10 = C1292u.g;
        if (C1292u.c(r8, r10) == true) goto L10;
        r23.x((byte) 1);
        ((Parcel) r23.f16851b).writeLong(r7.f3673a.b());
    L10:
        long r122 = Y0.m.f7365c;
        long r14 = r7.f3674b;
        byte r9 = 2;
        if (Y0.m.a(r14, r122) == true) goto L13;
        r23.x((byte) 2);
        r23.z(r14);
    L13:
        R0.k r142 = r7.f3675c;
        if (r142 == null) goto L16;
        r23.x((byte) 3);
        ((Parcel) r23.f16851b).writeInt(r142.f6251a);
    L16:
        R0.i r143 = r7.f3676d;
        if (r143 == null) goto L25;
        r23.x((byte) 4);
        int r144 = r143.f6242a;
        if (R0.i.a(r144, 0) == false) goto L22;
    L20:
        byte r15 = 0;
    L24:
        r23.x(r15);
        goto L25
    L22:
        if (R0.i.a(r144, 1) == false) goto L20;
        r15 = 1;
    L25:
        R0.j r145 = r7.f3677e;
        if (r145 == null) goto L40;
        r23.x((byte) 5);
        int r146 = r145.f6243a;
        if (R0.j.a(r146, 0) == false) goto L31;
    L29:
        r9 = 0;
    L39:
        r23.x(r9);
        goto L40
    L31:
        if (R0.j.a(r146, 1) == false) goto L34;
        r9 = 1;
        goto L39
    L34:
        if (R0.j.a(r146, 2) == true) goto L39;
        if (R0.j.a(r146, 3) == false) goto L29;
        r9 = 3;
    L40:
        String r82 = r7.g;
        if (r82 == null) goto L43;
        r23.x((byte) 6);
        ((Parcel) r23.f16851b).writeString(r82);
    L43:
        long r83 = r7.f3679h;
        if (Y0.m.a(r83, r122) == true) goto L46;
        r23.x((byte) 7);
        r23.z(r83);
    L46:
        X0.a r84 = r7.f3680i;
        if (r84 == null) goto L49;
        r23.x((byte) 8);
        r23.y(r84.f7256a);
    L49:
        X0.o r85 = r7.j;
        if (r85 == null) goto L52;
        r23.x((byte) 9);
        r23.y(r85.f7282a);
        r23.y(r85.f7283b);
    L52:
        long r86 = r7.f3682l;
        if (C1292u.c(r86, r10) == true) goto L55;
        r23.x((byte) 10);
        ((Parcel) r23.f16851b).writeLong(r86);
    L55:
        X0.j r87 = r7.f3683m;
        if (r87 == null) goto L58;
        r23.x((byte) 11);
        ((Parcel) r23.f16851b).writeInt(r87.f7276a);
    L58:
        l0.Q r72 = r7.f3684n;
        if (r72 == null) goto L61;
        r23.x((byte) 12);
        ((Parcel) r23.f16851b).writeLong(r72.f13019a);
        long r88 = r72.f13020b;
        r23.y(C1243c.d(r88));
        r23.y(C1243c.e(r88));
        r23.y(r72.f13021c);
    L61:
        r03.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(((Parcel) r23.f16851b).marshall(), 0)), r6.f3736b, r6.f3737c, 33);
        r52 = r52 + 1;
        goto L6
    L62:
        r22 = r03;
    L63:
        this.f2047a.setPrimaryClip(ClipData.newPlainText("plain text", r22));
    }
}
