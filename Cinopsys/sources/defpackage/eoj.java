package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eoj extends la3 {
    public vtg v;
    public long w;
    public /* synthetic */ Object x;
    public final /* synthetic */ poj y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eoj(poj pojVar, la3 la3Var) {
        super(la3Var);
        this.y = pojVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.e(null, this);
    }
}
