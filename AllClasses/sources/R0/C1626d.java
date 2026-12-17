package r0;

import java.util.ArrayList;
import java.util.List;
import p5.C1553s;

/* renamed from: r0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1626d {

    /* renamed from: a, reason: collision with root package name */
    public final String f15164a;

    /* renamed from: b, reason: collision with root package name */
    public final float f15165b;

    /* renamed from: c, reason: collision with root package name */
    public final float f15166c;

    /* renamed from: d, reason: collision with root package name */
    public final float f15167d;

    /* renamed from: e, reason: collision with root package name */
    public final float f15168e;

    /* renamed from: f, reason: collision with root package name */
    public final float f15169f;
    public final float g;

    /* renamed from: h, reason: collision with root package name */
    public final float f15170h;

    /* renamed from: i, reason: collision with root package name */
    public final List f15171i;
    public final ArrayList j;

    public C1626d(String r42, float r52, float r6, float r7, float r8, float r9, float r10, float r11, List r12, int r13) {
        if ((r13 & 1) == 0) goto L6;
        r42 = "";
    L6:
        if ((r13 & 2) == 0) goto L9;
        r52 = 0.0f;
    L9:
        if ((r13 & 4) == 0) goto L12;
        r6 = 0.0f;
    L12:
        if ((r13 & 8) == 0) goto L15;
        r7 = 0.0f;
    L15:
        if ((r13 & 16) == 0) goto L18;
        r8 = 1.0f;
    L18:
        if ((r13 & 32) == 0) goto L21;
        r9 = 1.0f;
    L21:
        if ((r13 & 64) == 0) goto L24;
        r10 = 0.0f;
    L24:
        if ((r13 & 128) == 0) goto L27;
        r11 = 0.0f;
    L27:
        if ((r13 & 256) == 0) goto L29;
        int r122 = AbstractC1619G.f15121a;
        r12 = C1553s.f14914a;
    L29:
        ArrayList r132 = new ArrayList();
        this.f15164a = r42;
        this.f15165b = r52;
        this.f15166c = r6;
        this.f15167d = r7;
        this.f15168e = r8;
        this.f15169f = r9;
        this.g = r10;
        this.f15170h = r11;
        this.f15171i = r12;
        this.j = r132;
    }
}
