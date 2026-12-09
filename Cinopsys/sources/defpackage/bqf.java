package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class bqf extends la3 {
    public final /* synthetic */ cqf A;
    public int B;
    public cte v;
    public ArrayList w;
    public String x;
    public Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bqf(cqf cqfVar, la3 la3Var) {
        super(la3Var);
        this.A = cqfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.a(null, null, this);
    }
}
