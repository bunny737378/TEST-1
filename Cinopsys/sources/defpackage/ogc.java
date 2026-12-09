package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ogc extends la3 {
    public String v;
    public pbd w;
    public /* synthetic */ Object x;
    public final /* synthetic */ pgc y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ogc(pgc pgcVar, la3 la3Var) {
        super(la3Var);
        this.y = pgcVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.b(null, this);
    }
}
