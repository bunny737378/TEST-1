package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mbi extends la3 {
    public boolean A;
    public /* synthetic */ Object B;
    public final /* synthetic */ obi C;
    public int D;
    public Integer v;
    public List w;
    public String x;
    public List y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mbi(obi obiVar, la3 la3Var) {
        super(la3Var);
        this.C = obiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.B(0, this, null, null, null);
    }
}
