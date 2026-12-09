package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ekd implements ckd {
    public static final pq6 w = new pq6(new hl7(13), new u3d((byte) 7), 29);
    public final Map q;
    public final y3a t;
    public hkd u;
    public final dkd v;

    public ekd(Map map) {
        this.q = map;
        long[] jArr = cod.a;
        this.t = new y3a();
        this.v = new dkd(this, (byte) 0);
    }

    public final void a(Object obj) {
        if (this.t.k(obj) == null) {
            this.q.remove(obj);
        }
    }

    @Override // defpackage.ckd
    public final void b(Object obj, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(533563200);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(this) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            uu5Var.l0(obj);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                dkd dkdVar = this.v;
                if (!((Boolean) dkdVar.j(obj)).booleanValue()) {
                    ds.g(bjb.m(obj, "Type of the key ", " is not supported. On Android you can only use types which can be stored inside the Bundle."));
                    return;
                }
                Map map = (Map) this.q.get(obj);
                zk4 zk4Var = jkd.a;
                kkd kkdVar = new kkd(new ikd(dkdVar, map));
                uu5Var.t0(kkdVar);
                objT = kkdVar;
            }
            kkd kkdVar2 = (kkd) objT;
            ick.d(new ggc[]{jkd.a.a(kkdVar2), yc8.a.a(kkdVar2)}, cz2Var, uu5Var, i2 & 112);
            boolean zI = uu5Var.i(this) | uu5Var.i(obj) | uu5Var.i(kkdVar2);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new yh1((Object) this, obj, (Object) kkdVar2, (byte) 12);
                uu5Var.t0(objT2);
            }
            jn4.c(woi.a, (gt5) objT2, uu5Var);
            if (uu5Var.y && uu5Var.H.i == uu5Var.z) {
                uu5Var.z = -1;
                uu5Var.y = false;
            }
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xy2((ckd) this, obj, cz2Var, i, (byte) 5);
        }
    }
}
