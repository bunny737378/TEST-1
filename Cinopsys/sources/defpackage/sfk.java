package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sfk implements us7, du5 {
    public final /* synthetic */ l13 q;

    public sfk(l13 l13Var) {
        this.q = l13Var;
    }

    @Override // defpackage.us7
    public final hy1 a(qs7 qs7Var) {
        return this.q.v(qs7Var);
    }

    @Override // defpackage.du5
    public final qt5 c() {
        return new fu5(1, this.q, l13.class, "scheduleFrameEndCallback", "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;", 0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof us7) && (obj instanceof du5)) {
            return c().equals(((du5) obj).c());
        }
        return false;
    }

    public final int hashCode() {
        return c().hashCode();
    }
}
