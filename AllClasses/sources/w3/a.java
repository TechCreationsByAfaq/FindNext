package W3;

import B3.D;
import K2.c;
import K2.f;
import U1.d;
import Y0.o;
import Y5.AbstractC0551b;
import Y5.j;
import Z5.b;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import b2.EnumC0731d;
import com.google.firebase.components.ComponentRegistrar;
import g2.InterfaceC1128b;
import j2.C1228b;
import j2.C1229c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import k3.e;
import kotlin.jvm.internal.l;
import m5.C1380c;
import n.x;
import s5.AbstractC1693g;
import s5.InterfaceC1690d;
import w0.InterfaceC1843a;

/* loaded from: classes.dex */
public class a implements c, e, d, InterfaceC1843a, InterfaceC1128b, x {

    /* renamed from: a, reason: collision with root package name */
    public static a f7178a;

    public static j f(String r52) {
        if ((r52.length() % 2) != 0) goto L10;
        int r02 = r52.length() / 2;
        byte[] r12 = new byte[r02];
        int r22 = 0;
    L5:
        if (r22 >= r02) goto L8;
        int r32 = r22 * 2;
        int r42 = b.a(r52.charAt(r32)) << 4;
        r12[r22] = (byte) (b.a(r52.charAt(r32 + 1)) + r42);
        r22 = r22 + 1;
        goto L5
    L8:
        return new j(r12);
    L10:
        throw new IllegalArgumentException("Unexpected hex string: ".concat(r52).toString());
    }

    public static j g(String r32) {
        l.g(r32, "<this>");
        byte[] r12 = r32.getBytes(K5.a.f3495a);
        l.f(r12, "this as java.lang.String).getBytes(charset)");
        j r02 = new j(r12);
        r02.f7559c = r32;
        return r02;
    }

    public static j j(byte[] r8) {
        j r02 = j.f7556d;
        int r03 = r8.length;
        AbstractC0551b.e(r8.length, 0, r03);
        AbstractC1693g.r(r03, r8.length);
        byte[] r82 = Arrays.copyOfRange(r8, 0, r03);
        l.f(r82, "copyOfRange(...)");
        return new j(r82);
    }

    @Override // w0.InterfaceC1843a
    public /* synthetic */ long C(int r12, long r22, long r42) {
        return 0;
    }

    @Override // w0.InterfaceC1843a
    public /* synthetic */ long Y(int r12, long r22) {
        return 0;
    }

    @Override // k3.e
    public List a(ComponentRegistrar r12) {
        ArrayList r02 = new ArrayList();
        Iterator r122 = r12.getComponents().iterator();
    L4:
        if (r122.hasNext() == false) goto L9;
        k3.b r13 = (k3.b) r122.next();
        String r32 = r13.f12921a;
        if (r32 == null) goto L8;
        D r8 = new D(6, r32, r13);
        int r7 = r13.f12925e;
        Set r9 = r13.g;
        r13 = new k3.b(r32, r13.f12922b, r13.f12923c, r13.f12924d, r7, r8, r9);
    L8:
        r02.add(r13);
        goto L4
    L9:
        return r02;
    }

    @Override // K2.c
    public int d(Context r12, String r22, boolean r32) {
        return f.c(r12, r22, r32);
    }

    @Override // K2.c
    public int e(Context r12, String r22) {
        return f.a(r12, r22);
    }

    @Override // w0.InterfaceC1843a
    public Object e0(long r12, long r32, InterfaceC1690d r52) {
        return new o(0);
    }

    @Override // n5.InterfaceC1406a
    public Object get() {
        C1380c r02 = new C1380c();
        HashMap r12 = new HashMap();
        EnumC0731d r22 = EnumC0731d.f9535a;
        Set r8 = Collections.emptySet();
        if (r8 == null) goto L23;
        r12.put(r22, new C1229c(30000, 86400000, r8));
        EnumC0731d r23 = EnumC0731d.f9537c;
        Set r82 = Collections.emptySet();
        if (r82 == null) goto L21;
        r12.put(r23, new C1229c(1000, 86400000, r82));
        EnumC0731d r24 = EnumC0731d.f9536b;
        if (Collections.emptySet() == null) goto L19;
        Set r15 = Collections.unmodifiableSet(new HashSet(Arrays.asList(new j2.e[]{j2.e.f12700a, j2.e.f12701b})));
        if (r15 == null) goto L17;
        r12.put(r24, new C1229c(86400000, 86400000, r15));
        if (r12.keySet().size() < EnumC0731d.values().length) goto L15;
        new HashMap();
        return new C1228b(r02, r12);
    L15:
        throw new IllegalStateException("Not all priorities have been configured");
    L17:
        throw new NullPointerException("Null flags");
    L19:
        throw new NullPointerException("Null flags");
    L21:
        throw new NullPointerException("Null flags");
    L23:
        throw new NullPointerException("Null flags");
    }

    public Signature[] h(PackageManager r22, String r32) {
        return r22.getPackageInfo(r32, 64).signatures;
    }

    @Override // n.x
    public boolean i(n.l r12) {
        return false;
    }

    @Override // w0.InterfaceC1843a
    public Object v(long r12, InterfaceC1690d r32) {
        return new o(0);
    }

    @Override // U1.d
    public void q() {
    }

    @Override // n.x
    public void b(n.l r12, boolean r22) {
    }

    @Override // U1.d
    public void c(int r12, Serializable r22) {
    }
}
