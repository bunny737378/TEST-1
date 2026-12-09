package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class goj extends la3 {
    public final /* synthetic */ poj A;
    public int B;
    public vtg v;
    public String w;
    public boolean x;
    public long y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public goj(poj pojVar, la3 la3Var) {
        super(la3Var);
        this.A = pojVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.g(null, false, this);
    }
}
