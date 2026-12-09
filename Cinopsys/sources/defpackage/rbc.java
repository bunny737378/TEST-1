package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class rbc extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rbc(String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
    }

    private final Object A(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("UPDATE seasons SET last_watched_at = ? WHERE show_backend_id = ?");
        try {
            jjdVarF0.j(1);
            jjdVarF0.A(2, this.y);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object B(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT EXISTS(SELECT 1 FROM seed_ledger WHERE rejected = 0 AND ledger_key = ?)");
        try {
            jjdVarF0.A(1, this.y);
            boolean z = false;
            if (jjdVarF0.Z()) {
                z = ((int) jjdVarF0.getLong(0)) != 0;
            }
            return Boolean.valueOf(z);
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object C(Object obj) throws Exception {
        String str = this.y;
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("UPDATE shows SET user_rating = NULL, user_rating_precise = NULL, rated_at = NULL, rating_remote_confirmed = 0 WHERE backend_id = ? AND NOT EXISTS (SELECT 1 FROM sync_queue q WHERE q.backend_id = ? AND q.media_type = 'SHOW' AND q.operation_type IN ('ADD_RATING', 'REMOVE_RATING') AND COALESCE(q.last_error, '') != 'error_wetrakr_refused')");
        try {
            jjdVarF0.A(1, str);
            jjdVarF0.A(2, str);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object E(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("UPDATE shows SET completed_episodes = MAX(COALESCE(completed_episodes, 0) - 1, 0) WHERE backend_id = ?");
        try {
            jjdVarF0.A(1, this.y);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object F(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("UPDATE shows SET specials_completed = MAX(COALESCE(specials_completed, 0) - 1, 0) WHERE backend_id = ?");
        try {
            jjdVarF0.A(1, this.y);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object G(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT airs_timezone FROM shows WHERE backend_id = ?");
        try {
            jjdVarF0.A(1, this.y);
            String strL = null;
            if (jjdVarF0.Z() && !jjdVarF0.isNull(0)) {
                strL = jjdVarF0.L(0);
            }
            return strL;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object z(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT season_number,\n               COALESCE(aired_episodes, 0) as aired_episodes,\n               COALESCE(completed_episodes, 0) as completed_episodes,\n               user_rating,\n               user_rating_precise\n        FROM seasons\n        WHERE show_backend_id = ?\n        ORDER BY season_number\n    ");
        try {
            jjdVarF0.A(1, this.y);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                int i = (int) jjdVarF0.getLong(0);
                int i2 = (int) jjdVarF0.getLong(1);
                int i3 = (int) jjdVarF0.getLong(2);
                Double d = null;
                Integer num = jjdVarF0.isNull(3) ? null : new Integer((int) jjdVarF0.getLong(3));
                if (!jjdVarF0.isNull(4)) {
                    d = new Double(jjdVarF0.getDouble(4));
                }
                arrayList.add(new yzd(i, i2, i3, num, d));
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((rbc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((rbc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 2:
                ((rbc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 3:
                ((rbc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 4:
                ((rbc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 5:
                ((rbc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 6:
                return ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 7:
                return ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 8:
                ((rbc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 9:
                ((rbc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 10:
                ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 11:
                return ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 12:
                ((rbc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((rbc) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 14:
                ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 15:
                ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 16:
                ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 17:
                return ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 18:
                return ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 19:
                return ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 20:
                return ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 21:
                ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 22:
                ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 23:
                return ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 24:
                ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 25:
                ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 26:
                ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 27:
                ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 28:
                return ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                return ((rbc) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                rbc rbcVar = new rbc(this.y, ja3Var, (byte) 0);
                rbcVar.x = obj;
                return rbcVar;
            case 1:
                rbc rbcVar2 = new rbc(this.y, ja3Var, (byte) 1);
                rbcVar2.x = obj;
                return rbcVar2;
            case 2:
                rbc rbcVar3 = new rbc(this.y, ja3Var, (byte) 2);
                rbcVar3.x = obj;
                return rbcVar3;
            case 3:
                rbc rbcVar4 = new rbc(this.y, ja3Var, (byte) 3);
                rbcVar4.x = obj;
                return rbcVar4;
            case 4:
                rbc rbcVar5 = new rbc(this.y, ja3Var, (byte) 4);
                rbcVar5.x = obj;
                return rbcVar5;
            case 5:
                rbc rbcVar6 = new rbc(this.y, ja3Var, (byte) 5);
                rbcVar6.x = obj;
                return rbcVar6;
            case 6:
                rbc rbcVar7 = new rbc(this.y, ja3Var, (byte) 6);
                rbcVar7.x = obj;
                return rbcVar7;
            case 7:
                rbc rbcVar8 = new rbc(this.y, ja3Var, (byte) 7);
                rbcVar8.x = obj;
                return rbcVar8;
            case 8:
                rbc rbcVar9 = new rbc(this.y, ja3Var, (byte) 8);
                rbcVar9.x = obj;
                return rbcVar9;
            case 9:
                rbc rbcVar10 = new rbc(this.y, ja3Var, (byte) 9);
                rbcVar10.x = obj;
                return rbcVar10;
            case 10:
                rbc rbcVar11 = new rbc(this.y, ja3Var, (byte) 10);
                rbcVar11.x = obj;
                return rbcVar11;
            case 11:
                rbc rbcVar12 = new rbc(this.y, ja3Var, (byte) 11);
                rbcVar12.x = obj;
                return rbcVar12;
            case 12:
                rbc rbcVar13 = new rbc(this.y, ja3Var, (byte) 12);
                rbcVar13.x = obj;
                return rbcVar13;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                rbc rbcVar14 = new rbc(this.y, ja3Var, (byte) 13);
                rbcVar14.x = obj;
                return rbcVar14;
            case 14:
                rbc rbcVar15 = new rbc(this.y, ja3Var, (byte) 14);
                rbcVar15.x = obj;
                return rbcVar15;
            case 15:
                rbc rbcVar16 = new rbc(this.y, ja3Var, (byte) 15);
                rbcVar16.x = obj;
                return rbcVar16;
            case 16:
                rbc rbcVar17 = new rbc(this.y, ja3Var, (byte) 16);
                rbcVar17.x = obj;
                return rbcVar17;
            case 17:
                rbc rbcVar18 = new rbc(this.y, ja3Var, (byte) 17);
                rbcVar18.x = obj;
                return rbcVar18;
            case 18:
                rbc rbcVar19 = new rbc(this.y, ja3Var, (byte) 18);
                rbcVar19.x = obj;
                return rbcVar19;
            case 19:
                rbc rbcVar20 = new rbc(this.y, ja3Var, (byte) 19);
                rbcVar20.x = obj;
                return rbcVar20;
            case 20:
                rbc rbcVar21 = new rbc(this.y, ja3Var, (byte) 20);
                rbcVar21.x = obj;
                return rbcVar21;
            case 21:
                rbc rbcVar22 = new rbc(this.y, ja3Var, (byte) 21);
                rbcVar22.x = obj;
                return rbcVar22;
            case 22:
                rbc rbcVar23 = new rbc(this.y, ja3Var, (byte) 22);
                rbcVar23.x = obj;
                return rbcVar23;
            case 23:
                rbc rbcVar24 = new rbc(this.y, ja3Var, (byte) 23);
                rbcVar24.x = obj;
                return rbcVar24;
            case 24:
                rbc rbcVar25 = new rbc(this.y, ja3Var, (byte) 24);
                rbcVar25.x = obj;
                return rbcVar25;
            case 25:
                rbc rbcVar26 = new rbc(this.y, ja3Var, (byte) 25);
                rbcVar26.x = obj;
                return rbcVar26;
            case 26:
                rbc rbcVar27 = new rbc(this.y, ja3Var, (byte) 26);
                rbcVar27.x = obj;
                return rbcVar27;
            case 27:
                rbc rbcVar28 = new rbc(this.y, ja3Var, (byte) 27);
                rbcVar28.x = obj;
                return rbcVar28;
            case 28:
                rbc rbcVar29 = new rbc(this.y, ja3Var, (byte) 28);
                rbcVar29.x = obj;
                return rbcVar29;
            default:
                rbc rbcVar30 = new rbc(this.y, ja3Var, (byte) 29);
                rbcVar30.x = obj;
                return rbcVar30;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v11, types: [mp4] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r38v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r71v0, types: [java.lang.String] */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        ArrayList arrayList;
        ?? arrayList2;
        byte b = this.w;
        Object l = null;
        woi woiVar = woi.a;
        String str = this.y;
        switch (b) {
            case 0:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                if (xcg.X0(str)) {
                    t3aVar.d(jcc.m);
                } else {
                    t3aVar.e(jcc.m, str);
                }
                return woiVar;
            case 1:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                t3aVar2.e(jcc.j, str);
                return woiVar;
            case 2:
                t3a t3aVar3 = (t3a) this.x;
                d26.N(obj);
                if (xcg.X0(str)) {
                    t3aVar3.d(jcc.k);
                } else {
                    t3aVar3.e(jcc.k, str);
                }
                return woiVar;
            case 3:
                t3a t3aVar4 = (t3a) this.x;
                d26.N(obj);
                t3aVar4.e(jcc.h, str);
                return woiVar;
            case 4:
                t3a t3aVar5 = (t3a) this.x;
                d26.N(obj);
                if (xcg.X0(str)) {
                    t3aVar5.d(jcc.l);
                } else {
                    t3aVar5.e(jcc.l, str);
                }
                return woiVar;
            case 5:
                t3a t3aVar6 = (t3a) this.x;
                d26.N(obj);
                t3aVar6.e(jcc.i, str);
                return woiVar;
            case 6:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT MAX(updated_at) FROM provider_catalog WHERE country_code = ?");
                try {
                    jjdVarF0.A(1, str);
                    if (jjdVarF0.Z() && !jjdVarF0.isNull(0)) {
                        l = new Long(jjdVarF0.getLong(0));
                    }
                    return l;
                } finally {
                    jjdVarF0.close();
                }
            case 7:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT * FROM provider_catalog\n        WHERE country_code = ?\n        ORDER BY display_priority ASC, provider_name ASC\n        ");
                try {
                    jjdVarF1.A(1, str);
                    int iP = dtk.p(jjdVarF1, "id");
                    int iP2 = dtk.p(jjdVarF1, "country_code");
                    int iP3 = dtk.p(jjdVarF1, "media_type");
                    int iP4 = dtk.p(jjdVarF1, "provider_id");
                    int iP5 = dtk.p(jjdVarF1, "provider_name");
                    int iP6 = dtk.p(jjdVarF1, "logo_path");
                    int iP7 = dtk.p(jjdVarF1, "display_priority");
                    int iP8 = dtk.p(jjdVarF1, "updated_at");
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        arrayList3.add(new ngc(jjdVarF1.getLong(iP), jjdVarF1.L(iP2), jjdVarF1.L(iP3), (int) jjdVarF1.getLong(iP4), jjdVarF1.L(iP5), jjdVarF1.isNull(iP6) ? null : jjdVarF1.L(iP6), (int) jjdVarF1.getLong(iP7), jjdVarF1.getLong(iP8)));
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF1.close();
                }
            case 8:
                t3a t3aVar7 = (t3a) this.x;
                d26.N(obj);
                t3aVar7.e(nuc.h, str);
                return woiVar;
            case 9:
                t3a t3aVar8 = (t3a) this.x;
                d26.N(obj);
                t3aVar8.e(nuc.i, str);
                return woiVar;
            case 10:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("DELETE FROM saved_filters WHERE local_id = ?");
                try {
                    jjdVarF2.A(1, str);
                    jjdVarF2.Z();
                    return woiVar;
                } finally {
                    jjdVarF2.close();
                }
            case 11:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("SELECT * FROM saved_filters WHERE local_id = ?");
                try {
                    jjdVarF3.A(1, str);
                    int iP9 = dtk.p(jjdVarF3, "id");
                    int iP10 = dtk.p(jjdVarF3, "local_id");
                    int iP11 = dtk.p(jjdVarF3, "backend_id");
                    return jjdVarF3.Z() ? new yld(jjdVarF3.getLong(iP9), jjdVarF3.L(iP10), jjdVarF3.isNull(iP11) ? null : jjdVarF3.L(iP11), (int) jjdVarF3.getLong(dtk.p(jjdVarF3, "rank")), jjdVarF3.L(dtk.p(jjdVarF3, "name")), jjdVarF3.L(dtk.p(jjdVarF3, "section")), jjdVarF3.L(dtk.p(jjdVarF3, "path")), jjdVarF3.L(dtk.p(jjdVarF3, "query")), jjdVarF3.L(dtk.p(jjdVarF3, "updated_at"))) : null;
                } finally {
                    jjdVarF3.close();
                }
            case 12:
                t3a t3aVar9 = (t3a) this.x;
                d26.N(obj);
                String str2 = (String) t3aVar9.c(rsd.c);
                if (str2 != null) {
                    List listM1 = xcg.m1(str2, new String[]{"|||"}, 6);
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj2 : listM1) {
                        if (!xcg.X0((String) obj2)) {
                            arrayList4.add(obj2);
                        }
                    }
                    arrayList = new ArrayList(arrayList4);
                } else {
                    arrayList = new ArrayList();
                }
                arrayList.remove(str);
                arrayList.add(0, str);
                t3aVar9.e(rsd.c, ql2.R0(ql2.q1(arrayList, 10), "|||", null, null, null, 62));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                t3a t3aVar10 = (t3a) this.x;
                d26.N(obj);
                String str3 = (String) t3aVar10.c(rsd.c);
                if (str3 != null) {
                    List listM2 = xcg.m1(str3, new String[]{"|||"}, 6);
                    arrayList2 = new ArrayList();
                    for (Object obj3 : listM2) {
                        String str4 = (String) obj3;
                        if (!xcg.X0(str4) && !str4.equals(str)) {
                            arrayList2.add(obj3);
                        }
                    }
                } else {
                    arrayList2 = mp4.q;
                }
                t3aVar10.e(rsd.c, ql2.R0(arrayList2, "|||", null, null, null, 62));
                return woiVar;
            case 14:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("UPDATE seasons SET completed_episodes = 0 WHERE show_backend_id = ?");
                try {
                    jjdVarF4.A(1, str);
                    jjdVarF4.Z();
                    return woiVar;
                } finally {
                    jjdVarF4.close();
                }
            case 15:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0("\n        UPDATE seasons SET\n            completed_episodes = 0,\n            last_watched_at = NULL,\n            user_rating = NULL,\n            user_rating_precise = NULL,\n            rated_at = NULL,\n            rating_remote_confirmed = 0\n        WHERE show_backend_id = ?\n    ");
                try {
                    jjdVarF5.A(1, str);
                    jjdVarF5.Z();
                    return woiVar;
                } finally {
                    jjdVarF5.close();
                }
            case 16:
                bjd bjdVar7 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF6 = bjdVar7.f0("\n        UPDATE seasons\n        SET completed_episodes = NULL, aired_episodes = NULL\n        WHERE show_backend_id = ?\n    ");
                try {
                    jjdVarF6.A(1, str);
                    jjdVarF6.Z();
                    return woiVar;
                } finally {
                    jjdVarF6.close();
                }
            case 17:
                bjd bjdVar8 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF7 = bjdVar8.f0("SELECT * FROM seasons WHERE backend_id = ? LIMIT 1");
                try {
                    jjdVarF7.A(1, str);
                    int iP12 = dtk.p(jjdVarF7, "id");
                    int iP13 = dtk.p(jjdVarF7, "show_backend_id");
                    int iP14 = dtk.p(jjdVarF7, "season_number");
                    int iP15 = dtk.p(jjdVarF7, "backend_id");
                    int iP16 = dtk.p(jjdVarF7, "tmdb_id");
                    int iP17 = dtk.p(jjdVarF7, "aired_episodes");
                    int iP18 = dtk.p(jjdVarF7, "completed_episodes");
                    int iP19 = dtk.p(jjdVarF7, "is_in_watchlist");
                    int iP20 = dtk.p(jjdVarF7, "watchlisted_at");
                    int iP21 = dtk.p(jjdVarF7, "last_watched_at");
                    int iP22 = dtk.p(jjdVarF7, "user_rating");
                    int iP23 = dtk.p(jjdVarF7, "user_rating_precise");
                    int iP24 = dtk.p(jjdVarF7, "rated_at");
                    int iP25 = dtk.p(jjdVarF7, "tvdb_id");
                    return jjdVarF7.Z() ? new xzd(jjdVarF7.getLong(iP12), jjdVarF7.L(iP13), (int) jjdVarF7.getLong(iP14), jjdVarF7.isNull(iP15) ? null : jjdVarF7.L(iP15), jjdVarF7.isNull(iP16) ? null : new Integer((int) jjdVarF7.getLong(iP16)), jjdVarF7.isNull(iP17) ? null : new Integer((int) jjdVarF7.getLong(iP17)), jjdVarF7.isNull(iP18) ? null : new Integer((int) jjdVarF7.getLong(iP18)), ((int) jjdVarF7.getLong(iP19)) != 0, jjdVarF7.isNull(iP20) ? null : jjdVarF7.L(iP20), jjdVarF7.isNull(iP21) ? null : jjdVarF7.L(iP21), jjdVarF7.isNull(iP22) ? null : new Integer((int) jjdVarF7.getLong(iP22)), jjdVarF7.isNull(iP23) ? null : new Double(jjdVarF7.getDouble(iP23)), jjdVarF7.isNull(iP24) ? null : jjdVarF7.L(iP24), jjdVarF7.isNull(iP25) ? null : jjdVarF7.L(iP25), ((int) jjdVarF7.getLong(dtk.p(jjdVarF7, "rating_remote_confirmed"))) != 0) : null;
                } finally {
                    jjdVarF7.close();
                }
            case 18:
                bjd bjdVar9 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF8 = bjdVar9.f0("SELECT COALESCE(SUM(aired_episodes), 0) FROM seasons WHERE show_backend_id = ? AND season_number > 0");
                try {
                    jjdVarF8.A(1, str);
                    return lra.l(jjdVarF8, jjdVarF8.Z() ? (int) jjdVarF8.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF8.close();
                    throw th;
                }
            case 19:
                return z(obj);
            case 20:
                bjd bjdVar10 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF9 = bjdVar10.f0("\n        SELECT DISTINCT li.season_number\n        FROM local_list_items li\n        WHERE li.media_type = 'SEASON'\n          AND li.season_number IS NOT NULL\n          AND (\n            li.backend_id = ?\n            OR li.backend_id IN (\n              SELECT backend_id FROM seasons\n              WHERE show_backend_id = ? AND backend_id IS NOT NULL\n            )\n          )\n    ");
                try {
                    jjdVarF9.A(1, str);
                    jjdVarF9.A(2, str);
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF9.Z()) {
                        arrayList5.add(new Integer((int) jjdVarF9.getLong(0)));
                    }
                    jjdVarF9.close();
                    return arrayList5;
                } catch (Throwable th2) {
                    jjdVarF9.close();
                    throw th2;
                }
            case 21:
                bjd bjdVar11 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF10 = bjdVar11.f0("\n        UPDATE seasons SET completed_episodes = (\n            SELECT COUNT(*) FROM episodes\n            WHERE episodes.show_backend_id = seasons.show_backend_id\n              AND episodes.season_number = seasons.season_number\n              AND episodes.is_watched = 1\n        )\n        WHERE show_backend_id = ?\n        ");
                try {
                    jjdVarF10.A(1, str);
                    jjdVarF10.Z();
                    return woiVar;
                } finally {
                    jjdVarF10.close();
                }
            case 22:
                return A(obj);
            case 23:
                return B(obj);
            case 24:
                return C(obj);
            case 25:
                bjd bjdVar12 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF11 = bjdVar12.f0("\n        UPDATE shows\n        SET completed_episodes = NULL, aired_episodes = NULL, last_watched_at = NULL\n        WHERE backend_id = ?\n    ");
                try {
                    jjdVarF11.A(1, str);
                    jjdVarF11.Z();
                    return woiVar;
                } finally {
                    jjdVarF11.close();
                }
            case 26:
                return E(obj);
            case 27:
                return F(obj);
            case 28:
                return G(obj);
            default:
                bjd bjdVar13 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF12 = bjdVar13.f0("SELECT * FROM shows WHERE backend_id = ?");
                try {
                    jjdVarF12.A(1, str);
                    int iP26 = dtk.p(jjdVarF12, "id");
                    int iP27 = dtk.p(jjdVarF12, "backend_id");
                    int iP28 = dtk.p(jjdVarF12, "tmdb_id");
                    int iP29 = dtk.p(jjdVarF12, "imdb_id");
                    int iP30 = dtk.p(jjdVarF12, "tvdb_id");
                    int iP31 = dtk.p(jjdVarF12, "slug");
                    int iP32 = dtk.p(jjdVarF12, "title");
                    int iP33 = dtk.p(jjdVarF12, "english_title");
                    int iP34 = dtk.p(jjdVarF12, "year");
                    int iP35 = dtk.p(jjdVarF12, "first_aired");
                    int iP36 = dtk.p(jjdVarF12, "airs_timezone");
                    int iP37 = dtk.p(jjdVarF12, "airs_day");
                    int iP38 = dtk.p(jjdVarF12, "airs_time");
                    int iP39 = dtk.p(jjdVarF12, "is_in_watchlist");
                    int iP40 = dtk.p(jjdVarF12, "is_anime");
                    int iP41 = dtk.p(jjdVarF12, "user_rating");
                    int iP42 = dtk.p(jjdVarF12, "user_rating_precise");
                    int iP43 = dtk.p(jjdVarF12, "aired_episodes");
                    int iP44 = dtk.p(jjdVarF12, "completed_episodes");
                    int iP45 = dtk.p(jjdVarF12, "specials_completed");
                    int iP46 = dtk.p(jjdVarF12, "last_watched_at");
                    int iP47 = dtk.p(jjdVarF12, "watchlisted_at");
                    int iP48 = dtk.p(jjdVarF12, "rated_at");
                    int iP49 = dtk.p(jjdVarF12, "backend_last_updated_at");
                    int iP50 = dtk.p(jjdVarF12, "updated_at");
                    int iP51 = dtk.p(jjdVarF12, "metadata_refreshed_at");
                    int iP52 = dtk.p(jjdVarF12, "runtime");
                    int iP53 = dtk.p(jjdVarF12, "rating");
                    int iP54 = dtk.p(jjdVarF12, "plays");
                    int iP55 = dtk.p(jjdVarF12, "status");
                    int iP56 = dtk.p(jjdVarF12, "anime_type");
                    int iP57 = dtk.p(jjdVarF12, "external_ids_json");
                    return jjdVarF12.Z() ? new cze(jjdVarF12.getLong(iP26), jjdVarF12.L(iP27), jjdVarF12.isNull(iP28) ? null : new Integer((int) jjdVarF12.getLong(iP28)), jjdVarF12.isNull(iP29) ? null : jjdVarF12.L(iP29), jjdVarF12.isNull(iP30) ? null : new Integer((int) jjdVarF12.getLong(iP30)), jjdVarF12.isNull(iP31) ? null : jjdVarF12.L(iP31), jjdVarF12.L(iP32), jjdVarF12.isNull(iP33) ? null : jjdVarF12.L(iP33), jjdVarF12.isNull(iP34) ? null : new Integer((int) jjdVarF12.getLong(iP34)), jjdVarF12.isNull(iP35) ? null : jjdVarF12.L(iP35), jjdVarF12.isNull(iP36) ? null : jjdVarF12.L(iP36), jjdVarF12.isNull(iP37) ? null : jjdVarF12.L(iP37), jjdVarF12.isNull(iP38) ? null : jjdVarF12.L(iP38), ((int) jjdVarF12.getLong(iP39)) != 0, ((int) jjdVarF12.getLong(iP40)) != 0, jjdVarF12.isNull(iP41) ? null : new Integer((int) jjdVarF12.getLong(iP41)), jjdVarF12.isNull(iP42) ? null : new Double(jjdVarF12.getDouble(iP42)), jjdVarF12.isNull(iP43) ? null : new Integer((int) jjdVarF12.getLong(iP43)), jjdVarF12.isNull(iP44) ? null : new Integer((int) jjdVarF12.getLong(iP44)), (int) jjdVarF12.getLong(iP45), jjdVarF12.isNull(iP46) ? null : jjdVarF12.L(iP46), jjdVarF12.isNull(iP47) ? null : jjdVarF12.L(iP47), jjdVarF12.isNull(iP48) ? null : jjdVarF12.L(iP48), jjdVarF12.isNull(iP49) ? null : jjdVarF12.L(iP49), jjdVarF12.getLong(iP50), jjdVarF12.isNull(iP51) ? null : new Long(jjdVarF12.getLong(iP51)), jjdVarF12.isNull(iP52) ? null : new Integer((int) jjdVarF12.getLong(iP52)), jjdVarF12.isNull(iP53) ? null : new Double(jjdVarF12.getDouble(iP53)), (int) jjdVarF12.getLong(iP54), jjdVarF12.isNull(iP55) ? null : jjdVarF12.L(iP55), jjdVarF12.isNull(iP56) ? null : jjdVarF12.L(iP56), jjdVarF12.isNull(iP57) ? null : jjdVarF12.L(iP57), ((int) jjdVarF12.getLong(dtk.p(jjdVarF12, "watchlist_remote_confirmed"))) != 0, ((int) jjdVarF12.getLong(dtk.p(jjdVarF12, "rating_remote_confirmed"))) != 0) : null;
                } finally {
                    jjdVarF12.close();
                }
        }
    }
}
