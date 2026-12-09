package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class umi extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ zmi w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public umi(zmi zmiVar, la3 la3Var) {
        super(la3Var);
        this.w = zmiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.c(this);
    }
}
