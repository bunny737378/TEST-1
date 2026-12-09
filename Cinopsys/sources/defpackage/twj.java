package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class twj extends la3 {
    public final /* synthetic */ ixj A;
    public int B;
    public List v;
    public zvj w;
    public List x;
    public cwj y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public twj(ixj ixjVar, la3 la3Var) {
        super(la3Var);
        this.A = ixjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.r(null, this);
    }
}
