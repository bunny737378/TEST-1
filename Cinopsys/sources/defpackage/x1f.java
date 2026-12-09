package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x1f extends rr9 implements h4b {
    public yk6 G;

    @Override // defpackage.h4b
    public final Object e(w04 w04Var, Object obj) {
        shd shdVar = obj instanceof shd ? (shd) obj : null;
        if (shdVar == null) {
            shdVar = new shd();
        }
        shdVar.c = new eh3(new zm(this.G));
        return shdVar;
    }
}
