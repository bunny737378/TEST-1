package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class y0i extends la3 {
    public long A;
    public /* synthetic */ Object B;
    public final /* synthetic */ f1i C;
    public int D;
    public String v;
    public AtomicInteger w;
    public l1i x;
    public long y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0i(f1i f1iVar, la3 la3Var) {
        super(la3Var);
        this.C = f1iVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.d(null, 0L, 0L, 0L, null, this);
    }
}
