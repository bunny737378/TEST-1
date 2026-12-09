package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class t8f extends la3 {
    public byte A;
    public /* synthetic */ Object B;
    public final /* synthetic */ x8f C;
    public int D;
    public ew1 v;
    public rc5 w;
    public ea8 x;
    public ea8 y;
    public List z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8f(x8f x8fVar, la3 la3Var) {
        super(la3Var);
        this.C = x8fVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.d(null, null, 0, null, this);
    }
}
