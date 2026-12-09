package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e1a extends la3 {
    public l7k v;
    public int w;
    public /* synthetic */ Object x;
    public final /* synthetic */ f1a y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1a(f1a f1aVar, la3 la3Var) {
        super(la3Var);
        this.y = f1aVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.z(null, 0, this);
    }
}
