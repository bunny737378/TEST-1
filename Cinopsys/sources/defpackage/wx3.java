package defpackage;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class wx3 {
    public static final long h;
    public static final List i;
    public final akc a;
    public final eqc b;
    public final Object c;
    public String d;
    public Long e;
    public px6 f;
    public px6 g;

    static {
        xw2 xw2Var = uk4.t;
        h = bki.d0(2, yk4.HOURS);
        i = bn1.O(new i4d(100000, 1, "https://api.revenuecat.com/"), new i4d(100001, 1, "https://api.rc-backup.com/"));
    }

    public wx3(akc akcVar) {
        dqc dqcVar = eqc.q;
        this.a = akcVar;
        this.b = dqcVar;
        this.c = new Object();
        j4d j4dVar = j4d.API;
        this.f = new px6(j4dVar, i53.q(i53.N(null, j4dVar)), dqcVar, 0);
        j4d j4dVar2 = j4d.BLOB;
        this.g = new px6(j4dVar2, i53.q(i53.N(null, j4dVar2)), dqcVar, 0);
    }

    public final px6 a(j4d j4dVar) {
        int i2 = vx3.a[j4dVar.ordinal()];
        if (i2 == 1) {
            return this.f;
        }
        if (i2 == 2) {
            return this.g;
        }
        qp3.c();
        return null;
    }

    public final k4d b(j4d j4dVar) {
        k4d k4dVar;
        j4dVar.getClass();
        synchronized (this.c) {
            d();
            f();
            px6 px6VarA = a(j4dVar);
            i4d i4dVar = (i4d) ((fsc) px6VarA.d).v;
            k4dVar = i4dVar != null ? new k4d((j4d) px6VarA.c, i4dVar, px6VarA.b) : null;
        }
        return k4dVar;
    }

    public final void c(j33 j33Var) {
        int iMax = Math.max(this.f.b, this.g.b) + 1;
        j4d j4dVar = j4d.API;
        List listQ = i53.q(i53.N(j33Var, j4dVar));
        eqc eqcVar = this.b;
        this.f = new px6(j4dVar, listQ, eqcVar, iMax);
        j4d j4dVar2 = j4d.BLOB;
        this.g = new px6(j4dVar2, i53.q(i53.N(j33Var, j4dVar2)), eqcVar, iMax);
        this.d = j33Var != null ? (String) j33Var.t.getValue() : null;
        this.e = null;
    }

    public final boolean d() {
        j33 j33VarA = this.a.a(l4d.Sources);
        if (e77.i(j33VarA != null ? (String) j33VarA.t.getValue() : null, this.d)) {
            return false;
        }
        c(j33VarA);
        return true;
    }

    public final void e(k4d k4dVar) {
        synchronized (this.c) {
            if (!d()) {
                f();
                px6 px6VarA = a(k4dVar.a);
                if (k4dVar.c == px6VarA.b) {
                    fsc fscVar = (fsc) px6VarA.d;
                    fscVar.v = fscVar.m();
                    px6VarA.b++;
                    if (k4dVar.a == j4d.API && this.e == null) {
                        this.e = Long.valueOf(new Date().getTime());
                    }
                }
            }
        }
    }

    public final void f() {
        Long l = this.e;
        if (l != null) {
            if (new Date().getTime() - l.longValue() >= uk4.d(h)) {
                px6 px6Var = this.f;
                fsc fscVar = (fsc) px6Var.d;
                fscVar.u = ((ArrayList) fscVar.t).iterator();
                fscVar.v = fscVar.m();
                px6Var.b++;
                this.e = null;
            }
        }
    }

    public final void g(j4d j4dVar) {
        j4dVar.getClass();
        synchronized (this.c) {
            if (!d()) {
                f();
                px6 px6VarA = a(j4dVar);
                i4d i4dVar = (i4d) ((fsc) px6VarA.d).v;
                if ((i4dVar != null ? new k4d((j4d) px6VarA.c, i4dVar, px6VarA.b) : null) == null) {
                    fsc fscVar = (fsc) px6VarA.d;
                    fscVar.u = ((ArrayList) fscVar.t).iterator();
                    fscVar.v = fscVar.m();
                    px6VarA.b++;
                    if (j4dVar == j4d.API) {
                        this.e = null;
                    }
                }
            }
        }
    }
}
