package defpackage;

import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vb9 extends la3 {
    public int A;
    public HashSet v;
    public List w;
    public v4a x;
    public /* synthetic */ Object y;
    public final /* synthetic */ cd9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb9(cd9 cd9Var, la3 la3Var) {
        super(la3Var);
        this.z = cd9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.b(null, null, this);
    }
}
