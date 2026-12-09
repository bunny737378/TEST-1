package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i83 {
    public final z83 a;
    public final gw0 b;
    public final f42 c;
    public final f42 d;

    public i83(z83 z83Var, gw0 gw0Var, ew0 ew0Var) {
        z83Var.getClass();
        gw0Var.getClass();
        ew0Var.getClass();
        this.a = z83Var;
        this.b = gw0Var;
        oyc oycVar = ew0Var.m;
        ja3 ja3Var = null;
        this.c = di5.b(oycVar, new h83(ja3Var, this, (byte) 0));
        this.d = di5.b(oycVar, new h83(ja3Var, this, (byte) 1));
    }

    public final c83 a(wv0 wv0Var) {
        wv0Var.getClass();
        ybe ybeVarA = this.b.a(wv0Var);
        z83 z83Var = this.a;
        z83Var.getClass();
        t83 t83Var = new t83(z83Var.a.b(), z83Var, wv0Var, (byte) 0);
        ay3 ay3Var = xc4.a;
        return new c83(qgl.K(t83Var, gx3.u), this, ybeVarA, (byte) 0);
    }

    public final g83 b(wv0 wv0Var) {
        wv0Var.getClass();
        ybe ybeVarA = this.b.a(wv0Var);
        ws4 ws4Var = x73.w;
        ArrayList arrayListU = tb2.u(ws4Var);
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            Object next = g2Var.next();
            if (ybeVarA.q.containsKey((x73) next)) {
                arrayListU.add(next);
            }
        }
        z83 z83Var = this.a;
        z83Var.getClass();
        t83 t83Var = new t83(z83Var.a.b(), z83Var, wv0Var, (byte) 1);
        ay3 ay3Var = xc4.a;
        return new g83(qgl.K(t83Var, gx3.u), this, arrayListU, ybeVarA, (byte) 0);
    }
}
