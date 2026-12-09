package defpackage;

import com.cinopsys.movieshows.core.database.db.CinopsysDatabase;

/* JADX INFO: loaded from: classes2.dex */
public final class w61 extends la3 {
    public gc2 v;
    public CinopsysDatabase w;
    public /* synthetic */ Object x;
    public final /* synthetic */ g71 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w61(g71 g71Var, la3 la3Var) {
        super(la3Var);
        this.y = g71Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.j(null, null, this);
    }
}
