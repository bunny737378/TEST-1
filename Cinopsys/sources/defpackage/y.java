package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ i0 t;

    public /* synthetic */ y(i0 i0Var, byte b) {
        this.q = b;
        this.t = i0Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        i0 i0Var = this.t;
        switch (b) {
            case 0:
                tz6 tz6Var = (tz6) bki.p(i0Var, pz6.a);
                if (tz6Var == null) {
                    m17.a("clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: " + tz6Var);
                }
                tz6 tz6Var2 = i0Var.Q;
                i0Var.Q = tz6Var;
                if (tz6Var2 != null && !e77.i(tz6Var, tz6Var2)) {
                    pz3 pz3Var = i0Var.T;
                    if (pz3Var != null) {
                        i0Var.u1(pz3Var);
                    } else if (!i0Var.a0) {
                    }
                    i0Var.T = null;
                    i0Var.D1();
                }
                return woi.a;
            default:
                i0Var.H1();
                return Boolean.TRUE;
        }
    }
}
