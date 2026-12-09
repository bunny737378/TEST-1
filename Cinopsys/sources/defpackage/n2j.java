package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class n2j extends la3 {
    public int A;
    public ArrayList v;
    public Iterator w;
    public long x;
    public /* synthetic */ Object y;
    public final /* synthetic */ v2j z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2j(v2j v2jVar, la3 la3Var) {
        super(la3Var);
        this.z = v2jVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.p(null, this);
    }
}
