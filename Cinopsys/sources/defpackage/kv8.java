package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class kv8 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ gw8 B;
    public int C;
    public vtg v;
    public String w;
    public nu8 x;
    public Iterator y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv8(gw8 gw8Var, la3 la3Var) {
        super(la3Var);
        this.B = gw8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.b(null, null, null, null, this);
    }
}
