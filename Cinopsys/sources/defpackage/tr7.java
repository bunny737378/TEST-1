package defpackage;

import com.cinopsys.movieshows.core.database.db.CinopsysDatabase;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class tr7 extends la3 {
    public CinopsysDatabase v;
    public List w;
    public /* synthetic */ Object x;
    public final /* synthetic */ ur7 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr7(ur7 ur7Var, la3 la3Var) {
        super(la3Var);
        this.y = ur7Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.x = obj;
        this.z |= Integer.MIN_VALUE;
        return this.y.a(null, this);
    }
}
