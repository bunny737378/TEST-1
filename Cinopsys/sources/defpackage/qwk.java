package defpackage;

import android.os.Bundle;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class qwk extends uxk {
    public final ve0 t;
    public final ve0 u;
    public long v;

    public qwk(f4l f4lVar) {
        super(f4lVar);
        this.u = new ve0(0);
        this.t = new ve0(0);
    }

    public final void a0(String str, long j) {
        f4l f4lVar = (f4l) this.q;
        if (str == null || str.length() == 0) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.a("Ad unit id must be a non-empty string");
        } else {
            n0l n0lVar = f4lVar.y;
            f4l.m(n0lVar);
            n0lVar.j0(new zjk(this, str, j, (byte) 0));
        }
    }

    public final void b0(String str, long j) {
        f4l f4lVar = (f4l) this.q;
        if (str == null || str.length() == 0) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.a("Ad unit id must be a non-empty string");
        } else {
            n0l n0lVar = f4lVar.y;
            f4l.m(n0lVar);
            n0lVar.j0(new zjk(this, str, j, (byte) 1));
        }
    }

    public final void c0(long j) {
        i1l i1lVar = ((f4l) this.q).D;
        f4l.l(i1lVar);
        v0l v0lVarG0 = i1lVar.g0(false);
        ve0 ve0Var = this.t;
        for (String str : (qe0) ve0Var.keySet()) {
            e0(str, j - ((Long) ve0Var.get(str)).longValue(), v0lVarG0);
        }
        if (!ve0Var.isEmpty()) {
            d0(j - this.v, v0lVarG0);
        }
        f0(j);
    }

    public final void d0(long j, v0l v0lVar) {
        f4l f4lVar = (f4l) this.q;
        if (v0lVar == null) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.F.a("Not logging ad exposure. No active activity");
        } else if (j < 1000) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.F.b("Not logging ad exposure. Less than 1000 ms. exposure", Long.valueOf(j));
        } else {
            Bundle bundle = new Bundle();
            bundle.putLong("_xt", j);
            gcl.b1(v0lVar, bundle, true);
            u8l u8lVar = f4lVar.E;
            f4l.l(u8lVar);
            u8lVar.k0("am", "_xa", bundle);
        }
    }

    public final void e0(String str, long j, v0l v0lVar) {
        f4l f4lVar = (f4l) this.q;
        if (v0lVar == null) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.F.a("Not logging ad unit exposure. No active activity");
        } else {
            if (j < 1000) {
                k2l k2lVar2 = f4lVar.x;
                f4l.m(k2lVar2);
                k2lVar2.F.b("Not logging ad unit exposure. Less than 1000 ms. exposure", Long.valueOf(j));
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_ai", str);
            bundle.putLong("_xt", j);
            gcl.b1(v0lVar, bundle, true);
            u8l u8lVar = f4lVar.E;
            f4l.l(u8lVar);
            u8lVar.k0("am", "_xu", bundle);
        }
    }

    public final void f0(long j) {
        ve0 ve0Var = this.t;
        Iterator it = ((qe0) ve0Var.keySet()).iterator();
        while (it.hasNext()) {
            ve0Var.put((String) it.next(), Long.valueOf(j));
        }
        if (ve0Var.isEmpty()) {
            return;
        }
        this.v = j;
    }
}
