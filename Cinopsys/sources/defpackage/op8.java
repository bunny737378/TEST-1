package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class op8 extends la3 {
    public int A;
    public boolean v;
    public int w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ sp8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op8(sp8 sp8Var, la3 la3Var) {
        super(la3Var);
        this.z = sp8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.e(false, this);
    }
}
