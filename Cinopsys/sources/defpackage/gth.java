package defpackage;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class gth extends la3 {
    public final /* synthetic */ hth A;
    public int B;
    public Set v;
    public Collection w;
    public long x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gth(hth hthVar, la3 la3Var) {
        super(la3Var);
        this.A = hthVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.c(null, this);
    }
}
