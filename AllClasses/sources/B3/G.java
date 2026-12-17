package B3;

import M0.AbstractC0328g;
import M0.C0325d;
import M0.C0327f;
import android.text.Layout;
import android.text.TextUtils;
import android.util.Base64;
import com.google.firebase.auth.FirebaseAuthRegistrar;
import g2.InterfaceC1128b;
import i2.C1198a;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import k2.InterfaceC1257c;
import n5.InterfaceC1406a;
import o5.EnumC1506f;
import p5.AbstractC1546l;
import p5.C1553s;
import s3.InterfaceC1682a;
import y3.C1975n;

/* loaded from: classes.dex */
public final class G implements M0.r, InterfaceC1128b, k3.d, k3.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f536a;

    /* renamed from: b, reason: collision with root package name */
    public Object f537b;

    /* renamed from: c, reason: collision with root package name */
    public Object f538c;

    /* renamed from: d, reason: collision with root package name */
    public Object f539d;

    /* renamed from: e, reason: collision with root package name */
    public Object f540e;

    /* renamed from: f, reason: collision with root package name */
    public Object f541f;

    public /* synthetic */ G(int r12) {
        this.f536a = r12;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, o5.e] */
    @Override // M0.r
    public float a() {
        return ((Number) this.f539d.getValue()).floatValue();
    }

    @Override // k3.c
    public Object b(Class r42) {
        if (((Set) this.f537b).contains(k3.r.a(r42)) == false) goto L10;
        Object r02 = ((k3.c) this.f541f).b(r42);
        if (r42.equals(InterfaceC1682a.class) == true) goto L7;
        return r02;
    L7:
        InterfaceC1682a r03 = (InterfaceC1682a) r02;
        return new k3.s();
    L10:
        throw new I0.f("Attempting to request an undeclared dependency " + r42 + ".");
    }

    @Override // M0.r
    public boolean c() {
        ArrayList r02 = (ArrayList) this.f541f;
        int r12 = r02.size();
        int r32 = 0;
    L3:
        if (r32 >= r12) goto L11;
        if (((M0.q) r02.get(r32)).f3776a.c() == true) goto L6;
        r32 = r32 + 1;
        goto L3
    L6:
        return true;
    L11:
        return false;
    }

    @Override // k3.c
    public E3.b d(k3.r r42) {
        if (((Set) this.f538c).contains(r42) == false) goto L7;
        return ((k3.c) this.f541f).d(r42);
    L7:
        throw new I0.f("Attempting to request an undeclared dependency Provider<" + r42 + ">.");
    }

    @Override // k3.d
    public Object e(G r8) {
        k3.r r42 = (k3.r) this.f540e;
        k3.r r52 = (k3.r) this.f541f;
        return FirebaseAuthRegistrar.lambda$getComponents$0((k3.r) this.f537b, (k3.r) this.f538c, (k3.r) this.f539d, r42, r52, r8);
    }

    @Override // k3.c
    public k3.p f(k3.r r42) {
        if (((Set) this.f539d).contains(r42) == false) goto L7;
        return ((k3.c) this.f541f).f(r42);
    L7:
        throw new I0.f("Attempting to request an undeclared dependency Deferred<" + r42 + ">.");
    }

    @Override // k3.c
    public Object g(k3.r r42) {
        if (((Set) this.f537b).contains(r42) == false) goto L7;
        return ((k3.c) this.f541f).g(r42);
    L7:
        throw new I0.f("Attempting to request an undeclared dependency " + r42 + ".");
    }

    @Override // n5.InterfaceC1406a
    public Object get() {
        return new C1198a((Executor) ((InterfaceC1406a) this.f537b).get(), (f2.f) ((InterfaceC1406a) this.f538c).get(), (j2.d) ((B.O) this.f539d).get(), (InterfaceC1257c) ((InterfaceC1406a) this.f540e).get(), (l2.c) ((InterfaceC1406a) this.f541f).get());
    }

    @Override // k3.c
    public E3.b h(Class r12) {
        return d(k3.r.a(r12));
    }

    @Override // k3.c
    public k3.p i(Class r12) {
        return f(k3.r.a(r12));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, o5.e] */
    @Override // M0.r
    public float j() {
        return ((Number) this.f540e.getValue()).floatValue();
    }

    @Override // k3.c
    public Set k(k3.r r42) {
        if (((Set) this.f540e).contains(r42) == false) goto L7;
        return ((k3.c) this.f541f).k(r42);
    L7:
        throw new I0.f("Attempting to request an undeclared dependency Set<" + r42 + ">.");
    }

    public Bidi l(int r15) {
        boolean[] r02 = (boolean[]) this.f540e;
        boolean r12 = r02[r15];
        ArrayList r22 = (ArrayList) this.f539d;
        if (r12 == true) goto L5;
        ArrayList r13 = (ArrayList) this.f538c;
        if (r15 != 0) goto L9;
        int r42 = 0;
    L10:
        int r14 = ((Number) r13.get(r15)).intValue();
        int r10 = r14 - r42;
        char[] r52 = (char[]) this.f541f;
        if (r52 != null) goto L13;
    L16:
        r52 = new char[r10];
    L15:
        char[] r122 = r52;
        Layout r53 = (Layout) this.f537b;
        TextUtils.getChars(r53.getText(), r42, r14, r122, 0);
        if (Bidi.requiresBidi(r122, 0, r10) == true) goto L20;
    L25:
        Bidi r16 = null;
    L26:
        r22.set(r15, r16);
        r02[r15] = true;
        if (r16 == null) goto L32;
        char[] r152 = (char[]) this.f541f;
        if (r122 != r152) goto L31;
        r122 = null;
        goto L32
    L31:
        r122 = r152;
    L32:
        this.f541f = r122;
        return r16;
    L20:
        if (r53.getParagraphDirection(r53.getLineForOffset(p(r15))) != (-1)) goto L22;
        int r11 = 1;
    L23:
        r16 = new Bidi(r122, 0, null, 0, r10, r11);
        if (r16.getRunCount() != 1) goto L26;
    L22:
        r11 = 0;
        goto L23
    L13:
        if (r52.length >= r10) goto L15;
    L9:
        r42 = ((Number) r13.get(r15 - 1)).intValue();
        goto L10
    L5:
        return (Bidi) r22.get(r15);
    }

    public float m(int r32, boolean r42) {
        Layout r02 = (Layout) this.f537b;
        int r12 = r02.getLineEnd(r02.getLineForOffset(r32));
        if (r32 <= r12) goto L5;
        r32 = r12;
    L5:
        if (r42 == false) goto L8;
        return r02.getPrimaryHorizontal(r32);
    L8:
        return r02.getSecondaryHorizontal(r32);
    }

    public float n(int r18, boolean r19, boolean r20) {
        int r12 = r18;
        if (r20 == false) goto L5;
        Layout r32 = (Layout) this.f537b;
        int r42 = N0.t.c(r32, r12, r20);
        int r52 = r32.getLineStart(r42);
        int r6 = r32.getLineEnd(r42);
        if (r12 == r52) goto L11;
        if (r12 == r6) goto L11;
        return m(r18, r19);
    L11:
        if (r12 == 0) goto L117;
        if (r12 == r32.getText().length()) goto L117;
        int r22 = o(r12, r20);
        if (r32.getParagraphDirection(r32.getLineForOffset(p(r22))) != (-1)) goto L18;
        boolean r7 = true;
    L19:
        int r62 = q(r6, r52);
        int r11 = p(r22);
        int r122 = r52 - r11;
        int r112 = r62 - r11;
        Bidi r23 = l(r22);
        if (r23 == null) goto L22;
        Bidi r24 = r23.createLineBidi(r122, r112);
    L23:
        if (r24 == null) goto L101;
        if (r24.getRunCount() == 1) goto L101;
        int r113 = r24.getRunCount();
        N0.m[] r123 = new N0.m[r113];
        int r13 = 0;
    L28:
        if (r13 >= r113) goto L34;
        int r15 = r24.getRunStart(r13) + r52;
        int r9 = r24.getRunLimit(r13) + r52;
        if ((r24.getRunLevel(r13) % 2) != 1) goto L32;
        boolean r8 = true;
    L33:
        r123[r13] = new N0.m(r15, r9, r8);
        r13 = r13 + 1;
        goto L28
    L32:
        r8 = false;
        goto L33
    L34:
        int r82 = r24.getRunCount();
        byte[] r92 = new byte[r82];
        int r132 = 0;
    L35:
        if (r132 >= r82) goto L37;
        r92[r132] = (byte) r24.getRunLevel(r132);
        r132 = r132 + 1;
        goto L35
    L37:
        Bidi.reorderVisually(r92, 0, r123, 0, r113);
        if (r12 != r52) goto L69;
        int r25 = 0;
    L40:
        if (r25 >= r113) goto L45;
        if (r123[r25].f4081a == r12) goto L43;
        r25 = r25 + 1;
        goto L40
    L43:
        int r93 = r25;
    L46:
        N0.m r14 = r123[r93];
        if (r19 == false) goto L49;
    L52:
        if (r7 == true) goto L54;
        boolean r83 = true;
    L55:
        if (r93 != 0) goto L60;
        if (r83 == false) goto L60;
        return r32.getLineLeft(r42);
    L60:
        if (r93 != (r113 - 1)) goto L64;
        if (r83 == true) goto L64;
        return r32.getLineRight(r42);
    L64:
        if (r83 == false) goto L68;
        return r32.getPrimaryHorizontal(r123[r93 - 1].f4081a);
    L68:
        return r32.getPrimaryHorizontal(r123[r93 + 1].f4081a);
    L54:
        r83 = false;
        goto L55
    L49:
        if (r7 == r14.f4083c) goto L52;
        r83 = r7;
        goto L55
    L45:
        r93 = -1;
        goto L46
    L69:
        if (r12 <= r62) goto L71;
        r12 = q(r12, r52);
    L71:
        int r26 = 0;
    L72:
        if (r26 >= r113) goto L77;
        if (r123[r26].f4082b == r12) goto L75;
        r26 = r26 + 1;
        goto L72
    L75:
        int r94 = r26;
    L78:
        N0.m r16 = r123[r94];
        if (r19 == false) goto L81;
    L86:
        boolean r84 = r7;
    L87:
        if (r94 != 0) goto L92;
        if (r84 == false) goto L92;
        return r32.getLineLeft(r42);
    L92:
        if (r94 != (r113 - 1)) goto L96;
        if (r84 == true) goto L96;
        return r32.getLineRight(r42);
    L96:
        if (r84 == false) goto L100;
        return r32.getPrimaryHorizontal(r123[r94 - 1].f4082b);
    L100:
        return r32.getPrimaryHorizontal(r123[r94 + 1].f4082b);
    L81:
        if (r7 == r16.f4083c) goto L86;
        if (r7 == true) goto L85;
        r84 = true;
        goto L87
    L85:
        r84 = false;
        goto L87
    L77:
        r94 = -1;
    L101:
        boolean r27 = r32.isRtlCharAt(r52);
        if (r19 == true) goto L104;
        if (r7 == r27) goto L104;
    L107:
        if (r12 != r52) goto L109;
        boolean r85 = r7;
    L112:
        if (r85 == false) goto L115;
        return r32.getLineLeft(r42);
    L115:
        return r32.getLineRight(r42);
    L109:
        if (r7 == true) goto L111;
        r85 = true;
        goto L112
    L111:
        r85 = false;
    L104:
        if (r7 == true) goto L106;
        r7 = true;
        goto L107
    L106:
        r7 = false;
        goto L107
    L22:
        r24 = null;
        goto L23
    L18:
        r7 = false;
    L117:
        return m(r18, r19);
    L5:
        return m(r18, r19);
    }

    public int o(int r32, boolean r42) {
        ArrayList r02 = (ArrayList) this.f538c;
        int r12 = AbstractC1546l.c0(r02, Integer.valueOf(r32));
        if (r12 >= 0) goto L5;
        int r13 = -(r12 + 1);
    L6:
        if (r42 == false) goto L11;
        if (r13 <= 0) goto L11;
        int r43 = r13 - 1;
        if (r32 != ((Number) r02.get(r43)).intValue()) goto L11;
        return r43;
    L11:
        return r13;
    L5:
        r13 = r12 + 1;
        goto L6
    }

    public int p(int r22) {
        if (r22 != 0) goto L5;
        return 0;
    L5:
        return ((Number) ((ArrayList) this.f538c).get(r22 - 1)).intValue();
    }

    public int q(int r32, int r42) {
    L2:
        if (r32 <= r42) goto L20;
        char r02 = ((Layout) this.f537b).getText().charAt(r32 - 1);
        if (r02 == ' ') goto L19;
        if (r02 == '\n') goto L19;
        if (r02 == 5760) goto L19;
        if (kotlin.jvm.internal.l.h(r02, 8192) < 0) goto L16;
        if (kotlin.jvm.internal.l.h(r02, 8202) > 0) goto L16;
        if (r02 != 8199) goto L19;
    L16:
        if (r02 == 8287) goto L19;
        if (r02 != 12288) goto L20;
    L19:
        r32 = r32 - 1;
    L20:
        return r32;
    }

    public Set r(Class r12) {
        return k(k3.r.a(r12));
    }

    public String toString() {
        switch(this.f536a) {
            case 1: goto L17;
            case 7: goto L6;
            default: goto L5;
        };
    L6:
        StringBuilder r02 = new StringBuilder();
        r02.append("FontRequest {mProviderAuthority: " + ((String) this.f537b) + ", mProviderPackage: " + ((String) this.f538c) + ", mQuery: " + ((String) this.f539d) + ", mCertificates:");
        int r22 = 0;
    L7:
        List r32 = (List) this.f540e;
        if (r22 >= r32.size()) goto L14;
        r02.append(" [");
        List r33 = (List) r32.get(r22);
        int r42 = 0;
    L11:
        if (r42 >= r33.size()) goto L13;
        r02.append(" \"");
        r02.append(Base64.encodeToString((byte[]) r33.get(r42), 0));
        r02.append("\"");
        r42 = r42 + 1;
        goto L11
    L13:
        r02.append(" ]");
        r22 = r22 + 1;
        goto L7
    L14:
        r02.append("}mCertificatesArray: 0");
        return r02.toString();
    L5:
        return super.toString();
    L17:
        return "RemoteEvent{snapshotVersion=" + ((C1975n) this.f537b) + ", targetChanges=" + ((Map) this.f538c) + ", targetMismatches=" + ((Map) this.f539d) + ", documentUpdates=" + ((Map) this.f540e) + ", resolvedLimboDocuments=" + ((Set) this.f541f) + '}';
    }

    public /* synthetic */ G(Object r12, Object r22, Object r32, Object r42, Object r52, int r6) {
        this.f536a = r6;
        this.f537b = r12;
        this.f538c = r22;
        this.f539d = r32;
        this.f540e = r42;
        this.f541f = r52;
    }

    public G(Layout r6) {
        this.f536a = 3;
        this.f537b = r6;
        ArrayList r62 = new ArrayList();
        int r02 = 0;
        int r12 = 0;
    L3:
        int r13 = K5.f.r0(((Layout) this.f537b).getText(), '\n', r12, 4);
        if (r13 >= 0) goto L6;
        r12 = ((Layout) this.f537b).getText().length();
    L7:
        r62.add(Integer.valueOf(r12));
        if (r12 < ((Layout) this.f537b).getText().length()) goto L3;
        this.f538c = r62;
        int r63 = r62.size();
        ArrayList r14 = new ArrayList(r63);
    L10:
        if (r02 >= r63) goto L12;
        r14.add(null);
        r02 = r02 + 1;
        goto L10
    L12:
        this.f539d = r14;
        this.f540e = new boolean[((ArrayList) this.f538c).size()];
        ((ArrayList) this.f538c).size();
        return;
    L6:
        r12 = r13 + 1;
        goto L7
    }

    public G(k3.b r12, k3.c r13) {
        this.f536a = 6;
        HashSet r02 = new HashSet();
        HashSet r14 = new HashSet();
        HashSet r22 = new HashSet();
        HashSet r32 = new HashSet();
        HashSet r42 = new HashSet();
        Iterator r52 = r12.f12923c.iterator();
    L4:
        if (r52.hasNext() == false) goto L20;
        k3.i r6 = (k3.i) r52.next();
        int r7 = r6.f12943c;
        if (r7 != 0) goto L8;
        boolean r8 = true;
    L9:
        int r10 = r6.f12942b;
        k3.r r62 = r6.f12941a;
        if (r8 == true) goto L11;
        if (r7 == 2) goto L15;
        if (r10 == 2) goto L17;
        r14.add(r62);
        goto L4
    L17:
        r42.add(r62);
        goto L4
    L15:
        r22.add(r62);
        goto L4
    L11:
        if (r10 == 2) goto L12;
        r02.add(r62);
        goto L4
    L12:
        r32.add(r62);
        goto L4
    L8:
        r8 = false;
        goto L9
    L20:
        if (r12.g.isEmpty() == true) goto L22;
        r02.add(k3.r.a(InterfaceC1682a.class));
    L22:
        this.f537b = Collections.unmodifiableSet(r02);
        this.f538c = Collections.unmodifiableSet(r14);
        this.f539d = Collections.unmodifiableSet(r22);
        this.f540e = Collections.unmodifiableSet(r32);
        Collections.unmodifiableSet(r42);
        this.f541f = r13;
    }

    public G(C0327f r38, M0.J r39, List r40, Y0.b r41, R0.d r42) {
        C0327f r12 = r38;
        this.f536a = 2;
        this.f537b = r12;
        this.f538c = r40;
        EnumC1506f[] r52 = EnumC1506f.f14125a;
        this.f539d = I2.b.K(new M0.o(this, 1));
        this.f540e = I2.b.K(new M0.o(this, 0));
        C0327f r53 = AbstractC0328g.f3743a;
        int r54 = r12.f3739a.length();
        List r6 = r12.f3741c;
        if (r6 != null) goto L5;
        r6 = C1553s.f14914a;
    L5:
        ArrayList r7 = new ArrayList();
        int r8 = r6.size();
        int r9 = 0;
        int r10 = 0;
    L6:
        M0.s r11 = r39.f3717b;
        if (r9 >= r8) goto L12;
        C0325d r122 = (C0325d) r6.get(r9);
        M0.s r13 = (M0.s) r122.f3735a;
        int r14 = r122.f3736b;
        if (r14 == r10) goto L11;
        r7.add(new C0325d(r11, r10, r14));
    L11:
        M0.s r112 = r11.a(r13);
        int r123 = r122.f3737c;
        r7.add(new C0325d(r112, r14, r123));
        r9 = r9 + 1;
        r10 = r123;
        goto L6
    L12:
        if (r10 == r54) goto L15;
        r7.add(new C0325d(r11, r10, r54));
    L15:
        if (r7.isEmpty() == false) goto L17;
        r7.add(new C0325d(r11, 0, 0));
    L17:
        ArrayList r55 = new ArrayList(r7.size());
        int r62 = r7.size();
        int r82 = 0;
    L18:
        if (r82 >= r62) goto L44;
        C0325d r92 = (C0325d) r7.get(r82);
        int r102 = r92.f3736b;
        int r132 = r92.f3737c;
        if (r102 == r132) goto L22;
        String r142 = r12.f3739a.substring(r102, r132);
        kotlin.jvm.internal.l.f(r142, "this as java.lang.String…ing(startIndex, endIndex)");
    L23:
        C0327f r124 = new C0327f(r142, AbstractC0328g.b(r12, r102, r132), null, null);
        M0.s r103 = (M0.s) r92.f3735a;
        if (X0.k.a(r103.f3780b, Integer.MIN_VALUE) == true) goto L26;
        ArrayList r35 = r55;
        int r402 = r62;
        ArrayList r33 = r7;
        int r34 = r82;
        int r36 = r132;
        String r16 = r142;
    L27:
        M0.J r32 = new M0.J(r39.f3716a, r11.a(r103));
        List r18 = r124.a();
        List r43 = (List) this.f538c;
        ArrayList r56 = new ArrayList(r43.size());
        int r63 = r43.size();
        int r72 = 0;
    L28:
        int r83 = r92.f3736b;
        if (r72 >= r63) goto L34;
        Object r104 = r43.get(r72);
        C0325d r125 = (C0325d) r104;
        int r143 = r36;
        if (AbstractC0328g.c(r83, r143, r125.f3736b, r125.f3737c) == false) goto L33;
        r56.add(r104);
    L33:
        r72 = r72 + 1;
        r36 = r143;
        goto L28
    L34:
        int r144 = r36;
        ArrayList r44 = new ArrayList(r56.size());
        int r64 = r56.size();
        int r73 = 0;
    L35:
        if (r73 >= r64) goto L43;
        C0325d r93 = (C0325d) r56.get(r73);
        int r105 = r93.f3736b;
        if (r83 > r105) goto L42;
        int r126 = r93.f3737c;
        if (r126 > r144) goto L42;
        r44.add(new C0325d(r93.f3735a, r105 - r83, r126 - r83));
        r73 = r73 + 1;
    L42:
        throw new IllegalArgumentException("placeholder can not overlap with paragraph.");
    L43:
        M0.q r15 = new M0.q(new U0.d(r16, r32, r18, r44, r42, r41), r83, r144);
        ArrayList r37 = r35;
        r37.add(r15);
        r82 = r34 + 1;
        r62 = r402;
        r55 = r37;
        r7 = r33;
        r12 = r38;
        goto L18
    L26:
        r402 = r62;
        r33 = r7;
        r34 = r82;
        r35 = r55;
        r16 = r142;
        r36 = r132;
        r103 = new M0.s(r103.f3779a, r11.f3780b, r103.f3781c, r103.f3782d, r103.f3783e, r103.f3784f, r103.g, r103.f3785h, r103.f3786i);
        goto L27
    L22:
        r142 = "";
        goto L23
    L44:
        this.f541f = r55;
    }

    public G(String r22, String r32, String r42, List r52) {
        this.f536a = 7;
        r22.getClass();
        this.f537b = r22;
        r32.getClass();
        this.f538c = r32;
        this.f539d = r42;
        r52.getClass();
        this.f540e = r52;
        this.f541f = r22 + "-" + r32 + "-" + r42;
    }
}
