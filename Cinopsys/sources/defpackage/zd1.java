package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zd1 extends la3 {
    public bjd v;
    public Iterator w;
    public /* synthetic */ Object x;
    public final /* synthetic */ ngd y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd1(ngd ngdVar, la3 la3Var) {
        super(la3Var);
        this.y = ngdVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.i(null, this);
    }
}
