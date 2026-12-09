package defpackage;

import com.cinopsys.movieshows.core.database.db.CinopsysDatabase;

/* JADX INFO: loaded from: classes.dex */
public final class vw0 implements jgc {
    public final /* synthetic */ byte q;
    public ne4 t;

    public /* synthetic */ vw0(ne4 ne4Var, byte b) {
        this.q = b;
        this.t = ne4Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        switch (this.q) {
            case 0:
                CinopsysDatabase cinopsysDatabase = (CinopsysDatabase) this.t.getValue();
                cinopsysDatabase.getClass();
                return cinopsysDatabase;
            case 1:
                CinopsysDatabase cinopsysDatabase2 = (CinopsysDatabase) this.t.getValue();
                cinopsysDatabase2.getClass();
                return cinopsysDatabase2;
            case 2:
                CinopsysDatabase cinopsysDatabase3 = (CinopsysDatabase) this.t.getValue();
                cinopsysDatabase3.getClass();
                return cinopsysDatabase3;
            case 3:
                CinopsysDatabase cinopsysDatabase4 = (CinopsysDatabase) this.t.getValue();
                cinopsysDatabase4.getClass();
                return cinopsysDatabase4;
            case 4:
                mi4 mi4Var = (mi4) this.t.getValue();
                mi4Var.getClass();
                return new b41(mi4Var);
            case 5:
                bzc bzcVar = (bzc) this.t.getValue();
                bzcVar.getClass();
                return new vgl((Object) bzcVar, (byte) 5);
            case 6:
                rj2 rj2Var = (rj2) this.t.getValue();
                rj2Var.getClass();
                return new tj2(rj2Var);
            case 7:
                ne4 ne4Var = this.t;
                if (ne4Var != null) {
                    return ne4Var.getValue();
                }
                ds.r("Backing delegate was never set!");
                return null;
            case 8:
                s24 s24Var = (s24) this.t.getValue();
                s24Var.getClass();
                return new m24(s24Var);
            case 9:
                y90 y90Var = (y90) this.t.getValue();
                y90Var.getClass();
                pe8 pe8Var = new pe8();
                pe8Var.q = y90Var;
                pe8Var.t = y90Var.c;
                return pe8Var;
            case 10:
                gx5 gx5Var = (gx5) this.t.getValue();
                gx5Var.getClass();
                return new cx5(gx5Var);
            case 11:
                dba dbaVar = (dba) this.t.getValue();
                dbaVar.getClass();
                return new gba(dbaVar);
            case 12:
                nuc nucVar = (nuc) this.t.getValue();
                nucVar.getClass();
                return new puc(nucVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                s24 s24Var2 = (s24) this.t.getValue();
                s24Var2.getClass();
                return new u6d(s24Var2);
            case 14:
                l0f l0fVar = (l0f) this.t.getValue();
                l0fVar.getClass();
                return new s0e(l0fVar);
            case 15:
                i3g i3gVar = (i3g) this.t.getValue();
                i3gVar.getClass();
                return new y2g(i3gVar);
            default:
                ce5 ce5Var = (ce5) this.t.getValue();
                ce5Var.getClass();
                return new adh(ce5Var);
        }
    }

    public /* synthetic */ vw0() {
        this.q = (byte) 7;
    }
}
