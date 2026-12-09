package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class dw8 extends la3 {
    public String v;
    public Iterator w;
    public /* synthetic */ Object x;
    public final /* synthetic */ gw8 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw8(gw8 gw8Var, la3 la3Var) {
        super(la3Var);
        this.y = gw8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.x(this, null, null);
    }
}
