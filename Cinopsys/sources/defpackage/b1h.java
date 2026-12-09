package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b1h implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ h1h t;

    public /* synthetic */ b1h(h1h h1hVar, byte b) {
        this.q = b;
        this.t = h1hVar;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        byte b2 = 0;
        c6h c6hVar = c6h.u;
        byte b3 = 1;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        h1h h1hVar = this.t;
        switch (b) {
            case 0:
                i53.A(h1hVar.h1(), null, null, new e1h(h1hVar, ja3Var, b3), 3);
                return Boolean.TRUE;
            case 1:
                h1hVar.U = (c9k) bki.p(h1hVar, x13.q);
                h1hVar.K.h = h1hVar.z1();
                if (h1hVar.z1()) {
                    boolean z = h1hVar.L;
                    p4g p4gVar = h1hVar.Y;
                    b3 = (p4gVar == null || !p4gVar.c()) ? (byte) 0 : (byte) 1;
                    if (z && b3 == 0) {
                        h1hVar.B1(false);
                    }
                    if (h1hVar.V == null) {
                        h1hVar.V = i53.A(h1hVar.h1(), null, null, new e1h(h1hVar, ja3Var, (byte) 4), 3);
                    }
                } else {
                    p4g p4gVar2 = h1hVar.V;
                    if (p4gVar2 != null) {
                        p4gVar2.l(null);
                    }
                    h1hVar.V = null;
                }
                return woiVar;
            case 2:
                rn3.O(h1hVar);
                return woiVar;
            case 3:
                rn3.O(h1hVar);
                return woiVar;
            case 4:
                lyb.u(h1hVar);
                return null;
            case 5:
                lyb.u(h1hVar);
                return z0h.a;
            case 6:
                i53.A(h1hVar.h1(), null, null, new e1h(h1hVar, ja3Var, (byte) 2), 3);
                return Boolean.TRUE;
            case 7:
                return h1hVar.I.a.c().u.toString();
            case 8:
                if (h1hVar.z1()) {
                    ((e04) h1hVar.A1()).b();
                } else {
                    rk5 rk5Var = h1hVar.Q;
                    if (rk5Var.F) {
                        rk5Var.M.A1(7);
                    }
                }
                return Boolean.TRUE;
            case 9:
                if (!h1hVar.z1()) {
                    rk5 rk5Var2 = h1hVar.Q;
                    if (rk5Var2.F) {
                        rk5Var2.M.A1(7);
                    }
                }
                h1hVar.K.z(c6hVar);
                return Boolean.TRUE;
            case 10:
                i53.A(h1hVar.h1(), null, null, new e1h(h1hVar, ja3Var, b2), 3);
                return Boolean.TRUE;
            case 11:
                if (h1hVar.Y != null) {
                    ((e04) h1hVar.A1()).b();
                } else {
                    h1hVar.B1(true);
                }
                return woiVar;
            default:
                h1hVar.K.z(c6hVar);
                return woiVar;
        }
    }
}
