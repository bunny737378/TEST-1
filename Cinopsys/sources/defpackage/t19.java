package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class t19 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ e29 B;
    public int C;
    public v09 v;
    public Iterator w;
    public List x;
    public e29 y;
    public v09 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t19(e29 e29Var, la3 la3Var) {
        super(la3Var);
        this.B = e29Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.q(null, this);
    }
}
