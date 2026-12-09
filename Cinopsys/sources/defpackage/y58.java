package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class y58 extends la3 {
    public Object A;
    public /* synthetic */ Object B;
    public final /* synthetic */ u68 C;
    public int D;
    public vtg v;
    public z48 w;
    public Set x;
    public m4i y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y58(u68 u68Var, la3 la3Var) {
        super(la3Var);
        this.C = u68Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.b(null, null, null, this);
    }
}
