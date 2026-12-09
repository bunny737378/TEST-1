package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class e45 extends la3 {
    public m45 v;
    public Iterator w;
    public /* synthetic */ Object x;
    public final /* synthetic */ m45 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e45(m45 m45Var, la3 la3Var) {
        super(la3Var);
        this.y = m45Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return m45.k(this.y, null, this);
    }
}
