package defpackage;

import android.os.Bundle;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class yjk extends ouk {
    public final f4l a;
    public final u8l b;

    public yjk(f4l f4lVar) {
        ual.p(f4lVar);
        this.a = f4lVar;
        u8l u8lVar = f4lVar.E;
        f4l.l(u8lVar);
        this.b = u8lVar;
    }

    @Override // defpackage.v8l
    public final void c(String str, String str2, Bundle bundle) {
        u8l u8lVar = this.b;
        f4l f4lVar = (f4l) u8lVar.q;
        f4lVar.C.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        f4lVar.C.getClass();
        u8lVar.i0(str, str2, bundle, true, true, jCurrentTimeMillis, SystemClock.elapsedRealtime());
    }

    @Override // defpackage.v8l
    public final String d() {
        i1l i1lVar = ((f4l) this.b.q).D;
        f4l.l(i1lVar);
        v0l v0lVar = i1lVar.u;
        if (v0lVar != null) {
            return v0lVar.a;
        }
        return null;
    }

    @Override // defpackage.v8l
    public final String e() {
        i1l i1lVar = ((f4l) this.b.q).D;
        f4l.l(i1lVar);
        v0l v0lVar = i1lVar.u;
        if (v0lVar != null) {
            return v0lVar.b;
        }
        return null;
    }

    @Override // defpackage.v8l
    public final void f(Bundle bundle) {
        u8l u8lVar = this.b;
        ((f4l) u8lVar.q).C.getClass();
        u8lVar.q0(bundle, System.currentTimeMillis());
    }

    @Override // defpackage.v8l
    public final void g(String str) {
        f4l f4lVar = this.a;
        qwk qwkVar = f4lVar.F;
        f4l.j(qwkVar);
        f4lVar.C.getClass();
        qwkVar.b0(str, SystemClock.elapsedRealtime());
    }

    @Override // defpackage.v8l
    public final void h(String str) {
        f4l f4lVar = this.a;
        qwk qwkVar = f4lVar.F;
        f4l.j(qwkVar);
        f4lVar.C.getClass();
        qwkVar.a0(str, SystemClock.elapsedRealtime());
    }

    @Override // defpackage.v8l
    public final long i() {
        gcl gclVar = this.a.A;
        f4l.k(gclVar);
        return gclVar.c1();
    }

    @Override // defpackage.v8l
    public final void j(String str, String str2, Bundle bundle) {
        u8l u8lVar = this.a.E;
        f4l.l(u8lVar);
        u8lVar.r0(str, str2, bundle);
    }

    @Override // defpackage.v8l
    public final List k(String str, String str2) {
        u8l u8lVar = this.b;
        f4l f4lVar = (f4l) u8lVar.q;
        n0l n0lVar = f4lVar.y;
        k2l k2lVar = f4lVar.x;
        f4l.m(n0lVar);
        if (n0lVar.g0()) {
            f4l.m(k2lVar);
            k2lVar.x.a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList(0);
        }
        if (dvg.b()) {
            f4l.m(k2lVar);
            k2lVar.x.a("Cannot get conditional user properties from main thread");
            return new ArrayList(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        n0l n0lVar2 = f4lVar.y;
        f4l.m(n0lVar2);
        n0lVar2.k0(atomicReference, 5000L, "get conditional user properties", new n02(u8lVar, atomicReference, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return gcl.W0(list);
        }
        f4l.m(k2lVar);
        k2lVar.x.b("Timed out waiting for get conditional user properties", null);
        return new ArrayList();
    }

    @Override // defpackage.v8l
    public final int l(String str) {
        u8l u8lVar = this.b;
        u8lVar.getClass();
        ual.m(str);
        zrk zrkVar = ((f4l) u8lVar.q).v;
        return 25;
    }

    @Override // defpackage.v8l
    public final String m() {
        return (String) this.b.y.get();
    }

    @Override // defpackage.v8l
    public final String n() {
        return this.b.s0();
    }

    @Override // defpackage.v8l
    public final Map o(String str, String str2, boolean z) {
        u8l u8lVar = this.b;
        f4l f4lVar = (f4l) u8lVar.q;
        n0l n0lVar = f4lVar.y;
        k2l k2lVar = f4lVar.x;
        f4l.m(n0lVar);
        if (n0lVar.g0()) {
            f4l.m(k2lVar);
            k2lVar.x.a("Cannot get user properties from analytics worker thread");
            return Collections.EMPTY_MAP;
        }
        if (dvg.b()) {
            f4l.m(k2lVar);
            k2lVar.x.a("Cannot get user properties from main thread");
            return Collections.EMPTY_MAP;
        }
        AtomicReference atomicReference = new AtomicReference();
        n0l n0lVar2 = f4lVar.y;
        f4l.m(n0lVar2);
        n0lVar2.k0(atomicReference, 5000L, "get user properties", new y6l(u8lVar, atomicReference, str, str2, z));
        List<acl> list = (List) atomicReference.get();
        if (list == null) {
            f4l.m(k2lVar);
            k2lVar.x.b("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.EMPTY_MAP;
        }
        ve0 ve0Var = new ve0(list.size());
        for (acl aclVar : list) {
            Object objD = aclVar.d();
            if (objD != null) {
                ve0Var.put(aclVar.t, objD);
            }
        }
        return ve0Var;
    }
}
