package E2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import android.util.SparseArray;
import com.google.android.gms.common.internal.I;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import v.AbstractC1812s;

/* loaded from: classes.dex */
public final class d extends c {
    public static final Parcelable.Creator<d> CREATOR = null;

    /* renamed from: a, reason: collision with root package name */
    public final int f2178a;

    /* renamed from: b, reason: collision with root package name */
    public final Parcel f2179b;

    /* renamed from: c, reason: collision with root package name */
    public final int f2180c;

    /* renamed from: d, reason: collision with root package name */
    public final h f2181d;

    /* renamed from: e, reason: collision with root package name */
    public final String f2182e;

    /* renamed from: f, reason: collision with root package name */
    public int f2183f;

    /* renamed from: l, reason: collision with root package name */
    public int f2184l;

    static {
        CREATOR = new B2.d(11);
    }

    public d(int r12, Parcel r22, h r32) {
        this.f2178a = r12;
        I.g(r22);
        this.f2179b = r22;
        this.f2180c = 2;
        this.f2181d = r32;
        if (r32 != null) goto L6;
        String r23 = null;
    L5:
        this.f2182e = r23;
        this.f2183f = 2;
        return;
    L6:
        r23 = r32.f2193c;
        goto L5
    }

    public static void e(StringBuilder r16, Map r17, Parcel r18) {
        SparseArray r22 = new SparseArray();
        Iterator r32 = r17.entrySet().iterator();
    L4:
        if (r32.hasNext() == false) goto L6;
        Map.Entry r42 = (Map.Entry) r32.next();
        r22.put(((a) r42.getValue()).f2173l, r42);
        goto L4
    L6:
        r16.append('{');
        int r33 = u4.c.A(r18);
        boolean r52 = false;
    L8:
        if (r18.dataPosition() >= r33) goto L174;
        int r6 = r18.readInt();
        Map.Entry r7 = (Map.Entry) r22.get((char) r6);
        if (r7 == null) goto L8;
        if (r52 == false) goto L14;
        r16.append(",");
    L14:
        String r53 = (String) r7.getKey();
        a r72 = (a) r7.getValue();
        r16.append("\"");
        r16.append(r53);
        r16.append("\":");
        D2.a r54 = r72.f2177p;
        BigInteger r10 = null;
        BigInteger r102 = null;
        Parcel[] r103 = null;
        boolean[] r104 = null;
        BigDecimal[] r105 = null;
        double[] r106 = null;
        float[] r107 = null;
        long[] r108 = null;
        BigInteger[] r109 = null;
        Parcel r1010 = null;
        String r1011 = null;
        String r1012 = null;
        int r12 = r72.f2170d;
        if (r54 == null) goto L40;
        switch(r12) {
            case 0: goto L39;
            case 1: goto L34;
            case 2: goto L33;
            case 3: goto L32;
            case 4: goto L31;
            case 5: goto L30;
            case 6: goto L29;
            case 7: goto L28;
            case 8: goto L27;
            case 9: goto L27;
            case 10: goto L21;
            case 11: goto L20;
            default: goto L18;
        };
    L21:
        Bundle r55 = u4.c.d(r6, r18);
        HashMap r62 = new HashMap();
        Iterator<String> r8 = r55.keySet().iterator();
    L23:
        if (r8.hasNext() == false) goto L25;
        String r9 = r8.next();
        String r1013 = r55.getString(r9);
        I.g(r1013);
        r62.put(r9, r1013);
        goto L23
    L25:
        g(r16, r72, b.zaD(r72, r62));
    L26:
        r52 = true;
        goto L8
    L27:
        g(r16, r72, b.zaD(r72, u4.c.e(r6, r18)));
        goto L26
    L28:
        g(r16, r72, b.zaD(r72, u4.c.h(r6, r18)));
        goto L26
    L29:
        g(r16, r72, b.zaD(r72, Boolean.valueOf(u4.c.p(r6, r18))));
        goto L26
    L30:
        g(r16, r72, b.zaD(r72, u4.c.c(r6, r18)));
        goto L26
    L31:
        g(r16, r72, b.zaD(r72, Double.valueOf(u4.c.q(r6, r18))));
        goto L26
    L32:
        g(r16, r72, b.zaD(r72, Float.valueOf(u4.c.s(r6, r18))));
        goto L26
    L33:
        g(r16, r72, b.zaD(r72, Long.valueOf(u4.c.w(r6, r18))));
        goto L26
    L34:
        int r56 = u4.c.y(r6, r18);
        int r63 = r18.dataPosition();
        if (r56 == 0) goto L38;
        byte[] r82 = r18.createByteArray();
        r18.setDataPosition(r63 + r56);
        r102 = new BigInteger(r82);
    L38:
        g(r16, r72, b.zaD(r72, r102));
        goto L26
    L39:
        g(r16, r72, b.zaD(r72, Integer.valueOf(u4.c.u(r6, r18))));
        goto L26
    L18:
        throw new IllegalArgumentException(f5.f.q(r12, "Unknown field out type = "));
    L20:
        throw new IllegalArgumentException("Method does not accept concrete type.");
    L40:
        boolean r57 = r72.f2171e;
        String r13 = r72.f2175n;
        if (r57 == false) goto L135;
        r16.append("[");
        switch(r12) {
            case 0: goto L129;
            case 1: goto L117;
            case 2: goto L108;
            case 3: goto L99;
            case 4: goto L90;
            case 5: goto L78;
            case 6: goto L69;
            case 7: goto L64;
            case 8: goto L63;
            case 9: goto L63;
            case 10: goto L63;
            case 11: goto L46;
            default: goto L45;
        };
    L46:
        int r58 = u4.c.y(r6, r18);
        int r64 = r18.dataPosition();
        if (r58 == 0) goto L57;
        int r92 = r18.readInt();
        Parcel[] r122 = new Parcel[r92];
        int r14 = 0;
    L50:
        if (r14 >= r92) goto L56;
        int r15 = r18.readInt();
        if (r15 == 0) goto L54;
        int r11 = r18.dataPosition();
        Parcel r43 = Parcel.obtain();
        r43.appendFrom(r18, r11, r15);
        r122[r14] = r43;
        r18.setDataPosition(r11 + r15);
    L55:
        r14 = r14 + 1;
        goto L50
    L54:
        r122[r14] = null;
        goto L55
    L56:
        r18.setDataPosition(r64 + r58);
        r103 = r122;
    L57:
        int r44 = r103.length;
        int r59 = 0;
    L58:
        if (r59 >= r44) goto L134;
        if (r59 <= 0) goto L61;
        r16.append(",");
    L61:
        r103[r59].setDataPosition(0);
        I.g(r13);
        I.g(r72.f2176o);
        Map r65 = (Map) r72.f2176o.f2192b.get(r13);
        I.g(r65);
        e(r16, r65, r103[r59]);
        r59 = r59 + 1;
    L134:
        r16.append("]");
        goto L26
    L64:
        String[] r45 = u4.c.i(r6, r18);
        int r510 = r45.length;
        int r66 = 0;
    L65:
        if (r66 >= r510) goto L134;
        if (r66 == 0) goto L68;
        r16.append(",");
    L68:
        r16.append("\"");
        r16.append(r45[r66]);
        r16.append("\"");
        r66 = r66 + 1;
        goto L65
    L69:
        int r46 = u4.c.y(r6, r18);
        int r511 = r18.dataPosition();
        if (r46 == 0) goto L73;
        r104 = r18.createBooleanArray();
        r18.setDataPosition(r511 + r46);
    L73:
        int r47 = r104.length;
        int r512 = 0;
    L74:
        if (r512 >= r47) goto L134;
        if (r512 == 0) goto L77;
        r16.append(",");
    L77:
        r16.append(r104[r512]);
        r512 = r512 + 1;
        goto L74
    L78:
        int r48 = u4.c.y(r6, r18);
        int r513 = r18.dataPosition();
        if (r48 == 0) goto L85;
        int r67 = r18.readInt();
        r105 = new BigDecimal[r67];
        int r73 = 0;
    L82:
        if (r73 >= r67) goto L84;
        byte[] r93 = r18.createByteArray();
        int r112 = r18.readInt();
        r105[r73] = new BigDecimal(new BigInteger(r93), r112);
        r73 = r73 + 1;
        goto L82
    L84:
        r18.setDataPosition(r513 + r48);
    L85:
        int r49 = r105.length;
        int r514 = 0;
    L86:
        if (r514 >= r49) goto L134;
        if (r514 == 0) goto L89;
        r16.append(",");
    L89:
        r16.append(r105[r514]);
        r514 = r514 + 1;
        goto L86
    L90:
        int r410 = u4.c.y(r6, r18);
        int r515 = r18.dataPosition();
        if (r410 == 0) goto L94;
        r106 = r18.createDoubleArray();
        r18.setDataPosition(r515 + r410);
    L94:
        int r411 = r106.length;
        int r516 = 0;
    L95:
        if (r516 >= r411) goto L134;
        if (r516 == 0) goto L98;
        r16.append(",");
    L98:
        r16.append(r106[r516]);
        r516 = r516 + 1;
        goto L95
    L99:
        int r412 = u4.c.y(r6, r18);
        int r517 = r18.dataPosition();
        if (r412 == 0) goto L103;
        r107 = r18.createFloatArray();
        r18.setDataPosition(r517 + r412);
    L103:
        int r413 = r107.length;
        int r518 = 0;
    L104:
        if (r518 >= r413) goto L134;
        if (r518 == 0) goto L107;
        r16.append(",");
    L107:
        r16.append(r107[r518]);
        r518 = r518 + 1;
        goto L104
    L108:
        int r414 = u4.c.y(r6, r18);
        int r519 = r18.dataPosition();
        if (r414 == 0) goto L112;
        r108 = r18.createLongArray();
        r18.setDataPosition(r519 + r414);
    L112:
        int r415 = r108.length;
        int r520 = 0;
    L113:
        if (r520 >= r415) goto L134;
        if (r520 == 0) goto L116;
        r16.append(",");
    L116:
        r16.append(r108[r520]);
        r520 = r520 + 1;
        goto L113
    L117:
        int r416 = u4.c.y(r6, r18);
        int r521 = r18.dataPosition();
        if (r416 == 0) goto L124;
        int r68 = r18.readInt();
        r109 = new BigInteger[r68];
        int r74 = 0;
    L121:
        if (r74 >= r68) goto L123;
        r109[r74] = new BigInteger(r18.createByteArray());
        r74 = r74 + 1;
        goto L121
    L123:
        r18.setDataPosition(r521 + r416);
    L124:
        int r417 = r109.length;
        int r522 = 0;
    L125:
        if (r522 >= r417) goto L134;
        if (r522 == 0) goto L128;
        r16.append(",");
    L128:
        r16.append(r109[r522]);
        r522 = r522 + 1;
        goto L125
    L129:
        int[] r418 = u4.c.f(r6, r18);
        int r523 = r418.length;
        int r69 = 0;
    L130:
        if (r69 >= r523) goto L134;
        if (r69 == 0) goto L133;
        r16.append(",");
    L133:
        r16.append(r418[r69]);
        r69 = r69 + 1;
        goto L130
    L45:
        throw new IllegalStateException("Unknown field type out.");
    L63:
        throw new UnsupportedOperationException("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
    L135:
        switch(r12) {
            case 0: goto L172;
            case 1: goto L167;
            case 2: goto L166;
            case 3: goto L165;
            case 4: goto L164;
            case 5: goto L163;
            case 6: goto L162;
            case 7: goto L161;
            case 8: goto L156;
            case 9: goto L151;
            case 10: goto L143;
            case 11: goto L138;
            default: goto L137;
        };
    L138:
        int r419 = u4.c.y(r6, r18);
        int r524 = r18.dataPosition();
        if (r419 == 0) goto L142;
        r1010 = Parcel.obtain();
        r1010.appendFrom(r18, r524, r419);
        r18.setDataPosition(r524 + r419);
    L142:
        r1010.setDataPosition(0);
        I.g(r13);
        I.g(r72.f2176o);
        Map r420 = (Map) r72.f2176o.f2192b.get(r13);
        I.g(r420);
        e(r16, r420, r1010);
        goto L26
    L143:
        Bundle r421 = u4.c.d(r6, r18);
        Set<String> r525 = r421.keySet();
        r16.append("{");
        Iterator<String> r526 = r525.iterator();
        boolean r610 = true;
    L145:
        if (r526.hasNext() == false) goto L150;
        String r75 = r526.next();
        if (r610 == true) goto L149;
        r16.append(",");
    L149:
        r16.append("\"");
        r16.append(r75);
        r16.append("\":\"");
        r16.append(G2.c.a(r421.getString(r75)));
        r16.append("\"");
        r610 = false;
        goto L145
    L150:
        r16.append("}");
        goto L26
    L151:
        byte[] r422 = u4.c.e(r6, r18);
        r16.append("\"");
        if (r422 == null) goto L155;
        r1011 = Base64.encodeToString(r422, 10);
    L155:
        r16.append(r1011);
        r16.append("\"");
        goto L26
    L156:
        byte[] r423 = u4.c.e(r6, r18);
        r16.append("\"");
        if (r423 == null) goto L160;
        r1012 = Base64.encodeToString(r423, 0);
    L160:
        r16.append(r1012);
        r16.append("\"");
        goto L26
    L161:
        String r424 = u4.c.h(r6, r18);
        r16.append("\"");
        r16.append(G2.c.a(r424));
        r16.append("\"");
        goto L26
    L162:
        r16.append(u4.c.p(r6, r18));
        goto L26
    L163:
        r16.append(u4.c.c(r6, r18));
        goto L26
    L164:
        r16.append(u4.c.q(r6, r18));
        goto L26
    L165:
        r16.append(u4.c.s(r6, r18));
        goto L26
    L166:
        r16.append(u4.c.w(r6, r18));
        goto L26
    L167:
        int r425 = u4.c.y(r6, r18);
        int r527 = r18.dataPosition();
        if (r425 == 0) goto L171;
        byte[] r611 = r18.createByteArray();
        r18.setDataPosition(r527 + r425);
        r10 = new BigInteger(r611);
    L171:
        r16.append(r10);
        goto L26
    L172:
        r16.append(u4.c.u(r6, r18));
        goto L26
    L137:
        throw new IllegalStateException("Unknown field type out");
    L174:
        if (r18.dataPosition() != r33) goto L178;
        r16.append('}');
        return;
    L178:
        throw new I0.f(f5.f.q(r33, "Overread allowed size end="), r18);
    }

    public static final void f(StringBuilder r22, int r32, Object r42) {
        String r02 = null;
        switch(r32) {
            case 0: goto L24;
            case 1: goto L24;
            case 2: goto L24;
            case 3: goto L24;
            case 4: goto L24;
            case 5: goto L24;
            case 6: goto L24;
            case 7: goto L22;
            case 8: goto L16;
            case 9: goto L10;
            case 10: goto L8;
            case 11: goto L7;
            default: goto L5;
        };
    L8:
        I.g(r42);
        G2.b.f(r22, (HashMap) r42);
        return;
    L10:
        r22.append("\"");
        byte[] r43 = (byte[]) r42;
        if (r43 == null) goto L14;
        r02 = Base64.encodeToString(r43, 10);
    L14:
        r22.append(r02);
        r22.append("\"");
        return;
    L16:
        r22.append("\"");
        byte[] r44 = (byte[]) r42;
        if (r44 == null) goto L20;
        r02 = Base64.encodeToString(r44, 0);
    L20:
        r22.append(r02);
        r22.append("\"");
        return;
    L22:
        r22.append("\"");
        I.g(r42);
        r22.append(G2.c.a(r42.toString()));
        r22.append("\"");
        return;
    L24:
        r22.append(r42);
        return;
    L5:
        throw new IllegalArgumentException(f5.f.q(r32, "Unknown type = "));
    L7:
        throw new IllegalArgumentException("Method does not accept concrete type.");
    }

    public static final void g(StringBuilder r32, a r42, Object r52) {
        boolean r02 = r42.f2169c;
        int r43 = r42.f2168b;
        if (r02 == false) goto L11;
        ArrayList r53 = (ArrayList) r52;
        r32.append("[");
        int r03 = r53.size();
        int r12 = 0;
    L5:
        if (r12 >= r03) goto L9;
        if (r12 == 0) goto L8;
        r32.append(",");
    L8:
        f(r32, r43, r53.get(r12));
        r12 = r12 + 1;
        goto L5
    L9:
        r32.append("]");
        return;
    L11:
        f(r32, r43, r52);
    }

    @Override // E2.b
    public final void addConcreteTypeArrayInternal(a r6, String r7, ArrayList r8) {
        d(r6);
        ArrayList r72 = new ArrayList();
        I.g(r8);
        r8.size();
        int r02 = r8.size();
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L5;
        r72.add(((d) ((b) r8.get(r22))).c());
        r22 = r22 + 1;
        goto L3
    L5:
        int r62 = r6.f2173l;
        Parcel r82 = this.f2179b;
        int r63 = AbstractC1812s.s(r62, r82);
        int r03 = r72.size();
        r82.writeInt(r03);
        int r23 = 0;
    L6:
        if (r23 >= r03) goto L12;
        Parcel r32 = (Parcel) r72.get(r23);
        if (r32 == null) goto L10;
        r82.writeInt(r32.dataSize());
        r82.appendFrom(r32, 0, r32.dataSize());
    L11:
        r23 = r23 + 1;
        goto L6
    L10:
        r82.writeInt(0);
        goto L11
    L12:
        AbstractC1812s.t(r63, r82);
    }

    @Override // E2.b
    public final void addConcreteTypeInternal(a r32, String r42, b r52) {
        d(r32);
        Parcel r43 = ((d) r52).c();
        Parcel r53 = this.f2179b;
        int r33 = r32.f2173l;
        if (r43 != null) goto L5;
        AbstractC1812s.r(r53, r33, 0);
        return;
    L5:
        int r34 = AbstractC1812s.s(r33, r53);
        r53.appendFrom(r43, 0, r43.dataSize());
        AbstractC1812s.t(r34, r53);
    }

    public final Parcel c() {
        int r02 = this.f2183f;
        Parcel r22 = this.f2179b;
        if (r02 != 0) goto L5;
        int r03 = AbstractC1812s.s(20293, r22);
        this.f2184l = r03;
        AbstractC1812s.t(r03, r22);
        this.f2183f = 2;
    L9:
        return r22;
    L5:
        if (r02 != 1) goto L9;
        AbstractC1812s.t(this.f2184l, r22);
        this.f2183f = 2;
        goto L9
    }

    public final void d(a r32) {
        if (r32.f2173l == (-1)) goto L17;
        Parcel r33 = this.f2179b;
        if (r33 == null) goto L15;
        int r02 = this.f2183f;
        if (r02 == 0) goto L12;
        if (r02 != 1) goto L11;
        return;
    L11:
        throw new IllegalStateException("Attempted to parse JSON with a SafeParcelResponse object that is already filled with data.");
    L12:
        this.f2184l = AbstractC1812s.s(20293, r33);
        this.f2183f = 1;
        return;
    L15:
        throw new IllegalStateException("Internal Parcel object is null.");
    L17:
        throw new IllegalStateException("Field does not have a valid safe parcelable field id.");
    }

    @Override // E2.b
    public final Map getFieldMappings() {
        h r02 = this.f2181d;
        if (r02 != null) goto L6;
        return null;
    L6:
        String r12 = this.f2182e;
        I.g(r12);
        return (Map) r02.f2192b.get(r12);
    }

    @Override // E2.c, E2.b
    public final Object getValueObject(String r22) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // E2.c, E2.b
    public final boolean isPrimitiveFieldSet(String r22) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // E2.b
    public final void setBooleanInternal(a r22, String r32, boolean r42) {
        d(r22);
        Parcel r02 = this.f2179b;
        AbstractC1812s.r(r02, r22.f2173l, 4);
        r02.writeInt(r42 ? 1 : 0);
    }

    @Override // E2.b
    public final void setDecodedBytesInternal(a r22, String r32, byte[] r42) {
        d(r22);
        AbstractC1812s.f(this.f2179b, r22.f2173l, r42, true);
    }

    @Override // E2.b
    public final void setIntegerInternal(a r22, String r32, int r42) {
        d(r22);
        Parcel r02 = this.f2179b;
        AbstractC1812s.r(r02, r22.f2173l, 4);
        r02.writeInt(r42);
    }

    @Override // E2.b
    public final void setLongInternal(a r22, String r32, long r42) {
        d(r22);
        Parcel r02 = this.f2179b;
        AbstractC1812s.r(r02, r22.f2173l, 8);
        r02.writeLong(r42);
    }

    @Override // E2.b
    public final void setStringInternal(a r22, String r32, String r42) {
        d(r22);
        AbstractC1812s.m(this.f2179b, r22.f2173l, r42, true);
    }

    @Override // E2.b
    public final void setStringMapInternal(a r42, String r52, Map r6) {
        d(r42);
        Bundle r53 = new Bundle();
        I.g(r6);
        Iterator r02 = r6.keySet().iterator();
    L4:
        if (r02.hasNext() == false) goto L6;
        String r12 = (String) r02.next();
        r53.putString(r12, (String) r6.get(r12));
        goto L4
    L6:
        AbstractC1812s.e(this.f2179b, r42.f2173l, r53, true);
    }

    @Override // E2.b
    public final void setStringsInternal(a r42, String r52, ArrayList r6) {
        d(r42);
        I.g(r6);
        int r53 = r6.size();
        String[] r02 = new String[r53];
        int r12 = 0;
    L3:
        if (r12 >= r53) goto L5;
        r02[r12] = (String) r6.get(r12);
        r12 = r12 + 1;
        goto L3
    L5:
        AbstractC1812s.n(this.f2179b, r42.f2173l, r02, true);
    }

    @Override // E2.b
    public final String toString() {
        h r02 = this.f2181d;
        I.h(r02, "Cannot convert to JSON on client side.");
        Parcel r12 = c();
        r12.setDataPosition(0);
        StringBuilder r22 = new StringBuilder(100);
        String r32 = this.f2182e;
        I.g(r32);
        Map r03 = (Map) r02.f2192b.get(r32);
        I.g(r03);
        e(r22, r03, r12);
        return r22.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r6, int r7) {
        int r02 = AbstractC1812s.s(20293, r6);
        AbstractC1812s.r(r6, 1, 4);
        r6.writeInt(this.f2178a);
        Parcel r12 = c();
        if (r12 == null) goto L7;
        int r32 = AbstractC1812s.s(2, r6);
        r6.appendFrom(r12, 0, r12.dataSize());
        AbstractC1812s.t(r32, r6);
    L7:
        if (this.f2180c == 0) goto L9;
        h r13 = this.f2181d;
    L10:
        AbstractC1812s.l(r6, 3, r13, r7, false);
        AbstractC1812s.t(r02, r6);
        return;
    L9:
        r13 = null;
        goto L10
    }

    @Override // E2.b
    public final void zab(a r22, String r32, BigDecimal r42) {
        d(r22);
        Parcel r33 = this.f2179b;
        int r23 = r22.f2173l;
        if (r42 != null) goto L5;
        AbstractC1812s.r(r33, r23, 0);
        return;
    L5:
        int r24 = AbstractC1812s.s(r23, r33);
        r33.writeByteArray(r42.unscaledValue().toByteArray());
        r33.writeInt(r42.scale());
        AbstractC1812s.t(r24, r33);
    }

    @Override // E2.b
    public final void zad(a r52, String r6, ArrayList r7) {
        d(r52);
        I.g(r7);
        int r62 = r7.size();
        BigDecimal[] r02 = new BigDecimal[r62];
        int r12 = 0;
        int r22 = 0;
    L3:
        if (r22 >= r62) goto L5;
        r02[r22] = (BigDecimal) r7.get(r22);
        r22 = r22 + 1;
        goto L3
    L5:
        int r53 = r52.f2173l;
        Parcel r72 = this.f2179b;
        int r54 = AbstractC1812s.s(r53, r72);
        r72.writeInt(r62);
    L6:
        if (r12 >= r62) goto L8;
        r72.writeByteArray(r02[r12].unscaledValue().toByteArray());
        r72.writeInt(r02[r12].scale());
        r12 = r12 + 1;
        goto L6
    L8:
        AbstractC1812s.t(r54, r72);
    }

    @Override // E2.b
    public final void zaf(a r12, String r22, BigInteger r32) {
        d(r12);
        Parcel r23 = this.f2179b;
        int r13 = r12.f2173l;
        if (r32 != null) goto L5;
        AbstractC1812s.r(r23, r13, 0);
        return;
    L5:
        int r14 = AbstractC1812s.s(r13, r23);
        r23.writeByteArray(r32.toByteArray());
        AbstractC1812s.t(r14, r23);
    }

    @Override // E2.b
    public final void zah(a r52, String r6, ArrayList r7) {
        d(r52);
        I.g(r7);
        int r62 = r7.size();
        BigInteger[] r02 = new BigInteger[r62];
        int r12 = 0;
        int r22 = 0;
    L3:
        if (r22 >= r62) goto L5;
        r02[r22] = (BigInteger) r7.get(r22);
        r22 = r22 + 1;
        goto L3
    L5:
        int r53 = r52.f2173l;
        Parcel r72 = this.f2179b;
        int r54 = AbstractC1812s.s(r53, r72);
        r72.writeInt(r62);
    L6:
        if (r12 >= r62) goto L8;
        r72.writeByteArray(r02[r12].toByteArray());
        r12 = r12 + 1;
        goto L6
    L8:
        AbstractC1812s.t(r54, r72);
    }

    @Override // E2.b
    public final void zak(a r42, String r52, ArrayList r6) {
        d(r42);
        I.g(r6);
        int r53 = r6.size();
        boolean[] r02 = new boolean[r53];
        int r12 = 0;
    L3:
        if (r12 >= r53) goto L5;
        r02[r12] = ((Boolean) r6.get(r12)).booleanValue();
        r12 = r12 + 1;
        goto L3
    L5:
        int r43 = r42.f2173l;
        Parcel r54 = this.f2179b;
        int r44 = AbstractC1812s.s(r43, r54);
        r54.writeBooleanArray(r02);
        AbstractC1812s.t(r44, r54);
    }

    @Override // E2.b
    public final void zan(a r22, String r32, double r42) {
        d(r22);
        Parcel r02 = this.f2179b;
        AbstractC1812s.r(r02, r22.f2173l, 8);
        r02.writeDouble(r42);
    }

    @Override // E2.b
    public final void zap(a r52, String r6, ArrayList r7) {
        d(r52);
        I.g(r7);
        int r62 = r7.size();
        double[] r02 = new double[r62];
        int r12 = 0;
    L3:
        if (r12 >= r62) goto L5;
        r02[r12] = ((Double) r7.get(r12)).doubleValue();
        r12 = r12 + 1;
        goto L3
    L5:
        int r53 = r52.f2173l;
        Parcel r63 = this.f2179b;
        int r54 = AbstractC1812s.s(r53, r63);
        r63.writeDoubleArray(r02);
        AbstractC1812s.t(r54, r63);
    }

    @Override // E2.b
    public final void zar(a r22, String r32, float r42) {
        d(r22);
        Parcel r02 = this.f2179b;
        AbstractC1812s.r(r02, r22.f2173l, 4);
        r02.writeFloat(r42);
    }

    @Override // E2.b
    public final void zat(a r42, String r52, ArrayList r6) {
        d(r42);
        I.g(r6);
        int r53 = r6.size();
        float[] r02 = new float[r53];
        int r12 = 0;
    L3:
        if (r12 >= r53) goto L5;
        r02[r12] = ((Float) r6.get(r12)).floatValue();
        r12 = r12 + 1;
        goto L3
    L5:
        Parcel r54 = this.f2179b;
        int r43 = AbstractC1812s.s(r42.f2173l, r54);
        r54.writeFloatArray(r02);
        AbstractC1812s.t(r43, r54);
    }

    @Override // E2.b
    public final void zaw(a r42, String r52, ArrayList r6) {
        d(r42);
        I.g(r6);
        int r53 = r6.size();
        int[] r02 = new int[r53];
        int r12 = 0;
    L3:
        if (r12 >= r53) goto L5;
        r02[r12] = ((Integer) r6.get(r12)).intValue();
        r12 = r12 + 1;
        goto L3
    L5:
        AbstractC1812s.i(this.f2179b, r42.f2173l, r02, true);
    }

    @Override // E2.b
    public final void zaz(a r52, String r6, ArrayList r7) {
        d(r52);
        I.g(r7);
        int r62 = r7.size();
        long[] r02 = new long[r62];
        int r12 = 0;
    L3:
        if (r12 >= r62) goto L5;
        r02[r12] = ((Long) r7.get(r12)).longValue();
        r12 = r12 + 1;
        goto L3
    L5:
        int r53 = r52.f2173l;
        Parcel r63 = this.f2179b;
        int r54 = AbstractC1812s.s(r53, r63);
        r63.writeLongArray(r02);
        AbstractC1812s.t(r54, r63);
    }
}
