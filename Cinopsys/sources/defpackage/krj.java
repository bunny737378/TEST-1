package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class krj extends la3 {
    public String v;
    public Iterator w;
    public /* synthetic */ Object x;
    public final /* synthetic */ mrj y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public krj(mrj mrjVar, la3 la3Var) {
        super(la3Var);
        this.y = mrjVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.h(this, null, null);
    }
}
