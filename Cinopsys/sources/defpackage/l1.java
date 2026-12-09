package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l1 extends bki {
    @Override // defpackage.bki
    public final r1 A(i1 i1Var) {
        r1 r1Var;
        r1 r1Var2 = r1.c;
        synchronized (i1Var) {
            r1Var = i1Var.u;
            if (r1Var != r1Var2) {
                i1Var.u = r1Var2;
            }
        }
        return r1Var;
    }

    @Override // defpackage.bki
    public final void S(r1 r1Var, r1 r1Var2) {
        r1Var.b = r1Var2;
    }

    @Override // defpackage.bki
    public final void T(r1 r1Var, Thread thread) {
        r1Var.a = thread;
    }

    @Override // defpackage.bki
    public final boolean i(i1 i1Var, d1 d1Var, d1 d1Var2) {
        synchronized (i1Var) {
            if (i1Var.t != d1Var) {
                return false;
            }
            i1Var.t = d1Var2;
            return true;
        }
    }

    @Override // defpackage.bki
    public final boolean j(t1 t1Var, Object obj, Object obj2) {
        synchronized (t1Var) {
            if (t1Var.q != obj) {
                return false;
            }
            t1Var.q = obj2;
            return true;
        }
    }

    @Override // defpackage.bki
    public final boolean k(t1 t1Var, r1 r1Var, r1 r1Var2) {
        synchronized (t1Var) {
            if (t1Var.u != r1Var) {
                return false;
            }
            t1Var.u = r1Var2;
            return true;
        }
    }

    @Override // defpackage.bki
    public final d1 z(i1 i1Var) {
        d1 d1Var;
        d1 d1Var2 = d1.d;
        synchronized (i1Var) {
            d1Var = i1Var.t;
            if (d1Var != d1Var2) {
                i1Var.t = d1Var2;
            }
        }
        return d1Var;
    }
}
