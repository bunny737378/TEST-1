package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class djf extends la3 {
    public ybe v;
    public Set w;
    public /* synthetic */ Object x;
    public final /* synthetic */ gjf y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public djf(gjf gjfVar, la3 la3Var) {
        super(la3Var);
        this.y = gjfVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.y(null, this);
    }
}
