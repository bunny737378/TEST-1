package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class j87 extends pzi {
    public final mi4 b;
    public final n61 c;
    public final ew0 d;
    public final fck e;
    public final oyc f;
    public final oyc g;

    public j87(mi4 mi4Var, n61 n61Var, ew0 ew0Var, fck fckVar) {
        this.b = mi4Var;
        this.c = n61Var;
        this.d = ew0Var;
        this.e = fckVar;
        ws4 ws4Var = wv0.z;
        ArrayList arrayList = new ArrayList(rl2.t0(ws4Var, 10));
        g2 g2Var = new g2(ws4Var);
        while (g2Var.hasNext()) {
            wv0 wv0Var = (wv0) g2Var.next();
            arrayList.add(new e87((rg5) jk8.R(wv0Var, this.d.r), wv0Var, (byte) 0));
        }
        g87 g87Var = new g87((rg5[]) ql2.y1(arrayList).toArray(new rg5[0]), (byte) 0);
        ri2 ri2VarR = e9e.r(this);
        ws4 ws4Var2 = wv0.z;
        int iQ = kk8.Q(rl2.t0(ws4Var2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ < 16 ? 16 : iQ);
        g2 g2Var2 = new g2(ws4Var2);
        while (g2Var2.hasNext()) {
            Object next = g2Var2.next();
            linkedHashMap.put(next, Boolean.valueOf(this.d.b((wv0) next)));
        }
        jy1 jy1Var = nqe.a;
        this.f = rn3.W(g87Var, ri2VarR, jy1Var, linkedHashMap);
        this.g = rn3.W(new b63(this.c.n, (byte) 3), e9e.r(this), jy1Var, Boolean.FALSE);
    }

    public final void e(gt5 gt5Var, boolean z) {
        if (z) {
            ja3 ja3Var = null;
            i53.A(e9e.r(this), null, null, new l26(this, ja3Var, (byte) 5), 3);
            c46 c46Var = (c46) this.b;
            da3 da3Var = c46Var.c;
            ay3 ay3Var = xc4.a;
            i53.A(da3Var, gx3.u, null, new cr(c46Var, ja3Var, (byte) 13), 2);
        }
        gt5Var.j(Boolean.valueOf(z));
    }
}
