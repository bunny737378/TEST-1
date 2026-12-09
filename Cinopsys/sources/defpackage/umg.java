package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class umg extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ vmg B;
    public int C;
    public vmg v;
    public dtg w;
    public smg x;
    public smg y;
    public smg z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public umg(vmg vmgVar, la3 la3Var) {
        super(la3Var);
        this.B = vmgVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return vmg.q(this.B, this);
    }
}
