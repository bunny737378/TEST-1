package defpackage;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class d2j extends la3 {
    public int A;
    public int B;
    public /* synthetic */ Object C;
    public final /* synthetic */ v2j D;
    public int E;
    public String v;
    public Collection w;
    public Set x;
    public Object y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2j(v2j v2jVar, la3 la3Var) {
        super(la3Var);
        this.D = v2jVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.d(null, null, this);
    }
}
