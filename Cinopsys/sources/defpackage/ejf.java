package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ejf extends la3 {
    public int A;
    public Set v;
    public Set w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ gjf z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ejf(gjf gjfVar, la3 la3Var) {
        super(la3Var);
        this.z = gjfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.z(null, this);
    }
}
