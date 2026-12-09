package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l4b extends rr9 implements qh7 {
    public float G;
    public c4b H;
    public c4b I;

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        c4b c4bVar = this.H;
        int iRound = (c4bVar == null || ((Number) c4bVar.getValue()).intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(((Number) c4bVar.getValue()).floatValue() * this.G);
        c4b c4bVar2 = this.I;
        int iRound2 = (c4bVar2 == null || ((Number) c4bVar2.getValue()).intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(((Number) c4bVar2.getValue()).floatValue() * this.G);
        int iJ = iRound != Integer.MAX_VALUE ? iRound : g63.j(j);
        int i = iRound2 != Integer.MAX_VALUE ? iRound2 : g63.i(j);
        if (iRound == Integer.MAX_VALUE) {
            iRound = g63.h(j);
        }
        if (iRound2 == Integer.MAX_VALUE) {
            iRound2 = g63.g(j);
        }
        lib libVarI = sa9Var.I(h63.a(iJ, iRound, i, iRound2));
        return ab9Var.a0(libVarI.q, libVarI.t, np4.q, new r20(libVarI, (byte) 10));
    }
}
