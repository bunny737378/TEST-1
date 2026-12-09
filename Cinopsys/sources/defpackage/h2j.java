package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h2j extends la3 {
    public final /* synthetic */ v2j A;
    public int B;
    public String v;
    public String w;
    public int x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2j(v2j v2jVar, la3 la3Var) {
        super(la3Var);
        this.A = v2jVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.j(0, 0, this, null, null);
    }
}
