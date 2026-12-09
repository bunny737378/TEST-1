package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f04 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ h04 t;

    public /* synthetic */ f04(h04 h04Var, byte b) {
        this.q = b;
        this.t = h04Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        yfd xfdVar;
        byte b = this.q;
        h04 h04Var = this.t;
        switch (b) {
            case 0:
                ofd ofdVar = (ofd) bki.p(h04Var, sfd.b);
                tfd tfdVar = h04Var.Q;
                if (ofdVar == null) {
                    if (tfdVar != null) {
                        h04Var.u1(tfdVar);
                    }
                    h04Var.Q = null;
                } else if (tfdVar == null) {
                    u57 u57Var = h04Var.I;
                    f04 f04Var = h04Var.W;
                    tji tjiVar = rfd.a;
                    tfd tfdVar2 = new tfd();
                    tfdVar2.t1(new ex(u57Var, f04Var));
                    h04Var.t1(tfdVar2);
                    h04Var.Q = tfdVar2;
                }
                return woi.a;
            default:
                it9 it9Var = ((pl8) bki.p(h04Var, sl8.a)).d;
                ggd ggdVar = (ggd) bki.p(h04Var, sfd.a);
                ofd ofdVar2 = (ofd) bki.p(h04Var, sfd.b);
                egd egdVar = h04Var.U;
                if (egdVar != null && e77.i(h04Var.S, ggdVar) && e77.i(h04Var.R, ofdVar2) && e77.i(h04Var.T, it9Var)) {
                    return egdVar;
                }
                dgd cgdVar = h04Var.M ? new cgd() : bgd.t;
                if (h04Var.N) {
                    ggdVar.getClass();
                    xfdVar = new xfd();
                } else {
                    xfdVar = g.U;
                }
                egd egdVar2 = new egd(h04Var.J, h04Var.K, h04Var.V, cgdVar, xfdVar, h04Var.O ? new zfd() : g.V, h04Var.P ? new vfd() : g.T);
                h04Var.U = egdVar2;
                h04Var.S = ggdVar;
                h04Var.R = ofdVar2;
                h04Var.T = it9Var;
                return egdVar2;
        }
    }
}
