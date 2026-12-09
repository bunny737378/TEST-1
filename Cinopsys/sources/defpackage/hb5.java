package defpackage;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class hb5 extends la3 {
    public final /* synthetic */ ib5 A;
    public int B;
    public lp3 v;
    public v4a w;
    public File x;
    public xb5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb5(ib5 ib5Var, la3 la3Var) {
        super(la3Var);
        this.A = ib5Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.b(null, this);
    }
}
