package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class nv8 extends la3 {
    public Iterator v;
    public /* synthetic */ Object w;
    public final /* synthetic */ gw8 x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv8(gw8 gw8Var, la3 la3Var) {
        super(la3Var);
        this.x = gw8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.f(null, null, this);
    }
}
