package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jk5 extends sz3 implements dla, s13 {
    public final lk5 I;
    public um7 J;

    public jk5() {
        lk5 lk5Var = new lk5(0, 9, new eb1(2, this, jk5.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0, (byte) 6));
        t1(lk5Var);
        this.I = lk5Var;
    }

    @Override // defpackage.dla
    public final void I0() {
        o1d o1dVar = new o1d();
        ual.T(this, new ik5(o1dVar, this, (byte) 0));
        um7 um7Var = (um7) o1dVar.q;
        if (this.I.y1().a()) {
            um7 um7Var2 = this.J;
            if (um7Var2 != null) {
                um7Var2.b();
            }
            if (um7Var != null) {
                um7Var.a();
            } else {
                um7Var = null;
            }
            this.J = um7Var;
        }
    }
}
