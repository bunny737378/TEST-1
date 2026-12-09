package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ild extends la3 {
    public int v;
    public /* synthetic */ Object w;
    public final /* synthetic */ jld x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ild(jld jldVar, la3 la3Var) {
        super(la3Var);
        this.x = jldVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.f(null, 0, this);
    }
}
