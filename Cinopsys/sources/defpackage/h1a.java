package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class h1a extends la3 {
    public Context v;
    public /* synthetic */ Object w;
    public final /* synthetic */ i1a x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1a(i1a i1aVar, la3 la3Var) {
        super(la3Var);
        this.x = i1aVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.A(null, 0, this);
    }
}
