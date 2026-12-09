package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class q09 extends la3 {
    public final /* synthetic */ v70 A;
    public int B;
    public List v;
    public Iterator w;
    public String x;
    public Iterator y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q09(v70 v70Var, la3 la3Var) {
        super(la3Var);
        this.A = v70Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.k(null, this);
    }
}
