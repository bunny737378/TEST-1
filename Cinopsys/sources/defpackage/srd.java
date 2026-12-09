package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class srd extends la3 {
    public int v;
    public /* synthetic */ Object w;
    public final /* synthetic */ trd x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public srd(trd trdVar, la3 la3Var) {
        super(la3Var);
        this.x = trdVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.g(0, this);
    }
}
