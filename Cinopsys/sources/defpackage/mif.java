package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class mif extends la3 {
    public final /* synthetic */ gjf A;
    public int B;
    public Set v;
    public Set w;
    public Collection x;
    public Iterator y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mif(gjf gjfVar, la3 la3Var) {
        super(la3Var);
        this.A = gjfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.k(null, null, null, this);
    }
}
