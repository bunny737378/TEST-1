package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class pyj extends la3 {
    public boolean A;
    public /* synthetic */ Object B;
    public final /* synthetic */ qyj C;
    public int D;
    public String v;
    public Set w;
    public String x;
    public List y;
    public ArrayList z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pyj(qyj qyjVar, la3 la3Var) {
        super(la3Var);
        this.C = qyjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.d(null, null, this);
    }
}
