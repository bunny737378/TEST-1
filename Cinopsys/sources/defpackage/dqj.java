package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class dqj extends la3 {
    public long A;
    public /* synthetic */ Object B;
    public final /* synthetic */ gqj C;
    public int D;
    public Set v;
    public gpj w;
    public Iterator x;
    public boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqj(gqj gqjVar, la3 la3Var) {
        super(la3Var);
        this.C = gqjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.u(null, false, null, false, this);
    }
}
