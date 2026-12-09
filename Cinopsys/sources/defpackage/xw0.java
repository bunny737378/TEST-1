package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class xw0 {
    public static final ww0 a = new ww0(wv0.u, "Trakt", "trakt", "cinopsys_trakt_db", 4294916188L, 4293729316L, "https://trakt.tv", "https://cinopsysapp.com/auth/trakt");
    public static final ww0 b = new ww0(wv0.v, "Simkl", "simkl", "cinopsys_simkl_db", 4278245887L, 4280983022L, "https://simkl.com", "https://cinopsysapp.com/auth/simkl");
    public static final ww0 c = new ww0(wv0.w, "MDBList", "mdblist", "cinopsys_mdblist_db", 4282219197L, 4282219197L, "https://mdblist.com", "https://cinopsysapp.com/auth/mdblist");
    public static final ww0 d = new ww0(wv0.x, "WeTrakr", "wetrakr", "cinopsys_wetrakr_db", 4284967935L, 4284967935L, "https://wetrakr.com", "https://cinopsysapp.com/auth/wetrakr");

    public static final ww0 a(wv0 wv0Var) {
        wv0Var.getClass();
        int iOrdinal = wv0Var.ordinal();
        if (iOrdinal == 0) {
            return a;
        }
        if (iOrdinal == 1) {
            return b;
        }
        if (iOrdinal == 2) {
            return c;
        }
        if (iOrdinal == 3) {
            return d;
        }
        qp3.c();
        return null;
    }
}
