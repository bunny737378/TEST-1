package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ddi extends la3 {
    public Set A;
    public kdi B;
    public /* synthetic */ Object C;
    public final /* synthetic */ kdi D;
    public int E;
    public j1d v;
    public Set w;
    public Set x;
    public gng y;
    public gug z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ddi(kdi kdiVar, la3 la3Var) {
        super(la3Var);
        this.D = kdiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.j(this);
    }
}
