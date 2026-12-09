package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class xif extends la3 {
    public Object A;
    public mv9 B;
    public Object C;
    public /* synthetic */ Object D;
    public final /* synthetic */ gjf E;
    public int F;
    public Set v;
    public Collection w;
    public Set x;
    public List y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xif(gjf gjfVar, la3 la3Var) {
        super(la3Var);
        this.E = gjfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.t(null, this);
    }
}
