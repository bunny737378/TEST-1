package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class l09 extends la3 {
    public int A;
    public double B;
    public /* synthetic */ Object C;
    public final /* synthetic */ p09 D;
    public int E;
    public Iterator v;
    public t29 w;
    public String x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l09(p09 p09Var, la3 la3Var) {
        super(la3Var);
        this.D = p09Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.j(null, this);
    }
}
