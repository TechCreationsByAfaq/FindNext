package k2;

import android.database.Cursor;
import android.util.Base64;
import b2.C0729b;
import b2.EnumC0731d;
import e2.C1011b;
import g2.InterfaceC1128b;
import java.util.ArrayList;
import java.util.List;
import n2.AbstractC1396a;

/* renamed from: k2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1259e implements InterfaceC1260f, InterfaceC1128b {

    /* renamed from: b, reason: collision with root package name */
    public static final C1259e f12897b = null;

    /* renamed from: c, reason: collision with root package name */
    public static final C1259e f12898c = null;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12899a;

    static {
        f12897b = new C1259e(0);
        f12898c = new C1259e(1);
    }

    public /* synthetic */ C1259e(int r12) {
        this.f12899a = r12;
    }

    @Override // k2.InterfaceC1260f
    public Object apply(Object r8) {
        Cursor r82 = (Cursor) r8;
        switch(this.f12899a) {
            case 0: goto L17;
            default: goto L4;
        };
    L4:
        C0729b r22 = C1262h.f12902e;
        ArrayList r23 = new ArrayList();
    L6:
        if (r82.moveToNext() == false) goto L16;
        String r32 = r82.getString(1);
        if (r32 == null) goto L15;
        EnumC0731d r42 = AbstractC1396a.b(r82.getInt(2));
        String r52 = r82.getString(3);
        if (r52 != null) goto L12;
        byte[] r53 = null;
    L13:
        r23.add(new C1011b(r32, r53, r42));
        goto L6
    L12:
        r53 = Base64.decode(r52, 0);
        goto L13
    L15:
        throw new NullPointerException("Null backendName");
    L16:
        return r23;
    L17:
        C0729b r24 = C1262h.f12902e;
        ArrayList r25 = new ArrayList();
        int r33 = 0;
    L19:
        if (r82.moveToNext() == false) goto L21;
        byte[] r43 = r82.getBlob(0);
        r25.add(r43);
        r33 = r33 + r43.length;
        goto L19
    L21:
        byte[] r83 = new byte[r33];
        int r34 = 0;
        int r44 = 0;
    L23:
        if (r34 >= r25.size()) goto L25;
        byte[] r54 = (byte[]) r25.get(r34);
        System.arraycopy(r54, 0, r83, r44, r54.length);
        r44 = r44 + r54.length;
        r34 = r34 + 1;
        goto L23
    L25:
        return r83;
    }

    @Override // n5.InterfaceC1406a
    public Object get() {
        List r02 = C1265k.f12912c;
        return 4;
    }
}
