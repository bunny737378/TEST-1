package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class bb8 extends la3 {
    public final /* synthetic */ ob8 A;
    public int B;
    public ob8 v;
    public String w;
    public Iterator x;
    public int y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb8(ob8 ob8Var, la3 la3Var) {
        super(la3Var);
        this.A = ob8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return ob8.h(this.A, null, null, this);
    }
}
