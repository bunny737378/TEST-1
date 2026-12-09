package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pvh extends la3 {
    public int A;
    public cte v;
    public List w;
    public ff9 x;
    public /* synthetic */ Object y;
    public final /* synthetic */ gwh z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pvh(gwh gwhVar, la3 la3Var) {
        super(la3Var);
        this.z = gwhVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.M(null, this);
    }
}
