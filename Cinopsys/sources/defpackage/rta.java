package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rta extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ fua w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rta(fua fuaVar, la3 la3Var) {
        super(la3Var);
        this.w = fuaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.k(this);
    }
}
