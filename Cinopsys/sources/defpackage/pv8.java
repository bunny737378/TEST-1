package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pv8 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ gw8 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pv8(gw8 gw8Var, la3 la3Var) {
        super(la3Var);
        this.w = gw8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.h(this, null, null, false);
    }
}
