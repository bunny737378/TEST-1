package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p4j extends la3 {
    public final /* synthetic */ w6j A;
    public int B;
    public boolean v;
    public Integer w;
    public Integer x;
    public String y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4j(w6j w6jVar, la3 la3Var) {
        super(la3Var);
        this.A = w6jVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.i(false, null, null, null, null, this);
    }
}
