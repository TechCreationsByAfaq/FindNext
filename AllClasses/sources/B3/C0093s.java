package B3;

import T3.C0528h;
import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import i.C1153b;
import i.C1154c;
import i.C1155d;
import i.C1156e;
import i.DialogInterfaceC1157f;
import java.util.Arrays;

/* renamed from: B3.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0093s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f656a;

    /* renamed from: b, reason: collision with root package name */
    public int f657b;

    /* renamed from: c, reason: collision with root package name */
    public Object f658c;

    public /* synthetic */ C0093s() {
        this.f656a = 5;
    }

    public void a(long r52) {
        if (b(r52) == true) goto L11;
        int r02 = this.f657b;
        long[] r12 = (long[]) this.f658c;
        if (r02 < r12.length) goto L7;
        long[] r13 = Arrays.copyOf(r12, Math.max(r02 + 1, r12.length * 2));
        kotlin.jvm.internal.l.f(r13, "copyOf(this, newSize)");
        this.f658c = r13;
    L7:
        ((long[]) this.f658c)[r02] = r52;
        if (r02 < this.f657b) goto L12;
        this.f657b = r02 + 1;
        return;
    L12:
        return;
    }

    public boolean b(long r7) {
        int r02 = this.f657b;
        int r22 = 0;
    L3:
        if (r22 >= r02) goto L9;
        if (((long[]) this.f658c)[r22] == r7) goto L6;
        r22 = r22 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [android.widget.ListAdapter] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    public DialogInterfaceC1157f c() {
        C1154c r12 = (C1154c) this.f658c;
        DialogInterfaceC1157f r02 = new DialogInterfaceC1157f(r12.f12327a, this.f657b);
        View r22 = r12.f12331e;
        C1156e r32 = r02.f12372f;
        if (r22 == null) goto L5;
        r32.f12364u = r22;
    L15:
        CharSequence r23 = r12.f12332f;
        if (r23 == null) goto L20;
        r32.f12350e = r23;
        TextView r42 = r32.f12363t;
        if (r42 == null) goto L20;
        r42.setText(r23);
    L20:
        CharSequence r24 = r12.g;
        if (r24 == null) goto L24;
        r32.b(-1, r24, r12.f12333h);
    L24:
        CharSequence r25 = r12.f12334i;
        if (r25 == null) goto L28;
        r32.b(-2, r25, r12.j);
    L28:
        CharSequence r26 = r12.f12335k;
        if (r26 == null) goto L33;
        r32.b(-3, r26, r12.f12336l);
    L33:
        if (r12.f12338n == null) goto L49;
        int r27 = r32.f12368y;
        AlertController$RecycleListView r28 = (AlertController$RecycleListView) r12.f12328b.inflate(r27, null);
        if (r12.f12340p == false) goto L37;
        int r6 = r32.f12369z;
    L38:
        Object r7 = r12.f12338n;
        ?? r72 = r7;
        if (r7 != null) goto L42;
        r72 = new C1155d(r12.f12327a, r6, R.id.text1, null);
    L42:
        r32.f12365v = r72;
        r32.f12366w = r12.f12341q;
        if (r12.f12339o == null) goto L46;
        r28.setOnItemClickListener(new C1153b(r12, r32));
    L46:
        if (r12.f12340p == false) goto L48;
        r28.setChoiceMode(1);
    L48:
        r32.f12351f = r28;
        goto L49
    L37:
        r6 = r32.f12342A;
    L49:
        r02.setCancelable(true);
        r02.setCanceledOnTouchOutside(true);
        r02.setOnCancelListener(null);
        r02.setOnDismissListener(null);
        n.m r13 = r12.f12337m;
        if (r13 == null) goto L52;
        r02.setOnKeyListener(r13);
    L52:
        return r02;
    L5:
        CharSequence r29 = r12.f12330d;
        if (r29 == null) goto L10;
        r32.f12349d = r29;
        TextView r43 = r32.f12362s;
        if (r43 == null) goto L10;
        r43.setText(r29);
    L10:
        Drawable r210 = r12.f12329c;
        if (r210 == null) goto L15;
        r32.f12360q = r210;
        ImageView r44 = r32.f12361r;
        if (r44 == null) goto L15;
        r44.setVisibility(0);
        r32.f12361r.setImageDrawable(r210);
        goto L15
    }

    public void d(int r6) {
        int r02 = this.f657b;
        if (r6 >= r02) goto L10;
        int r03 = r02 - 1;
    L5:
        if (r6 >= r03) goto L7;
        long[] r12 = (long[]) this.f658c;
        int r22 = r6 + 1;
        r12[r6] = r12[r22];
        r6 = r22;
        goto L5
    L7:
        this.f657b--;
        return;
    }

    public String toString() {
        switch(this.f656a) {
            case 0: goto L7;
            default: goto L5;
        };
    L5:
        return super.toString();
    L7:
        return "ExistenceFilter{count=" + this.f657b + ", unchangedNames=" + ((C0528h) this.f658c) + '}';
    }

    public /* synthetic */ C0093s(Object r12, int r22, int r32) {
        this.f656a = r32;
        this.f657b = r22;
        this.f658c = r12;
    }

    public C0093s(X.n r22, int r32) {
        this.f656a = 1;
        this.f658c = r22;
        this.f657b = r32;
    }

    public C0093s(Context r52) {
        this.f656a = 2;
        int r02 = DialogInterfaceC1157f.i(r52, 0);
        this.f658c = new C1154c(new ContextThemeWrapper(r52, DialogInterfaceC1157f.i(r52, r02)));
        this.f657b = r02;
    }
}
