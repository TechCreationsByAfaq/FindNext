package e2;

import java.io.Closeable;
import k2.C1262h;
import k2.InterfaceC1257c;
import n5.InterfaceC1406a;

/* renamed from: e2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1012c implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC1406a f11202a;

    /* renamed from: b, reason: collision with root package name */
    public L3.c f11203b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC1406a f11204c;

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC1406a f11205d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC1406a f11206e;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((C1262h) ((InterfaceC1257c) this.f11205d.get())).close();
    }
}
