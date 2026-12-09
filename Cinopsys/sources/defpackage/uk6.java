package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uk6 extends rr9 implements h4b {
    public pg1 G;

    @Override // defpackage.h4b
    public final Object e(w04 w04Var, Object obj) {
        shd shdVar = obj instanceof shd ? (shd) obj : null;
        if (shdVar == null) {
            shdVar = new shd();
        }
        shdVar.c = new fh3(this.G);
        return shdVar;
    }
}
