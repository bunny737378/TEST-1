package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class ms4 extends la3 {
    public int A;
    public bjd v;
    public Iterator w;
    public Object x;
    public /* synthetic */ Object y;
    public final /* synthetic */ pe8 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ms4(pe8 pe8Var, la3 la3Var) {
        super(la3Var);
        this.z = pe8Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.J(null, null, this);
    }
}
