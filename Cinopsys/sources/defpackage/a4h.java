package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class a4h extends sz3 implements qh7, r26, s13 {
    public w4h I;
    public boolean J;
    public final jo1 K;
    public LinkedHashMap L;

    public a4h(w4h w4hVar, egi egiVar, t5h t5hVar, boolean z, xd7 xd7Var) {
        this.I = w4hVar;
        this.J = z;
        jo1 jo1Var = new jo1(w4hVar.g);
        t1(jo1Var);
        this.K = jo1Var;
        w4h w4hVar2 = this.I;
        w4hVar2.getClass();
        boolean z2 = this.J;
        w4hVar2.a.q.setValue(new c2h(egiVar, t5hVar, z2, !z2, xd7Var.c == 4));
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        w4h w4hVar = this.I;
        eh7 layoutDirection = ab9Var.getLayoutDirection();
        fn5 fn5Var = (fn5) bki.p(this, x13.g);
        pd8 pd8Var = (pd8) bki.p(this, x13.k);
        d2h d2hVar = w4hVar.a;
        b2h b2hVar = new b2h(ab9Var, layoutDirection, fn5Var, pd8Var, j);
        d2hVar.t.setValue(b2hVar);
        c2h c2hVar = (c2h) d2hVar.q.getValue();
        if (c2hVar == null) {
            m17.d("Called layoutWithNewMeasureInputs before updateNonMeasureInputs");
            qp3.j();
            return null;
        }
        u4h u4hVarE = d2hVar.e(c2hVar, b2hVar);
        long j2 = u4hVarE.c;
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        lib libVarI = sa9Var.I(ual.A(i, i, i2, i2));
        this.I.f.setValue(new cf4(this.J ? ab9Var.h0(ick.A(u4hVarE.b.b(0))) : 0.0f));
        LinkedHashMap linkedHashMap = this.L;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap(2);
        }
        linkedHashMap.put(ym.a, Integer.valueOf(Math.round(u4hVarE.d)));
        linkedHashMap.put(ym.b, Integer.valueOf(Math.round(u4hVarE.e)));
        this.L = linkedHashMap;
        return ab9Var.a0(i, i2, linkedHashMap, new r20(libVarI, (byte) 15));
    }

    @Override // defpackage.r26
    public final void h(gca gcaVar) {
        this.I.c.setValue(gcaVar);
    }
}
