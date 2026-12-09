package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class esj extends la3 {
    public long A;
    public long B;
    public int C;
    public /* synthetic */ Object D;
    public final /* synthetic */ etj E;
    public int F;
    public boolean v;
    public vt5 w;
    public List x;
    public smg y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public esj(etj etjVar, la3 la3Var) {
        super(la3Var);
        this.E = etjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.e(false, null, this);
    }
}
