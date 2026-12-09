package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qk3 implements jk3 {
    public final tgd a;
    public final hi2 c = new hi2((byte) 3);
    public final ts0 b = new ts0(this, (byte) 5);

    public qk3(tgd tgdVar) {
        this.a = tgdVar;
    }

    public final Object h(wh9 wh9Var, int i, String str, la3 la3Var) {
        return leg.M0(la3Var, new lk3(this, wh9Var, i, str, null, (byte) 3), this.a, true, false);
    }

    public final Object i(rk3 rk3Var, la3 la3Var) {
        Object objM0 = leg.M0(la3Var, new xg3((byte) 3, null, this, rk3Var), this.a, false, true);
        return objM0 == jc3.q ? objM0 : woi.a;
    }
}
