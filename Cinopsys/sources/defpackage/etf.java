package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class etf implements ut5 {
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ ut5 t;
    public final /* synthetic */ long u;
    public final /* synthetic */ wtf v;

    public /* synthetic */ etf(long j, wtf wtfVar, ut5 ut5Var, int i) {
        this.u = j;
        this.v = wtfVar;
        this.t = ut5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                z6e.e(nal.K(1), this.u, this.t, (uu5) obj, this.v);
                return woiVar;
            case 1:
                uu5 uu5Var = (uu5) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && uu5Var.G()) {
                    uu5Var.b0();
                } else {
                    Object objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = ftf.z;
                        uu5Var.t0(objT);
                    }
                    et5 et5Var = (et5) ((fu5) objT);
                    uu5Var.j0(-683746039);
                    uu5Var.j0(-548224868);
                    if (!(uu5Var.a instanceof cd0)) {
                        ayc.K();
                        throw null;
                    }
                    uu5Var.g0();
                    if (uu5Var.T) {
                        uu5Var.l(et5Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(new lnd((byte) 21), uu5Var, new ff4(this.u));
                    tl8.P(new lnd((byte) 22), uu5Var, this.v);
                    this.t.p(uu5Var, 0);
                    uu5Var.r(true);
                    uu5Var.r(false);
                    uu5Var.r(false);
                }
                return woiVar;
            default:
                ((Integer) obj2).getClass();
                z6e.u(nal.K(1), this.u, this.t, (uu5) obj, this.v);
                return woiVar;
        }
    }

    public /* synthetic */ etf(ut5 ut5Var, long j, wtf wtfVar) {
        this.t = ut5Var;
        this.u = j;
        this.v = wtfVar;
    }

    public /* synthetic */ etf(wtf wtfVar, long j, ut5 ut5Var, int i) {
        this.v = wtfVar;
        this.u = j;
        this.t = ut5Var;
    }
}
