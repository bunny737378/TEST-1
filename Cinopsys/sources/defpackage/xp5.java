package defpackage;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class xp5 extends mb5 {
    public final wc7 u;

    public xp5(wc7 wc7Var) {
        wc7Var.getClass();
        this.u = wc7Var;
    }

    @Override // defpackage.mb5
    public final l1g E(p6b p6bVar) {
        p6bVar.getClass();
        return this.u.E(p6bVar);
    }

    public final ssf G(p6b p6bVar) {
        p6bVar.getClass();
        p6bVar.getClass();
        return new jva(new FileOutputStream(p6bVar.toFile(), true), new kbh());
    }

    @Override // defpackage.mb5
    public final void c(p6b p6bVar, p6b p6bVar2) throws IOException {
        p6bVar.getClass();
        p6bVar2.getClass();
        this.u.c(p6bVar, p6bVar2);
    }

    @Override // defpackage.mb5
    public final void i(p6b p6bVar) throws IOException {
        p6bVar.getClass();
        this.u.i(p6bVar);
    }

    @Override // defpackage.mb5
    public final void l(p6b p6bVar) {
        p6bVar.getClass();
        this.u.l(p6bVar);
    }

    public final String toString() {
        return r1d.a(getClass()).d() + '(' + this.u + ')';
    }

    @Override // defpackage.mb5
    public final pn3 y(p6b p6bVar) {
        p6bVar.getClass();
        pn3 pn3VarY = this.u.y(p6bVar);
        if (pn3VarY == null) {
            return null;
        }
        p6b p6bVar2 = (p6b) pn3VarY.d;
        if (p6bVar2 == null) {
            return pn3VarY;
        }
        boolean z = pn3VarY.b;
        boolean z2 = pn3VarY.c;
        Long l = (Long) pn3VarY.e;
        Long l2 = (Long) pn3VarY.f;
        Long l3 = (Long) pn3VarY.g;
        Long l4 = (Long) pn3VarY.h;
        Map map = (Map) pn3VarY.i;
        map.getClass();
        return new pn3(z, z2, p6bVar2, l, l2, l3, l4, map);
    }

    @Override // defpackage.mb5
    public final uc7 z(p6b p6bVar) {
        return this.u.z(p6bVar);
    }

    @Override // defpackage.mb5, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
