package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class g59 extends la3 {
    public int A;
    public /* synthetic */ Object B;
    public final /* synthetic */ i59 C;
    public int D;
    public l2d v;
    public ut5 w;
    public ArrayList x;
    public o1d y;
    public ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g59(i59 i59Var, la3 la3Var) {
        super(la3Var);
        this.C = i59Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        Serializable serializableQ = this.C.q(null, null, this);
        return serializableQ == jc3.q ? serializableQ : new dcd(serializableQ);
    }
}
