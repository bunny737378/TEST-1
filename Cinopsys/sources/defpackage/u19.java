package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class u19 extends la3 {
    public int A;
    public boolean B;
    public /* synthetic */ Object C;
    public final /* synthetic */ e29 D;
    public int E;
    public Iterator v;
    public vtg w;
    public n49 x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u19(e29 e29Var, la3 la3Var) {
        super(la3Var);
        this.D = e29Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.r(null, this);
    }
}
