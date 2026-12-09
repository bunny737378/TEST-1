package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class k09 extends la3 {
    public boolean A;
    public /* synthetic */ Object B;
    public final /* synthetic */ p09 C;
    public int D;
    public w1 v;
    public Iterator w;
    public String x;
    public List y;
    public Iterator z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k09(p09 p09Var, la3 la3Var) {
        super(la3Var);
        this.C = p09Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.i(null, false, this);
    }
}
