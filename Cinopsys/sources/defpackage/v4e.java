package defpackage;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class v4e extends la3 {
    public int A;
    public wv0 v;
    public HashSet w;
    public HashSet x;
    public /* synthetic */ Object y;
    public final /* synthetic */ d5e z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4e(d5e d5eVar, la3 la3Var) {
        super(la3Var);
        this.z = d5eVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.h(null, this);
    }
}
