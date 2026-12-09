package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class i7d extends pzi {
    public final wv0 b;
    public final jwb c;
    public final ew0 d;
    public final gw0 e;
    public final n5g f;
    public final oyc g;
    public final oyc h;

    public i7d(wv0 wv0Var, jwb jwbVar, ew0 ew0Var, gw0 gw0Var) {
        this.b = wv0Var;
        this.c = jwbVar;
        this.d = ew0Var;
        this.e = gw0Var;
        n5g n5gVarA = o5g.a(new g7d());
        this.f = n5gVarA;
        this.g = rn3.s(n5gVarA);
        ja3 ja3Var = null;
        oyc oycVarW = rn3.W(di5.b(new ba0(wv0Var, (byte) 7), new yq(ja3Var, (Object) this, (byte) 10)), e9e.r(this), nqe.a, Boolean.FALSE);
        this.h = oycVarW;
        byte b = 1;
        ual.Q(new kh5(bv3.p(jwbVar.b(), new ba0(wv0Var, (byte) 7), oycVarW, new wya(this, ja3Var, b)), new h7d(this, ja3Var, (byte) 0), (byte) 2), e9e.r(this));
        ual.Q(new kh5(jwbVar.a(), new h7d(this, ja3Var, b), (byte) 2), e9e.r(this));
    }

    public final boolean e(cyb cybVar, wv0 wv0Var, boolean z) {
        int iOrdinal = cybVar.ordinal();
        gw0 gw0Var = this.e;
        if (iOrdinal == 6) {
            if (!z) {
                return false;
            }
            Set set = gw0.b;
            return gw0Var.b(wv0Var, ty1.g0, null);
        }
        if (iOrdinal != 16) {
            return true;
        }
        if (!z) {
            return false;
        }
        Set set2 = gw0.b;
        return gw0Var.b(wv0Var, ty1.b0, null);
    }
}
