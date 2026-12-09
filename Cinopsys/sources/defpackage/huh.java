package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class huh extends la3 {
    public int A;
    public long v;
    public String w;
    public Iterator x;
    public /* synthetic */ Object y;
    public final /* synthetic */ wuh z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public huh(wuh wuhVar, la3 la3Var) {
        super(la3Var);
        this.z = wuhVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.c(0L, this);
    }
}
