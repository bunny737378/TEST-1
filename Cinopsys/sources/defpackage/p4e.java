package defpackage;

import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class p4e extends la3 {
    public int A;
    public /* synthetic */ Object B;
    public final /* synthetic */ d5e C;
    public int D;
    public x1j v;
    public HashSet w;
    public String x;
    public boolean y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4e(d5e d5eVar, la3 la3Var) {
        super(la3Var);
        this.C = d5eVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.d(null, null, null, false, this);
    }
}
