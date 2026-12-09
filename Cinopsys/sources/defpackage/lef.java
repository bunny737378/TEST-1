package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class lef extends la3 {
    public final /* synthetic */ qef A;
    public int B;
    public um4 v;
    public qef w;
    public Iterator x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lef(qef qefVar, la3 la3Var) {
        super(la3Var);
        this.A = qefVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.C(null, null, false, null, this);
    }
}
