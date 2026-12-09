package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tjg extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ ujg w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tjg(ujg ujgVar, bd1 bd1Var) {
        super(bd1Var);
        this.w = ujgVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.o(0L, null, this);
    }
}
