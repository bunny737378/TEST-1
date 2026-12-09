package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class enb extends la3 {
    public boolean v;
    public t4a w;
    public /* synthetic */ Object x;
    public final /* synthetic */ inb y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public enb(inb inbVar, la3 la3Var) {
        super(la3Var);
        this.y = inbVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.f(false, this);
    }
}
