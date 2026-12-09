package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hn5 implements fn5 {
    public final bv a;
    public final cv b;
    public final y9e c;
    public final ln5 d;
    public final vgl e;
    public final d2 f;

    public hn5(bv bvVar, cv cvVar) {
        y9e y9eVar = in5.a;
        ln5 ln5Var = new ln5(in5.b);
        vgl vglVar = new vgl((byte) 19);
        this.a = bvVar;
        this.b = cvVar;
        this.c = y9eVar;
        this.d = ln5Var;
        this.e = vglVar;
        this.f = new d2(this, (byte) 18);
    }

    public final tki a(qki qkiVar) {
        y9e y9eVar = this.c;
        ju0 ju0Var = new ju0((Object) this, (Object) qkiVar, (byte) 10);
        synchronized (((fvg) y9eVar.t)) {
            tki tkiVar = (tki) ((ch8) y9eVar.u).c(qkiVar);
            if (tkiVar != null) {
                if (tkiVar.a()) {
                    return tkiVar;
                }
            }
            try {
                tki tkiVar2 = (tki) ju0Var.j(new i2b(y9eVar, qkiVar, (byte) 19));
                synchronized (((fvg) y9eVar.t)) {
                    if (((ch8) y9eVar.u).c(qkiVar) == null && tkiVar2.a()) {
                        ((ch8) y9eVar.u).d(qkiVar, tkiVar2);
                    }
                }
                return tkiVar2;
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
    }

    public final tki b(gn5 gn5Var, po5 po5Var, int i, int i2) {
        int i3 = this.b.q;
        if (i3 != 0 && i3 != Integer.MAX_VALUE) {
            po5Var = new po5(zsk.u(po5Var.q + i3, 1, 1000));
        }
        return a(new qki(gn5Var, po5Var, i, i2));
    }
}
