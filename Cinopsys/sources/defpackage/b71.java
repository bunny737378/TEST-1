package defpackage;

import com.cinopsys.movieshows.core.database.db.CinopsysDatabase;

/* JADX INFO: loaded from: classes2.dex */
public final class b71 extends la3 {
    public int A;
    public gc2 v;
    public CinopsysDatabase w;
    public wv0 x;
    public /* synthetic */ Object y;
    public final /* synthetic */ g71 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b71(g71 g71Var, la3 la3Var) {
        super(la3Var);
        this.z = g71Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.y = obj;
        this.A |= Integer.MIN_VALUE;
        return this.z.m(null, null, this);
    }
}
