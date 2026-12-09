package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f5i extends la3 {
    public p5i v;
    public int w;
    public /* synthetic */ Object x;
    public final /* synthetic */ p5i y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5i(p5i p5iVar, la3 la3Var) {
        super(la3Var);
        this.y = p5iVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.d(null, null, false, 0, 0, this);
    }
}
