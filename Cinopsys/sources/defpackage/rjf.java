package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class rjf extends la3 {
    public final /* synthetic */ jkf A;
    public int B;
    public Iterator v;
    public vtg w;
    public int x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rjf(jkf jkfVar, la3 la3Var) {
        super(la3Var);
        this.A = jkfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.k(null, this);
    }
}
