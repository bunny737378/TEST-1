package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class gs0 extends la3 {
    public int A;
    public String v;
    public List w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ is0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs0(is0 is0Var, la3 la3Var) {
        super(la3Var);
        this.z = is0Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.e(null, null, null, this);
    }
}
