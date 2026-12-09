package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hha extends la3 {
    public o37 v;
    public boolean w;
    public /* synthetic */ Object x;
    public final /* synthetic */ jha y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hha(jha jhaVar, la3 la3Var) {
        super(la3Var);
        this.y = jhaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.b(null, false, this);
    }
}
