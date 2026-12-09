package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p35 extends hyg {
    public final /* synthetic */ ohd e;
    public final /* synthetic */ q35 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p35(String str, ohd ohdVar, q35 q35Var) {
        super(str, true);
        this.e = ohdVar;
        this.f = q35Var;
    }

    @Override // defpackage.hyg
    public final long a() throws InterruptedException {
        nhd nhdVar;
        ohd ohdVar = this.e;
        try {
            nhdVar = ohdVar.d();
        } catch (Throwable th) {
            nhdVar = new nhd(ohdVar, th, 2);
        }
        q35 q35Var = this.f;
        if (!q35Var.v.contains(ohdVar)) {
            return -1L;
        }
        q35Var.w.put(nhdVar);
        return -1L;
    }
}
