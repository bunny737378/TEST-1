package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ahb extends la3 {
    public int v;
    public /* synthetic */ Object w;
    public final /* synthetic */ ehb x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahb(ehb ehbVar, la3 la3Var) {
        super(la3Var);
        this.x = ehbVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.b(0, this, null);
    }
}
