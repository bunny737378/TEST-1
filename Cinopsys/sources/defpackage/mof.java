package defpackage;

import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class mof extends la3 {
    public LinkedHashSet A;
    public LinkedHashSet B;
    public boolean C;
    public /* synthetic */ Object D;
    public final /* synthetic */ rof E;
    public int F;
    public m1d v;
    public m1d w;
    public LinkedHashSet x;
    public LinkedHashSet y;
    public LinkedHashSet z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mof(rof rofVar, la3 la3Var) {
        super(la3Var);
        this.E = rofVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.D = obj;
        this.F |= Integer.MIN_VALUE;
        return this.E.v(null, false, null, this);
    }
}
