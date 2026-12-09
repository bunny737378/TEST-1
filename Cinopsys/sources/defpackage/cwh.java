package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cwh extends la3 {
    public String A;
    public List B;
    public int C;
    public /* synthetic */ Object D;
    public final /* synthetic */ gwh E;
    public int F;
    public String v;
    public Integer w;
    public p8i x;
    public List y;
    public p8i z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cwh(gwh gwhVar, la3 la3Var) {
        super(la3Var);
        this.E = gwhVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.r(0, this, null, null);
    }
}
