package X;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class e extends AbstractMap implements V.c, Map, C5.e {

    /* renamed from: a, reason: collision with root package name */
    public c f7228a;

    /* renamed from: b, reason: collision with root package name */
    public Z.b f7229b;

    /* renamed from: c, reason: collision with root package name */
    public n f7230c;

    /* renamed from: d, reason: collision with root package name */
    public Object f7231d;

    /* renamed from: e, reason: collision with root package name */
    public int f7232e;

    /* renamed from: f, reason: collision with root package name */
    public int f7233f;

    public e(c r22) {
        this.f7228a = r22;
        this.f7229b = new Z.b();
        this.f7230c = r22.f7223a;
        r22.getClass();
        this.f7233f = r22.f7224b;
    }

    @Override // V.c
    public /* bridge */ /* synthetic */ V.d a() {
        return b();
    }

    public c b() {
        n r02 = this.f7230c;
        c r12 = this.f7228a;
        if (r02 == r12.f7223a) goto L6;
        this.f7229b = new Z.b();
        r12 = new c(this.f7230c, this.f7233f);
    L6:
        this.f7228a = r12;
        return r12;
    }

    public final void c(int r12) {
        this.f7233f = r12;
        this.f7232e++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f7230c = n.f7246e;
        c(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object r42) {
        n r02 = this.f7230c;
        if (r42 == null) goto L5;
        int r22 = r42.hashCode();
    L7:
        return r02.d(r42, r22, 0);
    L5:
        r22 = 0;
        goto L7
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new g(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object r42) {
        n r02 = this.f7230c;
        if (r42 == null) goto L5;
        int r22 = r42.hashCode();
    L7:
        return r02.g(r42, r22, 0);
    L5:
        r22 = 0;
        goto L7
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new g(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object r8, Object r9) {
        this.f7231d = null;
        n r12 = this.f7230c;
        if (r8 == null) goto L6;
        int r02 = r8.hashCode();
    L7:
        this.f7230c = r12.l(r02, r8, r9, 0, this);
        return this.f7231d;
    L6:
        r02 = 0;
        goto L7
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map r7) {
        c r12 = null;
        if ((r7 instanceof c) == false) goto L5;
        c r02 = (c) r7;
    L6:
        if (r02 == null) goto L8;
        r12 = r02;
    L14:
        if (r12 == null) goto L18;
        Z.a r72 = new Z.a();
        r72.f7595a = 0;
        int r22 = this.f7233f;
        n r32 = this.f7230c;
        n r42 = r12.f7223a;
        kotlin.jvm.internal.l.e(r42, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f7230c = r32.m(r42, 0, r72, this);
        int r03 = (r12.f7224b + r22) - r72.f7595a;
        if (r22 == r03) goto L20;
        c(r03);
        return;
    L20:
        return;
    L18:
        super.putAll(r7);
        return;
    L8:
        if ((r7 instanceof e) == false) goto L10;
        e r04 = (e) r7;
    L11:
        if (r04 == null) goto L14;
        r12 = r04.b();
        goto L14
    L10:
        r04 = null;
        goto L11
    L5:
        r02 = null;
        goto L6
    }

    @Override // java.util.Map
    public final boolean remove(Object r9, Object r10) {
        int r02 = this.f7233f;
        n r12 = this.f7230c;
        if (r9 == null) goto L5;
        int r22 = r9.hashCode();
    L6:
        n r92 = r12.o(r22, r9, r10, 0, this);
        if (r92 != null) goto L9;
        r92 = n.f7246e;
    L9:
        this.f7230c = r92;
        if (r02 == this.f7233f) goto L13;
        return true;
    L13:
        return false;
    L5:
        r22 = 0;
        goto L6
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f7233f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new j(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object r42) {
        this.f7231d = null;
        n r02 = this.f7230c;
        if (r42 == null) goto L5;
        int r22 = r42.hashCode();
    L6:
        n r43 = r02.n(r22, r42, 0, this);
        if (r43 != null) goto L9;
        r43 = n.f7246e;
    L9:
        this.f7230c = r43;
        return this.f7231d;
    L5:
        r22 = 0;
        goto L6
    }
}
