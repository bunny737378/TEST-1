package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ky8 extends la3 {
    public int A;
    public List v;
    public List w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ my8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky8(my8 my8Var, la3 la3Var) {
        super(la3Var);
        this.z = my8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.f(null, this);
    }
}
