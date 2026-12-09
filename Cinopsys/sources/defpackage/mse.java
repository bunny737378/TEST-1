package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mse extends la3 {
    public int A;
    public ate v;
    public List w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ate z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mse(ate ateVar, la3 la3Var) {
        super(la3Var);
        this.z = ateVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return ate.G(this.z, null, this);
    }
}
