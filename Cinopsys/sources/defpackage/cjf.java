package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class cjf extends la3 {
    public int A;
    public ybe v;
    public Set w;
    public Set x;
    public /* synthetic */ Object y;
    public final /* synthetic */ gjf z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cjf(gjf gjfVar, la3 la3Var) {
        super(la3Var);
        this.z = gjfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.x(null, this);
    }
}
