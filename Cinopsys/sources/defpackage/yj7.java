package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yj7 extends rr9 implements h4b {
    public float G;
    public boolean H;

    @Override // defpackage.h4b
    public final Object e(w04 w04Var, Object obj) {
        shd shdVar = obj instanceof shd ? (shd) obj : null;
        if (shdVar == null) {
            shdVar = new shd();
        }
        shdVar.a = this.G;
        shdVar.b = this.H;
        return shdVar;
    }
}
