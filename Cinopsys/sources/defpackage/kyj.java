package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class kyj extends la3 {
    public int A;
    public long B;
    public /* synthetic */ Object C;
    public final /* synthetic */ lyj D;
    public int E;
    public Set v;
    public String w;
    public String x;
    public String y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kyj(lyj lyjVar, la3 la3Var) {
        super(la3Var);
        this.D = lyjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        Object objB = this.D.b(null, 0, null, null, null, this);
        return objB == jc3.q ? objB : new dcd(objB);
    }
}
