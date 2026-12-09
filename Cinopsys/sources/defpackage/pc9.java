package defpackage;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class pc9 extends la3 {
    public int A;
    public Set v;
    public Collection w;
    public v4a x;
    public /* synthetic */ Object y;
    public final /* synthetic */ cd9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pc9(cd9 cd9Var, la3 la3Var) {
        super(la3Var);
        this.z = cd9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.p(null, null, this);
    }
}
