package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class s61 extends la3 {
    public boolean A;
    public /* synthetic */ Object B;
    public final /* synthetic */ g71 C;
    public int D;
    public gc2 v;
    public wu4 w;
    public Iterator x;
    public ft4 y;
    public lv4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s61(g71 g71Var, la3 la3Var) {
        super(la3Var);
        this.C = g71Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.f(null, null, this);
    }
}
