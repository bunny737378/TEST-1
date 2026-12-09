package defpackage;

import java.util.Collection;

/* JADX INFO: loaded from: classes2.dex */
public final class p0b extends la3 {
    public tza v;
    public Collection w;
    public /* synthetic */ Object x;
    public final /* synthetic */ q0b y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0b(q0b q0bVar, la3 la3Var) {
        super(la3Var);
        this.y = q0bVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.v(this);
    }
}
