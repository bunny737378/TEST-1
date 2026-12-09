package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class wof extends la3 {
    public m1d v;
    public Iterator w;
    public /* synthetic */ Object x;
    public final /* synthetic */ xof y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wof(xof xofVar, la3 la3Var) {
        super(la3Var);
        this.y = xofVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.a(this);
    }
}
