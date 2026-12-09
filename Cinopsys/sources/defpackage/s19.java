package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class s19 extends la3 {
    public v09 A;
    public /* synthetic */ Object B;
    public final /* synthetic */ e29 C;
    public int D;
    public v09 v;
    public Iterator w;
    public List x;
    public m99 y;
    public e29 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s19(e29 e29Var, la3 la3Var) {
        super(la3Var);
        this.C = e29Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.B = obj;
        this.D |= Integer.MIN_VALUE;
        return this.C.p(null, this);
    }
}
