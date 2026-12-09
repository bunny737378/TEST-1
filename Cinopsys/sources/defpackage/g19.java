package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class g19 extends la3 {
    public int A;
    public de6 v;
    public List w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ e29 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g19(e29 e29Var, la3 la3Var) {
        super(la3Var);
        this.z = e29Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.b(this, null, null);
    }
}
