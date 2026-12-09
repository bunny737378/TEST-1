package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class udf extends la3 {
    public int A;
    public List v;
    public za8 w;
    public String x;
    public /* synthetic */ Object y;
    public final /* synthetic */ qef z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public udf(qef qefVar, la3 la3Var) {
        super(la3Var);
        this.z = qefVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.g(null, null, null, null, this);
    }
}
