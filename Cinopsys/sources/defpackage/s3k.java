package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s3k extends la3 {
    public int v;
    public int w;
    public /* synthetic */ Object x;
    public final /* synthetic */ b4k y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3k(b4k b4kVar, la3 la3Var) {
        super(la3Var);
        this.y = b4kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.b(0, 0, this, null);
    }
}
