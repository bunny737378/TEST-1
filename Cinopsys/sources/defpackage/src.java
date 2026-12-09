package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class src {
    public abstract String a();

    public abstract Double b();

    public abstract String c();

    public abstract int d();

    public abstract Double e();

    public abstract String f();

    public abstract String g();

    public abstract Double h();

    public abstract bsc i();

    public final String j() {
        if (this instanceof orc) {
            orc orcVar = (orc) this;
            return cg5.n("movie_", orcVar.c, "_", orcVar.b);
        }
        if (this instanceof qrc) {
            qrc qrcVar = (qrc) this;
            return cg5.n("show_", qrcVar.c, "_", qrcVar.b);
        }
        if (this instanceof prc) {
            prc prcVar = (prc) this;
            StringBuilder sbN = b3.n("season_", prcVar.d, prcVar.c, "_", "_");
            sbN.append(prcVar.b);
            return sbN.toString();
        }
        if (!(this instanceof nrc)) {
            qp3.c();
            return null;
        }
        nrc nrcVar = (nrc) this;
        StringBuilder sbN2 = b3.n("episode_", nrcVar.d, nrcVar.c, "_", "_");
        sbN2.append(nrcVar.e);
        sbN2.append("_");
        sbN2.append(nrcVar.b);
        return sbN2.toString();
    }
}
