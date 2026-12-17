package K;

import androidx.datastore.preferences.protobuf.AbstractC0669j;
import androidx.datastore.preferences.protobuf.AbstractC0680v;
import androidx.datastore.preferences.protobuf.AbstractC0682x;
import androidx.datastore.preferences.protobuf.C0666g;
import androidx.datastore.preferences.protobuf.C0673n;
import androidx.datastore.preferences.protobuf.C0684z;
import androidx.datastore.preferences.protobuf.InterfaceC0681w;
import androidx.datastore.preferences.protobuf.s0;
import com.google.protobuf.AbstractC0899e;
import com.google.protobuf.AbstractC0911k;
import com.google.protobuf.AbstractC0919o;
import com.google.protobuf.AbstractC0926s;
import com.google.protobuf.AbstractC0936z;
import com.google.protobuf.C0916m0;
import com.google.protobuf.C0930u;
import com.google.protobuf.InterfaceC0927s0;
import com.google.protobuf.T0;
import java.nio.charset.Charset;
import java.util.List;

/* renamed from: K.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0272m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3275a;

    /* renamed from: b, reason: collision with root package name */
    public int f3276b;

    /* renamed from: c, reason: collision with root package name */
    public int f3277c;

    /* renamed from: d, reason: collision with root package name */
    public int f3278d;

    /* renamed from: e, reason: collision with root package name */
    public Object f3279e;

    public /* synthetic */ C0272m() {
        this.f3275a = 1;
    }

    public static void W(int r02) {
        if ((r02 & 3) != 0) goto L6;
        return;
    L6:
        throw com.google.protobuf.M.g();
    }

    public static void X(int r02) {
        if ((r02 & 7) != 0) goto L6;
        return;
    L6:
        throw com.google.protobuf.M.g();
    }

    public void A(List r6) {
        boolean r02 = r6 instanceof AbstractC0936z;
        AbstractC0919o r32 = (AbstractC0919o) this.f3279e;
        if (r02 == false) goto L20;
        AbstractC0936z r03 = (AbstractC0936z) r6;
        int r62 = this.f3276b & 7;
        if (r62 == 2) goto L16;
        if (r62 != 5) goto L15;
    L7:
        r03.d(r32.o());
        if (r32.e() == true) goto L9;
        int r63 = r32.x();
        if (r63 == this.f3276b) goto L7;
        this.f3278d = r63;
        return;
    L9:
        return;
    L15:
        throw com.google.protobuf.M.d();
    L16:
        int r64 = r32.y();
        W(r64);
        int r42 = r32.d() + r64;
    L17:
        r03.d(r32.o());
        if (r32.d() < r42) goto L17;
        return;
    L20:
        int r04 = this.f3276b & 7;
        if (r04 == 2) goto L32;
        if (r04 != 5) goto L31;
    L23:
        r6.add(Float.valueOf(r32.o()));
        if (r32.e() == true) goto L25;
        int r05 = r32.x();
        if (r05 == this.f3276b) goto L23;
        this.f3278d = r05;
        return;
    L25:
        return;
    L31:
        throw com.google.protobuf.M.d();
    L32:
        int r06 = r32.y();
        W(r06);
        int r12 = r32.d() + r06;
    L33:
        r6.add(Float.valueOf(r32.o()));
        if (r32.d() < r12) goto L33;
    }

    public void B(InterfaceC0681w r52) {
        int r02 = this.f3276b & 7;
        AbstractC0669j r12 = (AbstractC0669j) this.f3279e;
        if (r02 != 0) goto L5;
    L13:
        androidx.datastore.preferences.protobuf.V r22 = (androidx.datastore.preferences.protobuf.V) r52;
        r22.add(Integer.valueOf(r12.m()));
        if (r12.c() == true) goto L15;
        int r03 = r12.u();
        if (r03 == this.f3276b) goto L13;
        this.f3278d = r03;
        return;
    L15:
        return;
    L5:
        if (r02 != 2) goto L12;
        int r04 = r12.v();
        int r23 = r12.b() + r04;
    L7:
        androidx.datastore.preferences.protobuf.V r32 = (androidx.datastore.preferences.protobuf.V) r52;
        r32.add(Integer.valueOf(r12.m()));
        if (r12.b() < r23) goto L7;
        T(r23);
        return;
    L12:
        throw C0684z.b();
    }

    public void C(List r42) {
        boolean r02 = r42 instanceof com.google.protobuf.G;
        AbstractC0919o r22 = (AbstractC0919o) this.f3279e;
        if (r02 == false) goto L20;
        com.google.protobuf.G r03 = (com.google.protobuf.G) r42;
        int r43 = this.f3276b & 7;
        if (r43 == 0) goto L13;
        if (r43 != 2) goto L12;
        int r44 = r22.y();
        int r12 = r22.d() + r44;
    L8:
        r03.d(r22.p());
        if (r22.d() < r12) goto L8;
        T(r12);
        return;
    L12:
        throw com.google.protobuf.M.d();
    L13:
        r03.d(r22.p());
        if (r22.e() == true) goto L15;
        int r45 = r22.x();
        if (r45 == this.f3276b) goto L13;
        this.f3278d = r45;
        return;
    L15:
        return;
    L20:
        int r04 = this.f3276b & 7;
        if (r04 == 0) goto L30;
        if (r04 != 2) goto L29;
        int r05 = r22.y();
        int r13 = r22.d() + r05;
    L24:
        r42.add(Integer.valueOf(r22.p()));
        if (r22.d() < r13) goto L24;
        T(r13);
        return;
    L29:
        throw com.google.protobuf.M.d();
    L30:
        r42.add(Integer.valueOf(r22.p()));
        if (r22.e() == true) goto L32;
        int r06 = r22.x();
        if (r06 == this.f3276b) goto L30;
        this.f3278d = r06;
        return;
    }

    public void D(InterfaceC0681w r6) {
        int r02 = this.f3276b & 7;
        AbstractC0669j r12 = (AbstractC0669j) this.f3279e;
        if (r02 != 0) goto L5;
    L13:
        Long r03 = Long.valueOf(r12.n());
        ((androidx.datastore.preferences.protobuf.V) r6).add(r03);
        if (r12.c() == true) goto L15;
        int r04 = r12.u();
        if (r04 == this.f3276b) goto L13;
        this.f3278d = r04;
        return;
    L15:
        return;
    L5:
        if (r02 != 2) goto L12;
        int r05 = r12.v();
        int r22 = r12.b() + r05;
    L7:
        Long r06 = Long.valueOf(r12.n());
        ((androidx.datastore.preferences.protobuf.V) r6).add(r06);
        if (r12.b() < r22) goto L7;
        T(r22);
        return;
    L12:
        throw C0684z.b();
    }

    public void E(List r6) {
        boolean r02 = r6 instanceof com.google.protobuf.V;
        AbstractC0919o r22 = (AbstractC0919o) this.f3279e;
        if (r02 == false) goto L20;
        com.google.protobuf.V r03 = (com.google.protobuf.V) r6;
        int r62 = this.f3276b & 7;
        if (r62 == 0) goto L13;
        if (r62 != 2) goto L12;
        int r63 = r22.y();
        int r12 = r22.d() + r63;
    L8:
        r03.d(r22.q());
        if (r22.d() < r12) goto L8;
        T(r12);
        return;
    L12:
        throw com.google.protobuf.M.d();
    L13:
        r03.d(r22.q());
        if (r22.e() == true) goto L15;
        int r64 = r22.x();
        if (r64 == this.f3276b) goto L13;
        this.f3278d = r64;
        return;
    L15:
        return;
    L20:
        int r04 = this.f3276b & 7;
        if (r04 == 0) goto L30;
        if (r04 != 2) goto L29;
        int r05 = r22.y();
        int r13 = r22.d() + r05;
    L24:
        r6.add(Long.valueOf(r22.q()));
        if (r22.d() < r13) goto L24;
        T(r13);
        return;
    L29:
        throw com.google.protobuf.M.d();
    L30:
        r6.add(Long.valueOf(r22.q()));
        if (r22.e() == true) goto L32;
        int r06 = r22.x();
        if (r06 == this.f3276b) goto L30;
        this.f3278d = r06;
        return;
    }

    public void F(InterfaceC0681w r52) {
        int r02 = this.f3276b & 7;
        AbstractC0669j r22 = (AbstractC0669j) this.f3279e;
        if (r02 != 2) goto L5;
        int r03 = r22.v();
        if ((r03 & 3) != 0) goto L22;
        int r12 = r22.b() + r03;
    L18:
        androidx.datastore.preferences.protobuf.V r32 = (androidx.datastore.preferences.protobuf.V) r52;
        r32.add(Integer.valueOf(r22.o()));
        if (r22.b() < r12) goto L18;
        return;
    L22:
        throw new C0684z("Failed to parse the message.");
    L5:
        if (r02 != 5) goto L14;
    L6:
        androidx.datastore.preferences.protobuf.V r13 = (androidx.datastore.preferences.protobuf.V) r52;
        r13.add(Integer.valueOf(r22.o()));
        if (r22.c() == true) goto L8;
        int r04 = r22.u();
        if (r04 == this.f3276b) goto L6;
        this.f3278d = r04;
        return;
    L8:
        return;
    L14:
        throw C0684z.b();
    }

    public void G(List r6) {
        boolean r02 = r6 instanceof com.google.protobuf.G;
        AbstractC0919o r32 = (AbstractC0919o) this.f3279e;
        if (r02 == false) goto L20;
        com.google.protobuf.G r03 = (com.google.protobuf.G) r6;
        int r62 = this.f3276b & 7;
        if (r62 == 2) goto L16;
        if (r62 != 5) goto L15;
    L7:
        r03.d(r32.r());
        if (r32.e() == true) goto L9;
        int r63 = r32.x();
        if (r63 == this.f3276b) goto L7;
        this.f3278d = r63;
        return;
    L9:
        return;
    L15:
        throw com.google.protobuf.M.d();
    L16:
        int r64 = r32.y();
        W(r64);
        int r42 = r32.d() + r64;
    L17:
        r03.d(r32.r());
        if (r32.d() < r42) goto L17;
        return;
    L20:
        int r04 = this.f3276b & 7;
        if (r04 == 2) goto L32;
        if (r04 != 5) goto L31;
    L23:
        r6.add(Integer.valueOf(r32.r()));
        if (r32.e() == true) goto L25;
        int r05 = r32.x();
        if (r05 == this.f3276b) goto L23;
        this.f3278d = r05;
        return;
    L25:
        return;
    L31:
        throw com.google.protobuf.M.d();
    L32:
        int r06 = r32.y();
        W(r06);
        int r12 = r32.d() + r06;
    L33:
        r6.add(Integer.valueOf(r32.r()));
        if (r32.d() < r12) goto L33;
    }

    public void H(InterfaceC0681w r6) {
        int r02 = this.f3276b & 7;
        AbstractC0669j r22 = (AbstractC0669j) this.f3279e;
        if (r02 != 1) goto L5;
    L16:
        androidx.datastore.preferences.protobuf.V r12 = (androidx.datastore.preferences.protobuf.V) r6;
        r12.add(Long.valueOf(r22.p()));
        if (r22.c() == true) goto L18;
        int r03 = r22.u();
        if (r03 == this.f3276b) goto L16;
        this.f3278d = r03;
        return;
    L18:
        return;
    L5:
        if (r02 != 2) goto L15;
        int r04 = r22.v();
        if ((r04 & 7) != 0) goto L13;
        int r13 = r22.b() + r04;
    L9:
        Long r05 = Long.valueOf(r22.p());
        ((androidx.datastore.preferences.protobuf.V) r6).add(r05);
        if (r22.b() < r13) goto L9;
        return;
    L13:
        throw new C0684z("Failed to parse the message.");
    L15:
        throw C0684z.b();
    }

    public void I(List r7) {
        boolean r02 = r7 instanceof com.google.protobuf.V;
        AbstractC0919o r32 = (AbstractC0919o) this.f3279e;
        if (r02 == false) goto L20;
        com.google.protobuf.V r03 = (com.google.protobuf.V) r7;
        int r72 = this.f3276b & 7;
        if (r72 == 1) goto L13;
        if (r72 != 2) goto L12;
        int r73 = r32.y();
        X(r73);
        int r12 = r32.d() + r73;
    L8:
        r03.d(r32.s());
        if (r32.d() < r12) goto L8;
        return;
    L12:
        throw com.google.protobuf.M.d();
    L13:
        r03.d(r32.s());
        if (r32.e() == true) goto L15;
        int r74 = r32.x();
        if (r74 == this.f3276b) goto L13;
        this.f3278d = r74;
        return;
    L15:
        return;
    L20:
        int r04 = this.f3276b & 7;
        if (r04 == 1) goto L29;
        if (r04 != 2) goto L28;
        int r05 = r32.y();
        X(r05);
        int r13 = r32.d() + r05;
    L24:
        r7.add(Long.valueOf(r32.s()));
        if (r32.d() < r13) goto L24;
        return;
    L28:
        throw com.google.protobuf.M.d();
    L29:
        r7.add(Long.valueOf(r32.s()));
        if (r32.e() == true) goto L31;
        int r06 = r32.x();
        if (r06 == this.f3276b) goto L29;
        this.f3278d = r06;
        return;
    }

    public void J(InterfaceC0681w r52) {
        int r02 = this.f3276b & 7;
        AbstractC0669j r12 = (AbstractC0669j) this.f3279e;
        if (r02 != 0) goto L5;
    L13:
        androidx.datastore.preferences.protobuf.V r22 = (androidx.datastore.preferences.protobuf.V) r52;
        r22.add(Integer.valueOf(r12.q()));
        if (r12.c() == true) goto L15;
        int r03 = r12.u();
        if (r03 == this.f3276b) goto L13;
        this.f3278d = r03;
        return;
    L15:
        return;
    L5:
        if (r02 != 2) goto L12;
        int r04 = r12.v();
        int r23 = r12.b() + r04;
    L7:
        androidx.datastore.preferences.protobuf.V r32 = (androidx.datastore.preferences.protobuf.V) r52;
        r32.add(Integer.valueOf(r12.q()));
        if (r12.b() < r23) goto L7;
        T(r23);
        return;
    L12:
        throw C0684z.b();
    }

    public void K(List r42) {
        boolean r02 = r42 instanceof com.google.protobuf.G;
        AbstractC0919o r22 = (AbstractC0919o) this.f3279e;
        if (r02 == false) goto L20;
        com.google.protobuf.G r03 = (com.google.protobuf.G) r42;
        int r43 = this.f3276b & 7;
        if (r43 == 0) goto L13;
        if (r43 != 2) goto L12;
        int r44 = r22.y();
        int r12 = r22.d() + r44;
    L8:
        r03.d(r22.t());
        if (r22.d() < r12) goto L8;
        T(r12);
        return;
    L12:
        throw com.google.protobuf.M.d();
    L13:
        r03.d(r22.t());
        if (r22.e() == true) goto L15;
        int r45 = r22.x();
        if (r45 == this.f3276b) goto L13;
        this.f3278d = r45;
        return;
    L15:
        return;
    L20:
        int r04 = this.f3276b & 7;
        if (r04 == 0) goto L30;
        if (r04 != 2) goto L29;
        int r05 = r22.y();
        int r13 = r22.d() + r05;
    L24:
        r42.add(Integer.valueOf(r22.t()));
        if (r22.d() < r13) goto L24;
        T(r13);
        return;
    L29:
        throw com.google.protobuf.M.d();
    L30:
        r42.add(Integer.valueOf(r22.t()));
        if (r22.e() == true) goto L32;
        int r06 = r22.x();
        if (r06 == this.f3276b) goto L30;
        this.f3278d = r06;
        return;
    }

    public void L(InterfaceC0681w r6) {
        int r02 = this.f3276b & 7;
        AbstractC0669j r12 = (AbstractC0669j) this.f3279e;
        if (r02 != 0) goto L5;
    L13:
        Long r03 = Long.valueOf(r12.r());
        ((androidx.datastore.preferences.protobuf.V) r6).add(r03);
        if (r12.c() == true) goto L15;
        int r04 = r12.u();
        if (r04 == this.f3276b) goto L13;
        this.f3278d = r04;
        return;
    L15:
        return;
    L5:
        if (r02 != 2) goto L12;
        int r05 = r12.v();
        int r22 = r12.b() + r05;
    L7:
        Long r06 = Long.valueOf(r12.r());
        ((androidx.datastore.preferences.protobuf.V) r6).add(r06);
        if (r12.b() < r22) goto L7;
        T(r22);
        return;
    L12:
        throw C0684z.b();
    }

    public void M(List r6) {
        boolean r02 = r6 instanceof com.google.protobuf.V;
        AbstractC0919o r22 = (AbstractC0919o) this.f3279e;
        if (r02 == false) goto L20;
        com.google.protobuf.V r03 = (com.google.protobuf.V) r6;
        int r62 = this.f3276b & 7;
        if (r62 == 0) goto L13;
        if (r62 != 2) goto L12;
        int r63 = r22.y();
        int r12 = r22.d() + r63;
    L8:
        r03.d(r22.u());
        if (r22.d() < r12) goto L8;
        T(r12);
        return;
    L12:
        throw com.google.protobuf.M.d();
    L13:
        r03.d(r22.u());
        if (r22.e() == true) goto L15;
        int r64 = r22.x();
        if (r64 == this.f3276b) goto L13;
        this.f3278d = r64;
        return;
    L15:
        return;
    L20:
        int r04 = this.f3276b & 7;
        if (r04 == 0) goto L30;
        if (r04 != 2) goto L29;
        int r05 = r22.y();
        int r13 = r22.d() + r05;
    L24:
        r6.add(Long.valueOf(r22.u()));
        if (r22.d() < r13) goto L24;
        T(r13);
        return;
    L29:
        throw com.google.protobuf.M.d();
    L30:
        r6.add(Long.valueOf(r22.u()));
        if (r22.e() == true) goto L32;
        int r06 = r22.x();
        if (r06 == this.f3276b) goto L30;
        this.f3278d = r06;
        return;
    }

    public void N(InterfaceC0681w r52, boolean r6) {
        if ((this.f3276b & 7) != 2) goto L16;
    L4:
        AbstractC0669j r02 = (AbstractC0669j) this.f3279e;
        if (r6 == false) goto L7;
        U(2);
        String r22 = r02.t();
    L8:
        ((androidx.datastore.preferences.protobuf.V) r52).add(r22);
        if (r02.c() == true) goto L10;
        int r03 = r02.u();
        if (r03 == this.f3276b) goto L4;
        this.f3278d = r03;
        return;
    L10:
        return;
    L7:
        U(2);
        r22 = r02.s();
        goto L8
    L16:
        throw C0684z.b();
    }

    public void O(List r52, boolean r6) {
        if ((this.f3276b & 7) != 2) goto L26;
        boolean r02 = r52 instanceof com.google.protobuf.Q;
        AbstractC0919o r22 = (AbstractC0919o) this.f3279e;
        if (r02 == false) goto L15;
        if (r6 == true) goto L15;
        com.google.protobuf.Q r03 = (com.google.protobuf.Q) r52;
    L8:
        r03.g(m());
        if (r22.e() == true) goto L10;
        int r53 = r22.x();
        if (r53 == this.f3276b) goto L8;
        this.f3278d = r53;
        return;
    L10:
        return;
    L15:
        if (r6 == false) goto L17;
        U(2);
        String r04 = r22.w();
    L18:
        r52.add(r04);
        if (r22.e() == true) goto L20;
        int r05 = r22.x();
        if (r05 == this.f3276b) goto L15;
        this.f3278d = r05;
        return;
    L20:
        return;
    L17:
        U(2);
        r04 = r22.v();
        goto L18
    L26:
        throw com.google.protobuf.M.d();
    }

    public void P(InterfaceC0681w r52) {
        int r02 = this.f3276b & 7;
        AbstractC0669j r12 = (AbstractC0669j) this.f3279e;
        if (r02 != 0) goto L5;
    L13:
        androidx.datastore.preferences.protobuf.V r22 = (androidx.datastore.preferences.protobuf.V) r52;
        r22.add(Integer.valueOf(r12.v()));
        if (r12.c() == true) goto L15;
        int r03 = r12.u();
        if (r03 == this.f3276b) goto L13;
        this.f3278d = r03;
        return;
    L15:
        return;
    L5:
        if (r02 != 2) goto L12;
        int r04 = r12.v();
        int r23 = r12.b() + r04;
    L7:
        androidx.datastore.preferences.protobuf.V r32 = (androidx.datastore.preferences.protobuf.V) r52;
        r32.add(Integer.valueOf(r12.v()));
        if (r12.b() < r23) goto L7;
        T(r23);
        return;
    L12:
        throw C0684z.b();
    }

    public void Q(List r42) {
        boolean r02 = r42 instanceof com.google.protobuf.G;
        AbstractC0919o r22 = (AbstractC0919o) this.f3279e;
        if (r02 == false) goto L20;
        com.google.protobuf.G r03 = (com.google.protobuf.G) r42;
        int r43 = this.f3276b & 7;
        if (r43 == 0) goto L13;
        if (r43 != 2) goto L12;
        int r44 = r22.y();
        int r12 = r22.d() + r44;
    L8:
        r03.d(r22.y());
        if (r22.d() < r12) goto L8;
        T(r12);
        return;
    L12:
        throw com.google.protobuf.M.d();
    L13:
        r03.d(r22.y());
        if (r22.e() == true) goto L15;
        int r45 = r22.x();
        if (r45 == this.f3276b) goto L13;
        this.f3278d = r45;
        return;
    L15:
        return;
    L20:
        int r04 = this.f3276b & 7;
        if (r04 == 0) goto L30;
        if (r04 != 2) goto L29;
        int r05 = r22.y();
        int r13 = r22.d() + r05;
    L24:
        r42.add(Integer.valueOf(r22.y()));
        if (r22.d() < r13) goto L24;
        T(r13);
        return;
    L29:
        throw com.google.protobuf.M.d();
    L30:
        r42.add(Integer.valueOf(r22.y()));
        if (r22.e() == true) goto L32;
        int r06 = r22.x();
        if (r06 == this.f3276b) goto L30;
        this.f3278d = r06;
        return;
    }

    public void R(InterfaceC0681w r6) {
        int r02 = this.f3276b & 7;
        AbstractC0669j r12 = (AbstractC0669j) this.f3279e;
        if (r02 != 0) goto L5;
    L13:
        Long r03 = Long.valueOf(r12.w());
        ((androidx.datastore.preferences.protobuf.V) r6).add(r03);
        if (r12.c() == true) goto L15;
        int r04 = r12.u();
        if (r04 == this.f3276b) goto L13;
        this.f3278d = r04;
        return;
    L15:
        return;
    L5:
        if (r02 != 2) goto L12;
        int r05 = r12.v();
        int r22 = r12.b() + r05;
    L7:
        Long r06 = Long.valueOf(r12.w());
        ((androidx.datastore.preferences.protobuf.V) r6).add(r06);
        if (r12.b() < r22) goto L7;
        T(r22);
        return;
    L12:
        throw C0684z.b();
    }

    public void S(List r6) {
        boolean r02 = r6 instanceof com.google.protobuf.V;
        AbstractC0919o r22 = (AbstractC0919o) this.f3279e;
        if (r02 == false) goto L20;
        com.google.protobuf.V r03 = (com.google.protobuf.V) r6;
        int r62 = this.f3276b & 7;
        if (r62 == 0) goto L13;
        if (r62 != 2) goto L12;
        int r63 = r22.y();
        int r12 = r22.d() + r63;
    L8:
        r03.d(r22.z());
        if (r22.d() < r12) goto L8;
        T(r12);
        return;
    L12:
        throw com.google.protobuf.M.d();
    L13:
        r03.d(r22.z());
        if (r22.e() == true) goto L15;
        int r64 = r22.x();
        if (r64 == this.f3276b) goto L13;
        this.f3278d = r64;
        return;
    L15:
        return;
    L20:
        int r04 = this.f3276b & 7;
        if (r04 == 0) goto L30;
        if (r04 != 2) goto L29;
        int r05 = r22.y();
        int r13 = r22.d() + r05;
    L24:
        r6.add(Long.valueOf(r22.z()));
        if (r22.d() < r13) goto L24;
        T(r13);
        return;
    L29:
        throw com.google.protobuf.M.d();
    L30:
        r6.add(Long.valueOf(r22.z()));
        if (r22.e() == true) goto L32;
        int r06 = r22.x();
        if (r06 == this.f3276b) goto L30;
        this.f3278d = r06;
        return;
    }

    public void T(int r22) {
        switch(this.f3275a) {
            case 3: goto L10;
            default: goto L5;
        };
    L5:
        if (((AbstractC0919o) this.f3279e).d() != r22) goto L8;
        return;
    L8:
        throw com.google.protobuf.M.h();
    L10:
        if (((AbstractC0669j) this.f3279e).b() != r22) goto L13;
        return;
    L13:
        throw C0684z.e();
    }

    public void U(int r22) {
        switch(this.f3275a) {
            case 3: goto L10;
            default: goto L5;
        };
    L5:
        if ((this.f3276b & 7) != r22) goto L8;
        return;
    L8:
        throw com.google.protobuf.M.d();
    L10:
        if ((this.f3276b & 7) != r22) goto L13;
        return;
    L13:
        throw C0684z.b();
    }

    public boolean V() {
        switch(this.f3275a) {
            case 3: goto L12;
            default: goto L4;
        };
    L4:
        AbstractC0919o r02 = (AbstractC0919o) this.f3279e;
        if (r02.e() == true) goto L10;
        int r12 = this.f3276b;
        if (r12 == this.f3277c) goto L10;
        return r02.A(r12);
    L10:
        return false;
    L12:
        AbstractC0669j r03 = (AbstractC0669j) this.f3279e;
        if (r03.c() == true) goto L18;
        int r13 = this.f3276b;
        if (r13 == this.f3277c) goto L18;
        return r03.x(r13);
    L18:
        return false;
    }

    public C0273n a(int r52) {
        return new C0273n(v0.c.T((M0.G) this.f3279e, r52), r52, 1);
    }

    public int b() {
        return this.f3278d - this.f3277c;
    }

    public int c() {
        switch(this.f3275a) {
            case 3: goto L16;
            default: goto L4;
        };
    L4:
        int r02 = this.f3278d;
        if (r02 == 0) goto L7;
        this.f3276b = r02;
        this.f3278d = 0;
    L8:
        int r03 = this.f3276b;
        if (r03 != 0) goto L11;
    L14:
        return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L11:
        if (r03 == this.f3277c) goto L14;
        return r03 >>> 3;
    L7:
        this.f3276b = ((AbstractC0919o) this.f3279e).x();
        goto L8
    L16:
        int r04 = this.f3278d;
        if (r04 == 0) goto L19;
        this.f3276b = r04;
        this.f3278d = 0;
    L20:
        int r05 = this.f3276b;
        if (r05 != 0) goto L23;
    L26:
        return com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
    L23:
        if (r05 == this.f3277c) goto L26;
        return r05 >>> 3;
    L19:
        this.f3276b = ((AbstractC0669j) this.f3279e).u();
        goto L20
    }

    public int d(int r32) {
        return ((T.D) this.f3279e).f6817l[this.f3277c + r32];
    }

    public Object e(int r32) {
        return ((T.D) this.f3279e).f6819n[this.f3278d + r32];
    }

    public void f(Object r32, androidx.datastore.preferences.protobuf.X r42, C0673n r52) {
        int r02 = this.f3277c;
        this.f3277c = ((this.f3276b >>> 3) << 3) | 4;
        r42.h(r32, this, r52);     // Catch: Throwable -> L9
        if (this.f3276b != this.f3277c) goto L8;
        this.f3277c = r02;
        return;
    L8:
        throw new C0684z("Failed to parse the message.");     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        this.f3277c = r02;
        throw th;
    }

    public void g(Object r32, InterfaceC0927s0 r42, C0930u r52) {
        int r02 = this.f3277c;
        this.f3277c = ((this.f3276b >>> 3) << 3) | 4;
        r42.i(r32, this, r52);     // Catch: Throwable -> L9
        if (this.f3276b != this.f3277c) goto L8;
        this.f3277c = r02;
        return;
    L8:
        throw com.google.protobuf.M.g();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        this.f3277c = r02;
        throw th;
    }

    public void h(Object r52, androidx.datastore.preferences.protobuf.X r6, C0673n r7) {
        AbstractC0669j r02 = (AbstractC0669j) this.f3279e;
        int r12 = r02.v();
        if (r02.f9256a >= 100) goto L7;
        int r13 = r02.e(r12);
        r02.f9256a++;
        r6.h(r52, this, r7);
        r02.a(0);
        r02.f9256a--;
        r02.d(r13);
        return;
    L7:
        throw new C0684z("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public void i(Object r52, InterfaceC0927s0 r6, C0930u r7) {
        AbstractC0919o r02 = (AbstractC0919o) this.f3279e;
        int r12 = r02.y();
        if (r02.f10852a >= r02.f10853b) goto L7;
        int r13 = r02.h(r12);
        r02.f10852a++;
        r6.i(r52, this, r7);
        r02.a(0);
        r02.f10852a--;
        r02.g(r13);
        return;
    L7:
        throw new com.google.protobuf.M("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
    }

    public void j(InterfaceC0681w r52) {
        int r02 = this.f3276b & 7;
        AbstractC0669j r12 = (AbstractC0669j) this.f3279e;
        if (r02 != 0) goto L5;
    L13:
        androidx.datastore.preferences.protobuf.V r22 = (androidx.datastore.preferences.protobuf.V) r52;
        r22.add(Boolean.valueOf(r12.f()));
        if (r12.c() == true) goto L15;
        int r03 = r12.u();
        if (r03 == this.f3276b) goto L13;
        this.f3278d = r03;
        return;
    L15:
        return;
    L5:
        if (r02 != 2) goto L12;
        int r04 = r12.v();
        int r23 = r12.b() + r04;
    L7:
        androidx.datastore.preferences.protobuf.V r32 = (androidx.datastore.preferences.protobuf.V) r52;
        r32.add(Boolean.valueOf(r12.f()));
        if (r12.b() < r23) goto L7;
        T(r23);
        return;
    L12:
        throw C0684z.b();
    }

    public void k(List r42) {
        boolean r02 = r42 instanceof AbstractC0899e;
        AbstractC0919o r22 = (AbstractC0919o) this.f3279e;
        if (r02 == false) goto L20;
        AbstractC0899e r03 = (AbstractC0899e) r42;
        int r43 = this.f3276b & 7;
        if (r43 == 0) goto L13;
        if (r43 != 2) goto L12;
        int r44 = r22.y();
        int r12 = r22.d() + r44;
    L8:
        r03.d(r22.i());
        if (r22.d() < r12) goto L8;
        T(r12);
        return;
    L12:
        throw com.google.protobuf.M.d();
    L13:
        r03.d(r22.i());
        if (r22.e() == true) goto L15;
        int r45 = r22.x();
        if (r45 == this.f3276b) goto L13;
        this.f3278d = r45;
        return;
    L15:
        return;
    L20:
        int r04 = this.f3276b & 7;
        if (r04 == 0) goto L30;
        if (r04 != 2) goto L29;
        int r05 = r22.y();
        int r13 = r22.d() + r05;
    L24:
        r42.add(Boolean.valueOf(r22.i()));
        if (r22.d() < r13) goto L24;
        T(r13);
        return;
    L29:
        throw com.google.protobuf.M.d();
    L30:
        r42.add(Boolean.valueOf(r22.i()));
        if (r22.e() == true) goto L32;
        int r06 = r22.x();
        if (r06 == this.f3276b) goto L30;
        this.f3278d = r06;
        return;
    }

    public C0666g l() {
        U(2);
        return ((AbstractC0669j) this.f3279e).g();
    }

    public AbstractC0911k m() {
        U(2);
        return ((AbstractC0919o) this.f3279e).j();
    }

    public void n(InterfaceC0681w r32) {
        if ((this.f3276b & 7) != 2) goto L12;
    L4:
        androidx.datastore.preferences.protobuf.V r12 = (androidx.datastore.preferences.protobuf.V) r32;
        r12.add(l());
        AbstractC0669j r02 = (AbstractC0669j) this.f3279e;
        if (r02.c() == true) goto L6;
        int r03 = r02.u();
        if (r03 == this.f3276b) goto L4;
        this.f3278d = r03;
        return;
    L6:
        return;
    L12:
        throw C0684z.b();
    }

    public void o(List r32) {
        if ((this.f3276b & 7) != 2) goto L12;
    L4:
        r32.add(m());
        AbstractC0919o r02 = (AbstractC0919o) this.f3279e;
        if (r02.e() == true) goto L6;
        int r03 = r02.x();
        if (r03 == this.f3276b) goto L4;
        this.f3278d = r03;
        return;
    L6:
        return;
    L12:
        throw com.google.protobuf.M.d();
    }

    public void p(InterfaceC0681w r6) {
        int r02 = this.f3276b & 7;
        AbstractC0669j r22 = (AbstractC0669j) this.f3279e;
        if (r02 != 1) goto L5;
    L16:
        androidx.datastore.preferences.protobuf.V r12 = (androidx.datastore.preferences.protobuf.V) r6;
        r12.add(Double.valueOf(r22.h()));
        if (r22.c() == true) goto L18;
        int r03 = r22.u();
        if (r03 == this.f3276b) goto L16;
        this.f3278d = r03;
        return;
    L18:
        return;
    L5:
        if (r02 != 2) goto L15;
        int r04 = r22.v();
        if ((r04 & 7) != 0) goto L13;
        int r13 = r22.b() + r04;
    L9:
        Double r05 = Double.valueOf(r22.h());
        ((androidx.datastore.preferences.protobuf.V) r6).add(r05);
        if (r22.b() < r13) goto L9;
        return;
    L13:
        throw new C0684z("Failed to parse the message.");
    L15:
        throw C0684z.b();
    }

    public void q(List r7) {
        boolean r02 = r7 instanceof AbstractC0926s;
        AbstractC0919o r32 = (AbstractC0919o) this.f3279e;
        if (r02 == false) goto L20;
        AbstractC0926s r03 = (AbstractC0926s) r7;
        int r72 = this.f3276b & 7;
        if (r72 == 1) goto L13;
        if (r72 != 2) goto L12;
        int r73 = r32.y();
        X(r73);
        int r12 = r32.d() + r73;
    L8:
        r03.d(r32.k());
        if (r32.d() < r12) goto L8;
        return;
    L12:
        throw com.google.protobuf.M.d();
    L13:
        r03.d(r32.k());
        if (r32.e() == true) goto L15;
        int r74 = r32.x();
        if (r74 == this.f3276b) goto L13;
        this.f3278d = r74;
        return;
    L15:
        return;
    L20:
        int r04 = this.f3276b & 7;
        if (r04 == 1) goto L29;
        if (r04 != 2) goto L28;
        int r05 = r32.y();
        X(r05);
        int r13 = r32.d() + r05;
    L24:
        r7.add(Double.valueOf(r32.k()));
        if (r32.d() < r13) goto L24;
        return;
    L28:
        throw com.google.protobuf.M.d();
    L29:
        r7.add(Double.valueOf(r32.k()));
        if (r32.e() == true) goto L31;
        int r06 = r32.x();
        if (r06 == this.f3276b) goto L29;
        this.f3278d = r06;
        return;
    }

    public void r(InterfaceC0681w r52) {
        int r02 = this.f3276b & 7;
        AbstractC0669j r12 = (AbstractC0669j) this.f3279e;
        if (r02 != 0) goto L5;
    L13:
        androidx.datastore.preferences.protobuf.V r22 = (androidx.datastore.preferences.protobuf.V) r52;
        r22.add(Integer.valueOf(r12.i()));
        if (r12.c() == true) goto L15;
        int r03 = r12.u();
        if (r03 == this.f3276b) goto L13;
        this.f3278d = r03;
        return;
    L15:
        return;
    L5:
        if (r02 != 2) goto L12;
        int r04 = r12.v();
        int r23 = r12.b() + r04;
    L7:
        androidx.datastore.preferences.protobuf.V r32 = (androidx.datastore.preferences.protobuf.V) r52;
        r32.add(Integer.valueOf(r12.i()));
        if (r12.b() < r23) goto L7;
        T(r23);
        return;
    L12:
        throw C0684z.b();
    }

    public void s(List r42) {
        boolean r02 = r42 instanceof com.google.protobuf.G;
        AbstractC0919o r22 = (AbstractC0919o) this.f3279e;
        if (r02 == false) goto L20;
        com.google.protobuf.G r03 = (com.google.protobuf.G) r42;
        int r43 = this.f3276b & 7;
        if (r43 == 0) goto L13;
        if (r43 != 2) goto L12;
        int r44 = r22.y();
        int r12 = r22.d() + r44;
    L8:
        r03.d(r22.l());
        if (r22.d() < r12) goto L8;
        T(r12);
        return;
    L12:
        throw com.google.protobuf.M.d();
    L13:
        r03.d(r22.l());
        if (r22.e() == true) goto L15;
        int r45 = r22.x();
        if (r45 == this.f3276b) goto L13;
        this.f3278d = r45;
        return;
    L15:
        return;
    L20:
        int r04 = this.f3276b & 7;
        if (r04 == 0) goto L30;
        if (r04 != 2) goto L29;
        int r05 = r22.y();
        int r13 = r22.d() + r05;
    L24:
        r42.add(Integer.valueOf(r22.l()));
        if (r22.d() < r13) goto L24;
        T(r13);
        return;
    L29:
        throw com.google.protobuf.M.d();
    L30:
        r42.add(Integer.valueOf(r22.l()));
        if (r22.e() == true) goto L32;
        int r06 = r22.x();
        if (r06 == this.f3276b) goto L30;
        this.f3278d = r06;
        return;
    }

    public Object t(s0 r6, Class r7, C0673n r8) {
        int r62 = r6.ordinal();
        AbstractC0669j r42 = (AbstractC0669j) this.f3279e;
        switch(r62) {
            case 0: goto L38;
            case 1: goto L36;
            case 2: goto L34;
            case 3: goto L32;
            case 4: goto L30;
            case 5: goto L28;
            case 6: goto L26;
            case 7: goto L24;
            case 8: goto L22;
            case 9: goto L5;
            case 10: goto L20;
            case 11: goto L19;
            case 12: goto L16;
            case 13: goto L14;
            case 14: goto L12;
            case 15: goto L10;
            case 16: goto L8;
            case 17: goto L6;
            default: goto L5;
        };
    L6:
        U(0);
        return Long.valueOf(r42.r());
    L8:
        U(0);
        return Integer.valueOf(r42.q());
    L10:
        U(1);
        return Long.valueOf(r42.p());
    L12:
        U(5);
        return Integer.valueOf(r42.o());
    L14:
        U(0);
        return Integer.valueOf(r42.i());
    L16:
        U(0);
        return Integer.valueOf(r42.v());
    L20:
        U(2);
        androidx.datastore.preferences.protobuf.X r63 = androidx.datastore.preferences.protobuf.U.f9195c.a(r7);
        AbstractC0680v r72 = r63.d();
        h(r72, r63, r8);
        r63.b(r72);
        return r72;
    L22:
        U(2);
        return r42.t();
    L24:
        U(0);
        return Boolean.valueOf(r42.f());
    L26:
        U(5);
        return Integer.valueOf(r42.j());
    L28:
        U(1);
        return Long.valueOf(r42.k());
    L30:
        U(0);
        return Integer.valueOf(r42.m());
    L32:
        U(0);
        return Long.valueOf(r42.w());
    L34:
        U(0);
        return Long.valueOf(r42.n());
    L36:
        U(5);
        return Float.valueOf(r42.l());
    L38:
        U(1);
        return Double.valueOf(r42.h());
    L5:
        throw new IllegalArgumentException("unsupported field type.");
    L19:
        return l();
    }

    public String toString() {
        switch(this.f3275a) {
            case 0: goto L8;
            case 1: goto L6;
            default: goto L5;
        };
    L6:
        return "";
    L8:
        StringBuilder r02 = new StringBuilder("SelectionInfo(id=1, range=(");
        int r12 = this.f3276b;
        r02.append(r12);
        r02.append('-');
        M0.G r32 = (M0.G) this.f3279e;
        r02.append(v0.c.T(r32, r12));
        r02.append(',');
        int r13 = this.f3277c;
        r02.append(r13);
        r02.append('-');
        r02.append(v0.c.T(r32, r13));
        r02.append("), prevOffset=");
        return S0.r.t(r02, this.f3278d, ')');
    L5:
        return super.toString();
    }

    public Object u(T0 r6, Class r7, C0930u r8) {
        int r62 = r6.ordinal();
        AbstractC0919o r42 = (AbstractC0919o) this.f3279e;
        switch(r62) {
            case 0: goto L38;
            case 1: goto L36;
            case 2: goto L34;
            case 3: goto L32;
            case 4: goto L30;
            case 5: goto L28;
            case 6: goto L26;
            case 7: goto L24;
            case 8: goto L22;
            case 9: goto L5;
            case 10: goto L20;
            case 11: goto L19;
            case 12: goto L16;
            case 13: goto L14;
            case 14: goto L12;
            case 15: goto L10;
            case 16: goto L8;
            case 17: goto L6;
            default: goto L5;
        };
    L6:
        U(0);
        return Long.valueOf(r42.u());
    L8:
        U(0);
        return Integer.valueOf(r42.t());
    L10:
        U(1);
        return Long.valueOf(r42.s());
    L12:
        U(5);
        return Integer.valueOf(r42.r());
    L14:
        U(0);
        return Integer.valueOf(r42.l());
    L16:
        U(0);
        return Integer.valueOf(r42.y());
    L20:
        U(2);
        InterfaceC0927s0 r63 = C0916m0.f10840c.a(r7);
        com.google.protobuf.D r72 = r63.d();
        i(r72, r63, r8);
        r63.b(r72);
        return r72;
    L22:
        U(2);
        return r42.w();
    L24:
        U(0);
        return Boolean.valueOf(r42.i());
    L26:
        U(5);
        return Integer.valueOf(r42.m());
    L28:
        U(1);
        return Long.valueOf(r42.n());
    L30:
        U(0);
        return Integer.valueOf(r42.p());
    L32:
        U(0);
        return Long.valueOf(r42.z());
    L34:
        U(0);
        return Long.valueOf(r42.q());
    L36:
        U(5);
        return Float.valueOf(r42.o());
    L38:
        U(1);
        return Double.valueOf(r42.k());
    L5:
        throw new IllegalArgumentException("unsupported field type.");
    L19:
        return m();
    }

    public void v(InterfaceC0681w r52) {
        int r02 = this.f3276b & 7;
        AbstractC0669j r22 = (AbstractC0669j) this.f3279e;
        if (r02 != 2) goto L5;
        int r03 = r22.v();
        if ((r03 & 3) != 0) goto L22;
        int r12 = r22.b() + r03;
    L18:
        androidx.datastore.preferences.protobuf.V r32 = (androidx.datastore.preferences.protobuf.V) r52;
        r32.add(Integer.valueOf(r22.j()));
        if (r22.b() < r12) goto L18;
        return;
    L22:
        throw new C0684z("Failed to parse the message.");
    L5:
        if (r02 != 5) goto L14;
    L6:
        androidx.datastore.preferences.protobuf.V r13 = (androidx.datastore.preferences.protobuf.V) r52;
        r13.add(Integer.valueOf(r22.j()));
        if (r22.c() == true) goto L8;
        int r04 = r22.u();
        if (r04 == this.f3276b) goto L6;
        this.f3278d = r04;
        return;
    L8:
        return;
    L14:
        throw C0684z.b();
    }

    public void w(List r6) {
        boolean r02 = r6 instanceof com.google.protobuf.G;
        AbstractC0919o r32 = (AbstractC0919o) this.f3279e;
        if (r02 == false) goto L20;
        com.google.protobuf.G r03 = (com.google.protobuf.G) r6;
        int r62 = this.f3276b & 7;
        if (r62 == 2) goto L16;
        if (r62 != 5) goto L15;
    L7:
        r03.d(r32.m());
        if (r32.e() == true) goto L9;
        int r63 = r32.x();
        if (r63 == this.f3276b) goto L7;
        this.f3278d = r63;
        return;
    L9:
        return;
    L15:
        throw com.google.protobuf.M.d();
    L16:
        int r64 = r32.y();
        W(r64);
        int r42 = r32.d() + r64;
    L17:
        r03.d(r32.m());
        if (r32.d() < r42) goto L17;
        return;
    L20:
        int r04 = this.f3276b & 7;
        if (r04 == 2) goto L32;
        if (r04 != 5) goto L31;
    L23:
        r6.add(Integer.valueOf(r32.m()));
        if (r32.e() == true) goto L25;
        int r05 = r32.x();
        if (r05 == this.f3276b) goto L23;
        this.f3278d = r05;
        return;
    L25:
        return;
    L31:
        throw com.google.protobuf.M.d();
    L32:
        int r06 = r32.y();
        W(r06);
        int r12 = r32.d() + r06;
    L33:
        r6.add(Integer.valueOf(r32.m()));
        if (r32.d() < r12) goto L33;
    }

    public void x(InterfaceC0681w r6) {
        int r02 = this.f3276b & 7;
        AbstractC0669j r22 = (AbstractC0669j) this.f3279e;
        if (r02 != 1) goto L5;
    L16:
        androidx.datastore.preferences.protobuf.V r12 = (androidx.datastore.preferences.protobuf.V) r6;
        r12.add(Long.valueOf(r22.k()));
        if (r22.c() == true) goto L18;
        int r03 = r22.u();
        if (r03 == this.f3276b) goto L16;
        this.f3278d = r03;
        return;
    L18:
        return;
    L5:
        if (r02 != 2) goto L15;
        int r04 = r22.v();
        if ((r04 & 7) != 0) goto L13;
        int r13 = r22.b() + r04;
    L9:
        Long r05 = Long.valueOf(r22.k());
        ((androidx.datastore.preferences.protobuf.V) r6).add(r05);
        if (r22.b() < r13) goto L9;
        return;
    L13:
        throw new C0684z("Failed to parse the message.");
    L15:
        throw C0684z.b();
    }

    public void y(List r7) {
        boolean r02 = r7 instanceof com.google.protobuf.V;
        AbstractC0919o r32 = (AbstractC0919o) this.f3279e;
        if (r02 == false) goto L20;
        com.google.protobuf.V r03 = (com.google.protobuf.V) r7;
        int r72 = this.f3276b & 7;
        if (r72 == 1) goto L13;
        if (r72 != 2) goto L12;
        int r73 = r32.y();
        X(r73);
        int r12 = r32.d() + r73;
    L8:
        r03.d(r32.n());
        if (r32.d() < r12) goto L8;
        return;
    L12:
        throw com.google.protobuf.M.d();
    L13:
        r03.d(r32.n());
        if (r32.e() == true) goto L15;
        int r74 = r32.x();
        if (r74 == this.f3276b) goto L13;
        this.f3278d = r74;
        return;
    L15:
        return;
    L20:
        int r04 = this.f3276b & 7;
        if (r04 == 1) goto L29;
        if (r04 != 2) goto L28;
        int r05 = r32.y();
        X(r05);
        int r13 = r32.d() + r05;
    L24:
        r7.add(Long.valueOf(r32.n()));
        if (r32.d() < r13) goto L24;
        return;
    L28:
        throw com.google.protobuf.M.d();
    L29:
        r7.add(Long.valueOf(r32.n()));
        if (r32.e() == true) goto L31;
        int r06 = r32.x();
        if (r06 == this.f3276b) goto L29;
        this.f3278d = r06;
        return;
    }

    public void z(InterfaceC0681w r52) {
        int r02 = this.f3276b & 7;
        AbstractC0669j r22 = (AbstractC0669j) this.f3279e;
        if (r02 != 2) goto L5;
        int r03 = r22.v();
        if ((r03 & 3) != 0) goto L22;
        int r12 = r22.b() + r03;
    L18:
        androidx.datastore.preferences.protobuf.V r32 = (androidx.datastore.preferences.protobuf.V) r52;
        r32.add(Float.valueOf(r22.l()));
        if (r22.b() < r12) goto L18;
        return;
    L22:
        throw new C0684z("Failed to parse the message.");
    L5:
        if (r02 != 5) goto L14;
    L6:
        androidx.datastore.preferences.protobuf.V r13 = (androidx.datastore.preferences.protobuf.V) r52;
        r13.add(Float.valueOf(r22.l()));
        if (r22.c() == true) goto L8;
        int r04 = r22.u();
        if (r04 == this.f3276b) goto L6;
        this.f3278d = r04;
        return;
    L8:
        return;
    L14:
        throw C0684z.b();
    }

    public C0272m(AbstractC0669j r22) {
        this.f3275a = 3;
        this.f3278d = 0;
        Charset r02 = AbstractC0682x.f9305a;
        this.f3279e = r22;
        r22.f9257b = this;
    }

    public C0272m(AbstractC0919o r22) {
        this.f3275a = 4;
        this.f3278d = 0;
        com.google.protobuf.K.a(r22, "input");
        this.f3279e = r22;
        r22.f10854c = this;
    }

    public C0272m(T.D r22) {
        this.f3275a = 2;
        this.f3279e = r22;
    }

    public C0272m(int r22, int r32, int r42, M0.G r52) {
        this.f3275a = 0;
        this.f3276b = r22;
        this.f3277c = r32;
        this.f3278d = r42;
        this.f3279e = r52;
    }
}
