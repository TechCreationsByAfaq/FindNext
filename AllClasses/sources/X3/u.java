package x3;

import android.database.Cursor;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes.dex */
public final /* synthetic */ class u implements C3.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16959a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f16960b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Cloneable f16961c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f16962d;

    public /* synthetic */ u(Object r12, Cloneable r22, Object r32, int r42) {
        this.f16959a = r42;
        this.f16960b = r12;
        this.f16961c = r22;
        this.f16962d = r32;
    }

    @Override // C3.l
    public final void accept(Object r10) {
        Object r02 = this.f16962d;
        Cloneable r12 = this.f16961c;
        Object r22 = this.f16960b;
        Cursor r102 = (Cursor) r10;
        switch(this.f16959a) {
            case 0: goto L8;
            default: goto L4;
        };
    L4:
        F r23 = (F) r22;
        r23.getClass();
        int r103 = r102.getInt(0);
        if (((SparseArray) r12).get(r103) != null) goto L12;
        Object[] r52 = {Integer.valueOf(r103)};
        y r13 = r23.f16868a;
        r13.b("DELETE FROM target_documents WHERE target_id = ?", r52);
        r13.b("DELETE FROM targets WHERE target_id = ?", new Object[]{Integer.valueOf(r103)});
        r23.f16873f--;
        int[] r03 = (int[]) r02;
        r03[0] = r03[0] + 1;
        return;
    L12:
        return;
    L8:
        v3.C r24 = (v3.C) r22;
        r24.getClass();
        int r42 = r102.getInt(0);
        HashSet r14 = (HashSet) r12;
        if (r14.contains(Integer.valueOf(r42)) == true) goto L13;
        r14.add(Integer.valueOf(r42));
        ((ArrayList) r02).add(r24.a(r102.getBlob(1), r42));
        return;
    }
}
