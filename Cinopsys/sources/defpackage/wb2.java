package defpackage;

import com.cinopsys.movieshows.CinopsysApp;

/* JADX INFO: loaded from: classes.dex */
public final class wb2 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ CinopsysApp w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb2(CinopsysApp cinopsysApp, la3 la3Var) {
        super(la3Var);
        this.w = cinopsysApp;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        int i = CinopsysApp.J;
        return this.w.e(this);
    }
}
