package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class y4g extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ eld w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y4g(eld eldVar, ja3 ja3Var) {
        super(ja3Var);
        this.w = eldVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(0, this);
    }
}
