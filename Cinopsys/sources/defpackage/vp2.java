package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vp2 extends la3 {
    public final /* synthetic */ bq2 A;
    public int B;
    public List v;
    public String w;
    public String x;
    public Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vp2(bq2 bq2Var, la3 la3Var) {
        super(la3Var);
        this.A = bq2Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.c(this, null, null, null);
    }
}
