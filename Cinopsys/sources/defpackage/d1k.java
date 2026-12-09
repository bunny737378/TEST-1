package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class d1k extends la3 {
    public final /* synthetic */ h1k A;
    public int B;
    public String v;
    public Collection w;
    public Iterator x;
    public long y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1k(h1k h1kVar, la3 la3Var) {
        super(la3Var);
        this.A = h1kVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.z = obj;
        this.B |= Integer.MIN_VALUE;
        return this.A.d(null, this);
    }
}
