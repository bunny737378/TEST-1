package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xb2 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ hb2 w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb2(hb2 hb2Var, ja3 ja3Var) {
        super(ja3Var);
        this.w = hb2Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.a(false, this);
    }
}
