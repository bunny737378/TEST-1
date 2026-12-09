package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class nua extends la3 {
    public final /* synthetic */ oua A;
    public int B;
    public wv0 v;
    public Iterator w;
    public oqi x;
    public ym9 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nua(oua ouaVar, la3 la3Var) {
        super(la3Var);
        this.A = ouaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.a(null, null, this);
    }
}
