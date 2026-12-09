package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class kea extends la3 {
    public final /* synthetic */ kfa A;
    public int B;
    public w73 v;
    public Iterator w;
    public String x;
    public kfa y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kea(kfa kfaVar, la3 la3Var) {
        super(la3Var);
        this.A = kfaVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.a(null, this);
    }
}
