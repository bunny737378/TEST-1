package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class obj extends la3 {
    public int A;
    public h3k v;
    public String w;
    public Throwable x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ubj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public obj(ubj ubjVar, la3 la3Var) {
        super(la3Var);
        this.z = ubjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.g(null, this);
    }
}
