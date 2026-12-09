package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rrd extends la3 {
    public int v;
    public trd w;
    public /* synthetic */ Object x;
    public final /* synthetic */ trd y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rrd(trd trdVar, la3 la3Var) {
        super(la3Var);
        this.y = trdVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.e(0, this);
    }
}
