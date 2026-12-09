package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nx1 extends j3 {
    public final /* synthetic */ ox1 z;

    public nx1(ox1 ox1Var) {
        this.z = ox1Var;
    }

    @Override // defpackage.j3
    public final String i() {
        lx1 lx1Var = (lx1) this.z.q.get();
        if (lx1Var == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + lx1Var.a + "]";
    }
}
