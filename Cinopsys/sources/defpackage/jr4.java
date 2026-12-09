package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class jr4 extends la3 {
    public /* synthetic */ Object A;
    public final /* synthetic */ w1 B;
    public int C;
    public List v;
    public Map w;
    public Map x;
    public LinkedHashMap y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr4(w1 w1Var, la3 la3Var) {
        super(la3Var);
        this.B = w1Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.A = obj;
        this.C |= Integer.MIN_VALUE;
        return this.B.i0(null, false, this);
    }
}
