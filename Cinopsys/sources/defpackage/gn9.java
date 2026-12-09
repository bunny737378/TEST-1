package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class gn9 extends la3 {
    public String A;
    public p6b B;
    public int C;
    public /* synthetic */ Object D;
    public final /* synthetic */ hn9 E;
    public int F;
    public long v;
    public int w;
    public long x;
    public ut5 y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn9(hn9 hn9Var, la3 la3Var) {
        super(la3Var);
        this.E = hn9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.d(0L, 0L, null, this);
    }
}
