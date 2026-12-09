package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class coj extends la3 {
    public vtg v;
    public Long w;
    public /* synthetic */ Object x;
    public final /* synthetic */ poj y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public coj(poj pojVar, la3 la3Var) {
        super(la3Var);
        this.y = pojVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.c(null, null, null, this);
    }
}
