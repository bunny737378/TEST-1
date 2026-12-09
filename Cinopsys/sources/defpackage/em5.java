package defpackage;

import com.cinopsys.movieshows.data.worker.FollowedPeopleBirthdayWorker;

/* JADX INFO: loaded from: classes.dex */
public final class em5 extends la3 {
    public /* synthetic */ Object v;
    public final /* synthetic */ FollowedPeopleBirthdayWorker w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em5(FollowedPeopleBirthdayWorker followedPeopleBirthdayWorker, la3 la3Var) {
        super(la3Var);
        this.w = followedPeopleBirthdayWorker;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return this.w.c(this);
    }
}
