package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class az0 implements du5 {
    public final /* synthetic */ fa0 q;

    public az0(fa0 fa0Var) {
        this.q = fa0Var;
    }

    @Override // defpackage.du5
    public final qt5 c() {
        return new fu5(2, this.q, fa0.class, "create", "create(Lcom/cinopsys/movieshows/core/common/Backend;Lkotlinx/coroutines/CoroutineScope;)Lcom/cinopsys/movieshows/di/BackendGraph;", 0);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof az0) {
            return c().equals(((du5) obj).c());
        }
        return false;
    }

    public final int hashCode() {
        return c().hashCode();
    }
}
