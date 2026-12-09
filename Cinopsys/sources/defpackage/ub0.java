package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ub0 extends la3 {
    public ArrayList A;
    public /* synthetic */ Object B;
    public final /* synthetic */ wb0 C;
    public int D;
    public v4a v;
    public List w;
    public String x;
    public ArrayList y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub0(wb0 wb0Var, la3 la3Var) {
        super(la3Var);
        this.C = wb0Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.d(this);
    }
}
