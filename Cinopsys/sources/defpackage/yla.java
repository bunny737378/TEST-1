package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class yla extends la3 {
    public Object A;
    public int B;
    public /* synthetic */ Object C;
    public final /* synthetic */ nma D;
    public int E;
    public String v;
    public List w;
    public List x;
    public List y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yla(nma nmaVar, la3 la3Var) {
        super(la3Var);
        this.D = nmaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.C = obj;
        this.E |= Integer.MIN_VALUE;
        return this.D.b(this, null, null);
    }
}
