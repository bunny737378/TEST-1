package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class iua extends la3 {
    public Iterator A;
    public /* synthetic */ Object B;
    public final /* synthetic */ mua C;
    public int D;
    public wv0 v;
    public ym9 w;
    public String x;
    public Collection y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iua(mua muaVar, la3 la3Var) {
        super(la3Var);
        this.C = muaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.b(null, null, this);
    }
}
