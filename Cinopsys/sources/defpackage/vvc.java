package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class vvc extends la3 {
    public final /* synthetic */ lxc A;
    public int B;
    public String v;
    public Set w;
    public int x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vvc(lxc lxcVar, la3 la3Var) {
        super(la3Var);
        this.A = lxcVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.k(null, 0, 0, null, this);
    }
}
