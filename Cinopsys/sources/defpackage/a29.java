package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class a29 extends la3 {
    public String v;
    public Iterator w;
    public /* synthetic */ Object x;
    public final /* synthetic */ e29 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a29(e29 e29Var, la3 la3Var) {
        super(la3Var);
        this.y = e29Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.y(this, null, null);
    }
}
