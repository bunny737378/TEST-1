package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class pwj extends la3 {
    public final /* synthetic */ ixj A;
    public int B;
    public zi8 v;
    public zi8 w;
    public Iterator x;
    public vtg y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pwj(ixj ixjVar, la3 la3Var) {
        super(la3Var);
        this.A = ixjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.n(null, this);
    }
}
