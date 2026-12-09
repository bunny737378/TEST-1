package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class abe extends la3 {
    public Context v;
    public /* synthetic */ Object w;
    public final /* synthetic */ bbe x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public abe(bbe bbeVar, la3 la3Var) {
        super(la3Var);
        this.x = bbeVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.w = obj;
        this.y |= Integer.MIN_VALUE;
        return this.x.c(null, null, this);
    }
}
