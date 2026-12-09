package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i78 extends qf7 implements gt5 {
    public final /* synthetic */ h78 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i78(h78 h78Var) {
        super(1);
        this.t = h78Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        this.t.cancel(false);
        return woi.a;
    }
}
