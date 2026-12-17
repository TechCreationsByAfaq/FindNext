package v;

import android.os.Parcel;
import android.os.Parcelable;
import o5.C1514n;
import s5.InterfaceC1690d;
import t5.EnumC1740a;
import u5.AbstractC1781a;
import x.C1863N;
import x.C1864O;
import x0.C1911A;
import x0.C1918g;
import x0.C1927p;
import x0.EnumC1919h;
import y2.InterfaceC1961b;

/* renamed from: v.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1816w {
    public static final C1815v a(float r22, long r32) {
        return new C1815v(r22, new l0.U(r32));
    }

    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0056 -> B:21:0x0059). Please report as a decompilation issue!!! */
    public static final Object b(x0.y r7, AbstractC1781a r8) {
        if ((r8 instanceof C1863N) == false) goto L7;
        C1863N r02 = (C1863N) r8;
        int r12 = r02.f16451c;
        if ((r12 & Integer.MIN_VALUE) == 0) goto L7;
        r02.f16451c = r12 - Integer.MIN_VALUE;
    L8:
        Object r82 = r02.f16450b;
        EnumC1740a r13 = EnumC1740a.f15587a;
        int r22 = r02.f16451c;
        if (r22 == 0) goto L14;
        if (r22 != 1) goto L13;
        r7 = r02.f16449a;
        K2.h.R(r82);
    L21:
        ?? r83 = ((C1918g) r82).f16734a;
        int r23 = r83.size();
        int r52 = 0;
    L22:
        if (r52 >= r23) goto L29;
        if (((C1927p) r83.get(r52)).f16751d == true) goto L18;
        r52 = r52 + 1;
    L18:
        EnumC1919h r84 = EnumC1919h.f16740c;
        r02.f16449a = r7;
        r02.f16451c = 1;
        r82 = r7.a(r84, r02);
        if (r82 != r13) goto L21;
        return r13;
    L29:
        return C1514n.f14137a;
    L13:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L14:
        K2.h.R(r82);
        ?? r85 = r7.f16790e.f16710w.f16734a;
        int r24 = r85.size();
        int r53 = 0;
    L15:
        if (r53 >= r24) goto L29;
        if (((C1927p) r85.get(r53)).f16751d == true) goto L18;
        r53 = r53 + 1;
    L7:
        r02 = new C1863N(r8);
        goto L8
    }

    public static final Object c(C1911A r32, B5.e r42, InterfaceC1690d r52) {
        Object r33 = r32.u0(new C1864O(r52.getContext(), r42, null), r52);
        if (r33 != EnumC1740a.f15587a) goto L6;
        return r33;
    L6:
        return C1514n.f14137a;
    }

    public static InterfaceC1961b d(byte[] r32, Parcelable.Creator r42) {
        com.google.android.gms.common.internal.I.g(r42);
        Parcel r02 = Parcel.obtain();
        r02.unmarshall(r32, 0, r32.length);
        r02.setDataPosition(0);
        InterfaceC1961b r33 = (InterfaceC1961b) r42.createFromParcel(r02);
        r02.recycle();
        return r33;
    }

    public static final v5.b e(Enum[] r12) {
        kotlin.jvm.internal.l.g(r12, "entries");
        return new v5.b(r12);
    }
}
