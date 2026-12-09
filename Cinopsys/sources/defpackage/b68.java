package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class b68 extends la3 {
    public String v;
    public Iterator w;
    public /* synthetic */ Object x;
    public final /* synthetic */ u68 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b68(u68 u68Var, la3 la3Var) {
        super(la3Var);
        this.y = u68Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.f(this, null, null);
    }
}
