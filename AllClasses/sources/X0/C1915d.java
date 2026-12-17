package x0;

import E0.B;
import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import c5.p0;
import java.util.ArrayList;
import k0.C1243c;

/* renamed from: x0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1915d {

    /* renamed from: a, reason: collision with root package name */
    public long f16719a;

    /* renamed from: b, reason: collision with root package name */
    public final SparseLongArray f16720b;

    /* renamed from: c, reason: collision with root package name */
    public final SparseBooleanArray f16721c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f16722d;

    /* renamed from: e, reason: collision with root package name */
    public int f16723e;

    /* renamed from: f, reason: collision with root package name */
    public int f16724f;

    public C1915d() {
        this.f16720b = new SparseLongArray();
        this.f16721c = new SparseBooleanArray();
        this.f16722d = new ArrayList();
        this.f16723e = -1;
        this.f16724f = -1;
    }

    public final p0 a(MotionEvent r46, B r47) {
        int r32 = r46.getActionMasked();
        SparseLongArray r42 = this.f16720b;
        SparseBooleanArray r52 = this.f16721c;
        if (r32 != 3) goto L5;
    L126:
        r42.clear();
        r52.clear();
        return null;
    L5:
        if (r32 == 4) goto L126;
        if (r46.getPointerCount() != 1) goto L14;
        int r8 = r46.getToolType(0);
        int r11 = r46.getSource();
        if (r8 == this.f16723e) goto L12;
    L13:
        this.f16723e = r8;
        this.f16724f = r11;
        r52.clear();
        r42.clear();
        goto L14
    L12:
        if (r11 != this.f16724f) goto L13;
    L14:
        int r82 = r46.getActionMasked();
        long r112 = 1;
        if (r82 != 0) goto L17;
    L23:
        int r83 = r46.getActionIndex();
        int r9 = r46.getPointerId(r83);
        if (r42.indexOfKey(r9) >= 0) goto L29;
        long r14 = this.f16719a;
        this.f16719a = r14 + 1;
        r42.put(r9, r14);
        if (r46.getToolType(r83) != 3) goto L29;
        r52.put(r9, true);
    L29:
        if (r32 != 9) goto L31;
    L35:
        boolean r7 = true;
    L37:
        if (r32 != 8) goto L39;
        boolean r92 = true;
    L40:
        if (r7 == false) goto L42;
        int r15 = 1;
        r52.put(r46.getPointerId(r46.getActionIndex()), true);
    L44:
        if (r32 == r15) goto L48;
        if (r32 == 6) goto L47;
        int r33 = -1;
    L49:
        ArrayList r152 = this.f16722d;
        r152.clear();
        int r142 = r46.getPointerCount();
        int r10 = 0;
    L50:
        if (r10 >= r142) goto L104;
        if (r7 == true) goto L57;
        if (r10 == r33) goto L57;
        if (r92 == true) goto L55;
    L56:
        boolean r27 = true;
    L58:
        int r13 = r46.getPointerId(r10);
        int r6 = r42.indexOfKey(r13);
        if (r6 < 0) goto L61;
        boolean r37 = r7;
        boolean r36 = r92;
        long r19 = r42.valueAt(r6);
    L62:
        float r28 = r46.getPressure(r10);
        long r62 = I2.b.j(r46.getX(r10), r46.getY(r10));
        long r34 = C1243c.a(r62, 0.0f, 3);
        if (r10 != 0) goto L67;
        long r63 = I2.b.j(r46.getRawX(), r46.getRawY());
        long r21 = r47.I(r63);
    L65:
        long r23 = r63;
        long r25 = r21;
    L70:
        int r64 = r46.getToolType(r10);
        if (r64 == 0) goto L80;
        if (r64 != 1) goto L75;
        int r29 = 1;
    L86:
        ArrayList r65 = new ArrayList(r46.getHistorySize());
        int r72 = r46.getHistorySize();
        int r93 = 0;
    L87:
        if (r93 >= r72) goto L99;
        float r113 = r46.getHistoricalX(r10, r93);
        float r12 = r46.getHistoricalY(r10, r93);
        if (Float.isInfinite(r113) == true) goto L97;
        if (Float.isNaN(r113) == true) goto L97;
        if (Float.isInfinite(r12) == true) goto L97;
        if (Float.isNaN(r12) == true) goto L97;
        long r43 = I2.b.j(r113, r12);
        r65.add(new C1914c(r46.getHistoricalEventTime(r93), r43, r43));
    L97:
        r93 = r93 + 1;
        goto L87
    L99:
        if (r46.getActionMasked() != 8) goto L102;
        char r122 = '\t';
        long r73 = I2.b.j(r46.getAxisValue(10), (-r46.getAxisValue(9)) + 0.0f);
    L101:
        long r322 = r73;
        r152.add(new r(r19, r46.getEventTime(), r23, r25, r27, r28, r29, r52.get(r46.getPointerId(r10), false), r65, r322, r34));
        r10 = r10 + 1;
        r92 = r36;
        r7 = r37;
        r112 = 1;
        goto L50
    L102:
        r122 = '\t';
        r73 = 0;
        goto L101
    L75:
        if (r64 != 2) goto L77;
        r29 = 3;
        goto L86
    L77:
        if (r64 != 3) goto L79;
        r29 = 2;
        goto L86
    L79:
        if (r64 != 4) goto L80;
        r29 = 4;
    L80:
        r29 = 0;
        goto L86
    L67:
        if (Build.VERSION.SDK_INT < 29) goto L69;
        r63 = C1916e.f16725a.a(r46, r10);
        r21 = r47.I(r63);
        goto L65
    L69:
        r25 = r62;
        r23 = r47.v(r62);
        goto L70
    L61:
        r36 = r92;
        long r84 = this.f16719a;
        r37 = r7;
        this.f16719a = r84 + r112;
        r42.put(r13, r84);
        r19 = r84;
        goto L62
    L55:
        if (r46.getButtonState() != 0) goto L56;
    L57:
        r27 = false;
        goto L58
    L104:
        int r22 = r46.getActionMasked();
        if (r22 != 1) goto L107;
    L109:
        int r24 = r46.getPointerId(r46.getActionIndex());
        int r85 = 0;
        if (r52.get(r24, false) == true) goto L113;
        r42.delete(r24);
        r52.delete(r24);
    L113:
        if (r42.size() <= r46.getPointerCount()) goto L124;
        int r26 = r42.size() - 1;
    L115:
        if ((-1) >= r26) goto L124;
        int r66 = r42.keyAt(r26);
        int r74 = r46.getPointerCount();
        int r94 = r85;
    L117:
        if (r94 >= r74) goto L122;
        if (r46.getPointerId(r94) == r66) goto L123;
        r94 = r94 + 1;
    L123:
        r26 = r26 - 1;
        goto L115
    L122:
        r42.removeAt(r26);
        r52.delete(r66);
    L124:
        r46.getEventTime();
        return new p0(25, r152, r46);
    L107:
        if (r22 == 6) goto L109;
        r85 = 0;
        goto L113
    L47:
        r33 = r46.getActionIndex();
        goto L49
    L48:
        r33 = 0;
        goto L49
    L42:
        r15 = 1;
        goto L44
    L39:
        r92 = false;
        goto L40
    L31:
        if (r32 == 7) goto L35;
        if (r32 == 10) goto L35;
        r7 = false;
        goto L37
    L17:
        if (r82 == 5) goto L23;
        if (r82 != 9) goto L29;
        int r86 = r46.getPointerId(0);
        if (r42.indexOfKey(r86) >= 0) goto L29;
        long r143 = this.f16719a;
        this.f16719a = r143 + 1;
        r42.put(r86, r143);
        goto L29
    }
}
