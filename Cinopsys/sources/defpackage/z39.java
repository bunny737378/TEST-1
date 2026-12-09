package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class z39 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ d49 B;
    public int C;
    public Long v;
    public String w;
    public String x;
    public ArrayList y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z39(d49 d49Var, la3 la3Var) {
        super(la3Var);
        this.B = d49Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.e(null, null, this);
    }
}
