package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wo8 extends la3 {
    public int A;
    public String v;
    public ep8 w;
    public int x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ep8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo8(ep8 ep8Var, la3 la3Var) {
        super(la3Var);
        this.z = ep8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.r(0, this, null, null);
    }
}
