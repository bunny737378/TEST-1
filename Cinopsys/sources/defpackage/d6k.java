package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class d6k extends la3 {
    public int A;
    public Set v;
    public l6k w;
    public skg x;
    public /* synthetic */ Object y;
    public final /* synthetic */ l6k z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6k(l6k l6kVar, la3 la3Var) {
        super(la3Var);
        this.z = l6kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.r(null, this);
    }
}
