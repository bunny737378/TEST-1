package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class g5l implements wnk {
    public final wnk q;

    public /* synthetic */ g5l(lo4 lo4Var) {
        b0l b0lVar = new b0l(lo4Var, (byte) 1);
        this.q = mmk.b(new g5l(mmk.b(new fsc(mmk.b(new y9e((Object) b0lVar, (Object) mmk.b(new b0l(b0lVar, (byte) 5)), (byte) 23)), mmk.b(new mxi((Object) b0lVar, (byte) 3)), b0lVar, (byte) 15))));
    }

    @Override // defpackage.wnk
    public final Object a() {
        g0l g0lVar = (g0l) this.q.a();
        if (g0lVar != null) {
            return g0lVar;
        }
        vbd.s("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    public g5l(wnk wnkVar) {
        this.q = wnkVar;
    }
}
