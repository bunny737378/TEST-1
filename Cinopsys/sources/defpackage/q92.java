package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class q92 extends la3 {
    public int v;
    public Set w;
    public /* synthetic */ Object x;
    public final /* synthetic */ r92 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q92(r92 r92Var, la3 la3Var) {
        super(la3Var);
        this.y = r92Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.e(0, this);
    }
}
