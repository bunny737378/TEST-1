package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bdd extends la3 {
    public String v;
    public /* synthetic */ Object w;
    public final /* synthetic */ hdd x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bdd(hdd hddVar, la3 la3Var) {
        super(la3Var);
        this.x = hddVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.a(null, null, this);
    }
}
