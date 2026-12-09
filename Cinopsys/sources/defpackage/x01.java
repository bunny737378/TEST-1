package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class x01 extends pzi {
    public final wv0 b;
    public final uw0 c;
    public final ew0 d;
    public final ur7 e;
    public final k01 f;
    public final gbb g;
    public final Map h;
    public final hc3 i;
    public final oyc j;
    public final rp1 k;
    public final t32 l;

    public x01(wv0 wv0Var, uw0 uw0Var, ew0 ew0Var, ur7 ur7Var, k01 k01Var, gbb gbbVar, Map map, hc3 hc3Var) {
        this.b = wv0Var;
        this.c = uw0Var;
        this.d = ew0Var;
        this.e = ur7Var;
        this.f = k01Var;
        this.g = gbbVar;
        this.h = map;
        this.i = hc3Var;
        this.j = rn3.W(bv3.o(uw0Var.f, new ba0(wv0Var, (byte) 7), ew0Var.s, ew0Var.l, new w01(5, null, (byte) 0)), e9e.r(this), new a5g(5000L), new rkg(uw0Var.a(), wv0Var));
        rp1 rp1VarD = rn3.d(-2, 6, null);
        this.k = rp1VarD;
        this.l = nal.F(rp1VarD);
    }

    public final void e(wv0 wv0Var) {
        wv0Var.getClass();
        ew0 ew0Var = this.d;
        if (((Boolean) ew0Var.s.q.getValue()).booleanValue() || ew0Var.e(wv0Var) || wv0Var == this.b) {
            return;
        }
        i53.A(this.i, null, null, new l6((byte) 3, (ja3) null, (Object) this, (Object) wv0Var), 3);
    }
}
