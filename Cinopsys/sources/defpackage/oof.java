package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class oof extends la3 {
    public int A;
    public qhf v;
    public Iterator w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ rof z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oof(rof rofVar, la3 la3Var) {
        super(la3Var);
        this.z = rofVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.w(null, false, this);
    }
}
