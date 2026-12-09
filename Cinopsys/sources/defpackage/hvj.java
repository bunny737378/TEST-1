package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class hvj extends la3 {
    public long A;
    public /* synthetic */ Object B;
    public final /* synthetic */ wvj C;
    public int D;
    public Set v;
    public Set w;
    public String x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hvj(wvj wvjVar, la3 la3Var) {
        super(la3Var);
        this.C = wvjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.v(null, null, 0, 0, null, this);
    }
}
