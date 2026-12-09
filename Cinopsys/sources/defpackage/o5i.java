package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o5i extends la3 {
    public oei v;
    public /* synthetic */ Object w;
    public final /* synthetic */ p5i x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o5i(p5i p5iVar, la3 la3Var) {
        super(la3Var);
        this.x = p5iVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        Object objI = this.x.i(this);
        return objI == jc3.q ? objI : new dcd(objI);
    }
}
