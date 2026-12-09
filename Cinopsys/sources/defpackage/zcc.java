package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zcc extends la3 {
    public String v;
    public boolean w;
    public /* synthetic */ Object x;
    public final /* synthetic */ yec y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zcc(yec yecVar, la3 la3Var) {
        super(la3Var);
        this.y = yecVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.q(null, 0, 0, false, this);
    }
}
