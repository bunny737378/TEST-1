package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class eth extends la3 {
    public final /* synthetic */ hth A;
    public int B;
    public Iterator v;
    public int w;
    public int x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eth(hth hthVar, la3 la3Var) {
        super(la3Var);
        this.A = hthVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.a(null, this);
    }
}
