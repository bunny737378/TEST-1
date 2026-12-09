package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class yt4 extends la3 {
    public wu4 v;
    public Iterator w;
    public /* synthetic */ Object x;
    public final /* synthetic */ wu4 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yt4(wu4 wu4Var, la3 la3Var) {
        super(la3Var);
        this.y = wu4Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return wu4.t(this.y, null, this);
    }
}
