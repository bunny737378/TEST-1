package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class gk3 extends la3 {
    public int A;
    public jk3 v;
    public Iterator w;
    public rk3 x;
    public /* synthetic */ Object y;
    public final /* synthetic */ jk3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk3(jk3 jk3Var, la3 la3Var) {
        super(la3Var);
        this.z = jk3Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return jk3.g(this.z, null, this);
    }
}
