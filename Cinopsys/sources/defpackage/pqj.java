package defpackage;

import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class pqj extends la3 {
    public int A;
    public m1d v;
    public m1d w;
    public HashSet x;
    public /* synthetic */ Object y;
    public final /* synthetic */ xqj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pqj(xqj xqjVar, la3 la3Var) {
        super(la3Var);
        this.z = xqjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.j(this, null, false);
    }
}
