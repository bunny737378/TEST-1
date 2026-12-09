package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class x61 extends la3 {
    public final /* synthetic */ g71 A;
    public int B;
    public gc2 v;
    public w1j w;
    public Iterator x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x61(g71 g71Var, la3 la3Var) {
        super(la3Var);
        this.A = g71Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.k(null, null, this);
    }
}
