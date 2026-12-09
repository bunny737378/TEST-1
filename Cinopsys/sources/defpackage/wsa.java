package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wsa implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ tj2 t;

    public /* synthetic */ wsa(tj2 tj2Var, byte b) {
        this.q = b;
        this.t = tj2Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        woi woiVar = woi.a;
        tj2 tj2Var = this.t;
        switch (b) {
            case 0:
                tj2Var.e("profile_watchlist");
                break;
            case 1:
                tj2Var.e("profile_watched");
                break;
            case 2:
                tj2Var.e("profile_watch_history");
                break;
            case 3:
                tj2Var.e("profile_ratings");
                break;
            case 4:
                tj2Var.e("profile_your_lists");
                break;
            case 5:
                tj2Var.e("profile_liked_lists");
                break;
            case 6:
                tj2Var.e("profile_collection");
                break;
            case 7:
                tj2Var.e("profile_favourites");
                break;
            case 8:
                tj2Var.e("profile_comments");
                break;
            case 9:
                tj2Var.e("profile_friend_activity");
                break;
            case 10:
                tj2Var.e("profile_comments");
                break;
            case 11:
                tj2Var.e("profile_your_lists");
                break;
            case 12:
                tj2Var.e("profile_watched");
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                tj2Var.e("profile_favourites");
                break;
            case 14:
                tj2Var.e("profile_watch_history");
                break;
            case 15:
                tj2Var.e("profile_collection");
                break;
            case 16:
                tj2Var.e("profile_watchlist");
                break;
            case 17:
                tj2Var.e("profile_people");
                break;
            case 18:
                tj2Var.e("profile_notes");
                break;
            default:
                tj2Var.e("profile_achievements");
                break;
        }
        return woiVar;
    }
}
