package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j80 extends aq5 {
    public final /* synthetic */ p80 B;
    public final /* synthetic */ s80 C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j80(s80 s80Var, s80 s80Var2, p80 p80Var) {
        super(s80Var2);
        this.C = s80Var;
        this.B = p80Var;
    }

    @Override // defpackage.aq5
    public final q1f b() {
        return this.B;
    }

    @Override // defpackage.aq5
    public final boolean c() {
        s80 s80Var = this.C;
        if (s80Var.getInternalPopup().b()) {
            return true;
        }
        s80Var.x.o(s80Var.getTextDirection(), s80Var.getTextAlignment());
        return true;
    }
}
