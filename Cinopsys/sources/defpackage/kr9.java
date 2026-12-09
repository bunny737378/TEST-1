package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class kr9 extends la3 {
    public int A;
    public v4a v;
    public Iterator w;
    public String x;
    public /* synthetic */ Object y;
    public final /* synthetic */ mr9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr9(mr9 mr9Var, la3 la3Var) {
        super(la3Var);
        this.z = mr9Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.a(this);
    }
}
