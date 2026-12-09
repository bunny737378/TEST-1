package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class img extends la3 {
    public int A;
    public vtg v;
    public boolean w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ kmg z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public img(kmg kmgVar, la3 la3Var) {
        super(la3Var);
        this.z = kmgVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.q(null, this);
    }
}
