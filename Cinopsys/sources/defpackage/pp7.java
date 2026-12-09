package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pp7 extends rr9 implements fkb, s13, r26 {
    public mv G;
    public eq7 H;
    public z2h I;
    public final f4b J = tl8.B(null);

    public pp7(mv mvVar, eq7 eq7Var, z2h z2hVar) {
        this.G = mvVar;
        this.H = eq7Var;
        this.I = z2hVar;
    }

    @Override // defpackage.r26
    public final void h(gca gcaVar) {
        this.J.setValue(gcaVar);
    }

    @Override // defpackage.rr9
    public final void l1() {
        mv mvVar = this.G;
        if (mvVar.a != null) {
            m17.c("Expected textInputModifierNode to be null");
        }
        mvVar.a = this;
    }

    @Override // defpackage.rr9
    public final void m1() {
        this.G.k(this);
    }
}
