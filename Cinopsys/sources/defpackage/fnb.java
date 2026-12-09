package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fnb extends la3 {
    public Object v;
    public o1d w;
    public /* synthetic */ Object x;
    public final /* synthetic */ inb y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fnb(inb inbVar, la3 la3Var) {
        super(la3Var);
        this.y = inbVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.g(null, null, this);
    }
}
