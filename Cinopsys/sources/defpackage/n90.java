package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class n90 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n90(String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = str;
    }

    private final Object A(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        SELECT\n            season_number AS seasonNumber,\n            COUNT(*) AS total\n        FROM episodes\n        WHERE show_backend_id = ?\n        GROUP BY season_number\n    ");
        try {
            jjdVarF0.A(1, this.y);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new qt4((int) jjdVarF0.getLong(0), (int) jjdVarF0.getLong(1)));
            }
            jjdVarF0.close();
            return arrayList;
        } catch (Throwable th) {
            jjdVarF0.close();
            throw th;
        }
    }

    private final Object B(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT show_backend_id, season_number, episode_number, user_rating, user_rating_precise FROM episodes WHERE show_backend_id = ? AND user_rating IS NOT NULL");
        try {
            jjdVarF0.A(1, this.y);
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                arrayList.add(new cw4(jjdVarF0.L(0), (int) jjdVarF0.getLong(1), (int) jjdVarF0.getLong(2), (int) jjdVarF0.getLong(3), jjdVarF0.isNull(4) ? null : new Double(jjdVarF0.getDouble(4))));
            }
            return arrayList;
        } finally {
            jjdVarF0.close();
        }
    }

    private final Object z(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.x;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("SELECT * FROM episodes WHERE show_backend_id = ? AND is_watched = 1");
        try {
            jjdVarF0.A(1, this.y);
            int iP = dtk.p(jjdVarF0, "id");
            int iP2 = dtk.p(jjdVarF0, "show_backend_id");
            int iP3 = dtk.p(jjdVarF0, "season_number");
            int iP4 = dtk.p(jjdVarF0, "episode_number");
            int iP5 = dtk.p(jjdVarF0, "backend_id");
            int iP6 = dtk.p(jjdVarF0, "tmdb_id");
            int iP7 = dtk.p(jjdVarF0, "imdb_id");
            int iP8 = dtk.p(jjdVarF0, "first_aired");
            int iP9 = dtk.p(jjdVarF0, "title");
            int iP10 = dtk.p(jjdVarF0, "is_watched");
            int iP11 = dtk.p(jjdVarF0, "watched_at");
            int iP12 = dtk.p(jjdVarF0, "user_rating");
            int iP13 = dtk.p(jjdVarF0, "user_rating_precise");
            int iP14 = dtk.p(jjdVarF0, "rated_at");
            int iP15 = dtk.p(jjdVarF0, "runtime");
            int iP16 = dtk.p(jjdVarF0, "rating");
            int iP17 = dtk.p(jjdVarF0, "plays");
            int iP18 = dtk.p(jjdVarF0, "episode_type");
            int iP19 = dtk.p(jjdVarF0, "tvdb_id");
            int iP20 = dtk.p(jjdVarF0, "still_url");
            int iP21 = dtk.p(jjdVarF0, "rating_remote_confirmed");
            int iP22 = dtk.p(jjdVarF0, "watched_remote_confirmed");
            ArrayList arrayList = new ArrayList();
            while (jjdVarF0.Z()) {
                long j = jjdVarF0.getLong(iP);
                String strL = jjdVarF0.L(iP2);
                ArrayList arrayList2 = arrayList;
                int i = iP2;
                int i2 = (int) jjdVarF0.getLong(iP3);
                int i3 = (int) jjdVarF0.getLong(iP4);
                String strL2 = jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5);
                Integer num = jjdVarF0.isNull(iP6) ? null : new Integer((int) jjdVarF0.getLong(iP6));
                String strL3 = jjdVarF0.isNull(iP7) ? null : jjdVarF0.L(iP7);
                String strL4 = jjdVarF0.isNull(iP8) ? null : jjdVarF0.L(iP8);
                String strL5 = jjdVarF0.isNull(iP9) ? null : jjdVarF0.L(iP9);
                boolean z = ((int) jjdVarF0.getLong(iP10)) != 0;
                String strL6 = jjdVarF0.isNull(iP11) ? null : jjdVarF0.L(iP11);
                Integer num2 = jjdVarF0.isNull(iP12) ? null : new Integer((int) jjdVarF0.getLong(iP12));
                Double d = jjdVarF0.isNull(iP13) ? null : new Double(jjdVarF0.getDouble(iP13));
                String strL7 = jjdVarF0.isNull(iP14) ? null : jjdVarF0.L(iP14);
                int i4 = iP15;
                Integer num3 = jjdVarF0.isNull(i4) ? null : new Integer((int) jjdVarF0.getLong(i4));
                int i5 = iP16;
                Double d2 = jjdVarF0.isNull(i5) ? null : new Double(jjdVarF0.getDouble(i5));
                int i6 = iP17;
                int i7 = (int) jjdVarF0.getLong(i6);
                int i8 = iP18;
                String strL8 = jjdVarF0.isNull(i8) ? null : jjdVarF0.L(i8);
                iP17 = i6;
                int i9 = iP19;
                String strL9 = jjdVarF0.isNull(i9) ? null : jjdVarF0.L(i9);
                iP19 = i9;
                int i10 = iP20;
                String strL10 = jjdVarF0.isNull(i10) ? null : jjdVarF0.L(i10);
                iP20 = i10;
                int i11 = iP21;
                int i12 = iP22;
                arrayList2.add(new lv4(j, strL, i2, i3, strL2, num, strL3, strL4, strL5, z, strL6, num2, d, strL7, num3, d2, i7, strL8, strL9, strL10, ((int) jjdVarF0.getLong(i11)) != 0, ((int) jjdVarF0.getLong(i12)) != 0));
                iP22 = i12;
                arrayList = arrayList2;
                iP15 = i4;
                iP16 = i5;
                iP18 = i8;
                iP2 = i;
                iP3 = iP3;
                iP21 = i11;
                iP = iP;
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
                ((n90) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((n90) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 2:
                ((n90) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 3:
                ((n90) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 4:
                ((n90) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 5:
                ((n90) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 6:
                ((n90) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 7:
                ((n90) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 8:
                ((n90) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 9:
                ((n90) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 10:
                ((n90) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 11:
                ((n90) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 12:
                ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 14:
                ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 15:
                return ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 16:
                return ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 17:
                return ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 18:
                return ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 19:
                return ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 20:
                return ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 21:
                return ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 22:
                return ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 23:
                return ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 24:
                return ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 25:
                return ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 26:
                return ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 27:
                return ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 28:
                return ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                ((n90) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.y;
        switch (b) {
            case 0:
                n90 n90Var = new n90(str, ja3Var, (byte) 0);
                n90Var.x = obj;
                return n90Var;
            case 1:
                n90 n90Var2 = new n90(str, ja3Var, (byte) 1);
                n90Var2.x = obj;
                return n90Var2;
            case 2:
                n90 n90Var3 = new n90(str, ja3Var, (byte) 2);
                n90Var3.x = obj;
                return n90Var3;
            case 3:
                n90 n90Var4 = new n90(str, ja3Var, (byte) 3);
                n90Var4.x = obj;
                return n90Var4;
            case 4:
                n90 n90Var5 = new n90(str, ja3Var, (byte) 4);
                n90Var5.x = obj;
                return n90Var5;
            case 5:
                n90 n90Var6 = new n90(str, ja3Var, (byte) 5);
                n90Var6.x = obj;
                return n90Var6;
            case 6:
                n90 n90Var7 = new n90(str, ja3Var, (byte) 6);
                n90Var7.x = obj;
                return n90Var7;
            case 7:
                n90 n90Var8 = new n90(str, ja3Var, (byte) 7);
                n90Var8.x = obj;
                return n90Var8;
            case 8:
                n90 n90Var9 = new n90(str, ja3Var, (byte) 8);
                n90Var9.x = obj;
                return n90Var9;
            case 9:
                n90 n90Var10 = new n90(str, ja3Var, (byte) 9);
                n90Var10.x = obj;
                return n90Var10;
            case 10:
                n90 n90Var11 = new n90(str, ja3Var, (byte) 10);
                n90Var11.x = obj;
                return n90Var11;
            case 11:
                n90 n90Var12 = new n90(str, ja3Var, (byte) 11);
                n90Var12.x = obj;
                return n90Var12;
            case 12:
                n90 n90Var13 = new n90(str, ja3Var, (byte) 12);
                n90Var13.x = obj;
                return n90Var13;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                n90 n90Var14 = new n90(str, ja3Var, (byte) 13);
                n90Var14.x = obj;
                return n90Var14;
            case 14:
                n90 n90Var15 = new n90(str, ja3Var, (byte) 14);
                n90Var15.x = obj;
                return n90Var15;
            case 15:
                n90 n90Var16 = new n90(str, ja3Var, (byte) 15);
                n90Var16.x = obj;
                return n90Var16;
            case 16:
                n90 n90Var17 = new n90(str, ja3Var, (byte) 16);
                n90Var17.x = obj;
                return n90Var17;
            case 17:
                n90 n90Var18 = new n90(str, ja3Var, (byte) 17);
                n90Var18.x = obj;
                return n90Var18;
            case 18:
                n90 n90Var19 = new n90(str, ja3Var, (byte) 18);
                n90Var19.x = obj;
                return n90Var19;
            case 19:
                n90 n90Var20 = new n90(str, ja3Var, (byte) 19);
                n90Var20.x = obj;
                return n90Var20;
            case 20:
                n90 n90Var21 = new n90(str, ja3Var, (byte) 20);
                n90Var21.x = obj;
                return n90Var21;
            case 21:
                n90 n90Var22 = new n90(str, ja3Var, (byte) 21);
                n90Var22.x = obj;
                return n90Var22;
            case 22:
                n90 n90Var23 = new n90(str, ja3Var, (byte) 22);
                n90Var23.x = obj;
                return n90Var23;
            case 23:
                n90 n90Var24 = new n90(str, ja3Var, (byte) 23);
                n90Var24.x = obj;
                return n90Var24;
            case 24:
                n90 n90Var25 = new n90(str, ja3Var, (byte) 24);
                n90Var25.x = obj;
                return n90Var25;
            case 25:
                n90 n90Var26 = new n90(str, ja3Var, (byte) 25);
                n90Var26.x = obj;
                return n90Var26;
            case 26:
                n90 n90Var27 = new n90(str, ja3Var, (byte) 26);
                n90Var27.x = obj;
                return n90Var27;
            case 27:
                n90 n90Var28 = new n90(str, ja3Var, (byte) 27);
                n90Var28.x = obj;
                return n90Var28;
            case 28:
                n90 n90Var29 = new n90(str, ja3Var, (byte) 28);
                n90Var29.x = obj;
                return n90Var29;
            default:
                n90 n90Var30 = new n90(str, ja3Var, (byte) 29);
                n90Var30.x = obj;
                return n90Var30;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        Object lv4Var = null;
        woi woiVar = woi.a;
        String str = this.y;
        switch (b) {
            case 0:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                t3aVar.e(y90.j, str);
                return woiVar;
            case 1:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                qpb qpbVar = y90.g;
                gu3 gu3Var = gu3.a;
                b3.s(gu3.A(), t3aVar2, qpbVar);
                t3aVar2.e(y90.h, str);
                return woiVar;
            case 2:
                t3a t3aVar3 = (t3a) this.x;
                d26.N(obj);
                t3aVar3.e(n61.A, str);
                qpb qpbVar2 = n61.y;
                Boolean bool = Boolean.TRUE;
                t3aVar3.e(qpbVar2, bool);
                t3aVar3.e(n61.D, bool);
                t3aVar3.d(n61.E);
                return woiVar;
            case 3:
                t3a t3aVar4 = (t3a) this.x;
                d26.N(obj);
                t3aVar4.e(n61.t, str);
                return woiVar;
            case 4:
                t3a t3aVar5 = (t3a) this.x;
                d26.N(obj);
                t3aVar5.d(n61.E);
                qpb qpbVar3 = n61.A;
                if (str == null) {
                    t3aVar5.d(qpbVar3);
                } else {
                    t3aVar5.e(qpbVar3, str);
                }
                return woiVar;
            case 5:
                t3a t3aVar6 = (t3a) this.x;
                d26.N(obj);
                t3aVar6.e(tw1.e, str);
                return woiVar;
            case 6:
                t3a t3aVar7 = (t3a) this.x;
                d26.N(obj);
                t3aVar7.e(tw1.g, str);
                return woiVar;
            case 7:
                t3a t3aVar8 = (t3a) this.x;
                d26.N(obj);
                t3aVar8.e(tw1.c, str);
                return woiVar;
            case 8:
                t3a t3aVar9 = (t3a) this.x;
                d26.N(obj);
                t3aVar9.e(tw1.f, str);
                return woiVar;
            case 9:
                t3a t3aVar10 = (t3a) this.x;
                d26.N(obj);
                t3aVar10.e(tw1.d, str);
                return woiVar;
            case 10:
                t3a t3aVar11 = (t3a) this.x;
                d26.N(obj);
                qpb qpbVar4 = iq2.c;
                if (str == null) {
                    t3aVar11.d(qpbVar4);
                } else {
                    t3aVar11.e(qpbVar4, str);
                }
                return woiVar;
            case 11:
                t3a t3aVar12 = (t3a) this.x;
                d26.N(obj);
                t3aVar12.e(nd3.d, str);
                return woiVar;
            case 12:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        UPDATE episodes SET is_watched = 1, watched_at = COALESCE((\n            SELECT MAX(wh.watched_at || '') FROM watch_history wh\n            WHERE wh.media_type = 'episode'\n            AND wh.show_backend_id = episodes.show_backend_id\n            AND wh.season_number = episodes.season_number\n            AND wh.episode_number = episodes.episode_number\n            AND wh.provenance = 'SYNCED'\n            AND wh.watched_at != 'unknown'\n        ), 'unknown')\n        WHERE show_backend_id = ?\n        AND EXISTS (\n            SELECT 1 FROM watch_history wh\n            WHERE wh.media_type = 'episode'\n            AND wh.show_backend_id = episodes.show_backend_id\n            AND wh.season_number = episodes.season_number\n            AND wh.episode_number = episodes.episode_number\n            AND wh.provenance = 'SYNCED'\n        )\n        AND NOT EXISTS (\n            SELECT 1 FROM sync_queue q\n            WHERE q.operation_type = 'REMOVE_HISTORY'\n              AND q.media_type != 'MOVIE'\n              AND q.backend_id = episodes.show_backend_id\n              AND (q.season_number IS NULL OR q.season_number = episodes.season_number)\n              AND (q.episode_number IS NULL OR q.episode_number = episodes.episode_number))\n    ");
                try {
                    jjdVarF0.A(1, str);
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("UPDATE episodes SET watched_remote_confirmed = 0 WHERE show_backend_id = ?");
                try {
                    jjdVarF1.A(1, str);
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            case 14:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("UPDATE episodes SET is_watched = 0, watched_at = NULL, plays = 0 WHERE show_backend_id = ?");
                try {
                    jjdVarF2.A(1, str);
                    jjdVarF2.Z();
                    return woiVar;
                } finally {
                    jjdVarF2.close();
                }
            case 15:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("\n        SELECT * FROM episodes\n        WHERE show_backend_id = ? AND season_number > 0 AND is_watched = 0\n        ORDER BY season_number ASC, episode_number ASC\n        LIMIT 1\n    ");
                try {
                    jjdVarF3.A(1, str);
                    int iP = dtk.p(jjdVarF3, "id");
                    int iP2 = dtk.p(jjdVarF3, "show_backend_id");
                    int iP3 = dtk.p(jjdVarF3, "season_number");
                    int iP4 = dtk.p(jjdVarF3, "episode_number");
                    int iP5 = dtk.p(jjdVarF3, "backend_id");
                    int iP6 = dtk.p(jjdVarF3, "tmdb_id");
                    int iP7 = dtk.p(jjdVarF3, "imdb_id");
                    int iP8 = dtk.p(jjdVarF3, "first_aired");
                    int iP9 = dtk.p(jjdVarF3, "title");
                    int iP10 = dtk.p(jjdVarF3, "is_watched");
                    int iP11 = dtk.p(jjdVarF3, "watched_at");
                    int iP12 = dtk.p(jjdVarF3, "user_rating");
                    int iP13 = dtk.p(jjdVarF3, "user_rating_precise");
                    int iP14 = dtk.p(jjdVarF3, "rated_at");
                    int iP15 = dtk.p(jjdVarF3, "runtime");
                    int iP16 = dtk.p(jjdVarF3, "rating");
                    int iP17 = dtk.p(jjdVarF3, "plays");
                    int iP18 = dtk.p(jjdVarF3, "episode_type");
                    int iP19 = dtk.p(jjdVarF3, "tvdb_id");
                    int iP20 = dtk.p(jjdVarF3, "still_url");
                    int iP21 = dtk.p(jjdVarF3, "rating_remote_confirmed");
                    int iP22 = dtk.p(jjdVarF3, "watched_remote_confirmed");
                    if (jjdVarF3.Z()) {
                        lv4Var = new lv4(jjdVarF3.getLong(iP), jjdVarF3.L(iP2), (int) jjdVarF3.getLong(iP3), (int) jjdVarF3.getLong(iP4), jjdVarF3.isNull(iP5) ? null : jjdVarF3.L(iP5), jjdVarF3.isNull(iP6) ? null : new Integer((int) jjdVarF3.getLong(iP6)), jjdVarF3.isNull(iP7) ? null : jjdVarF3.L(iP7), jjdVarF3.isNull(iP8) ? null : jjdVarF3.L(iP8), jjdVarF3.isNull(iP9) ? null : jjdVarF3.L(iP9), ((int) jjdVarF3.getLong(iP10)) != 0, jjdVarF3.isNull(iP11) ? null : jjdVarF3.L(iP11), jjdVarF3.isNull(iP12) ? null : new Integer((int) jjdVarF3.getLong(iP12)), jjdVarF3.isNull(iP13) ? null : new Double(jjdVarF3.getDouble(iP13)), jjdVarF3.isNull(iP14) ? null : jjdVarF3.L(iP14), jjdVarF3.isNull(iP15) ? null : new Integer((int) jjdVarF3.getLong(iP15)), jjdVarF3.isNull(iP16) ? null : new Double(jjdVarF3.getDouble(iP16)), (int) jjdVarF3.getLong(iP17), jjdVarF3.isNull(iP18) ? null : jjdVarF3.L(iP18), jjdVarF3.isNull(iP19) ? null : jjdVarF3.L(iP19), jjdVarF3.isNull(iP20) ? null : jjdVarF3.L(iP20), ((int) jjdVarF3.getLong(iP21)) != 0, ((int) jjdVarF3.getLong(iP22)) != 0);
                    }
                    return lv4Var;
                } finally {
                    jjdVarF3.close();
                }
            case 16:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("SELECT * FROM episodes WHERE show_backend_id = ? ORDER BY season_number ASC, episode_number ASC");
                try {
                    jjdVarF4.A(1, str);
                    int iP23 = dtk.p(jjdVarF4, "id");
                    int iP24 = dtk.p(jjdVarF4, "show_backend_id");
                    int iP25 = dtk.p(jjdVarF4, "season_number");
                    int iP26 = dtk.p(jjdVarF4, "episode_number");
                    int iP27 = dtk.p(jjdVarF4, "backend_id");
                    int iP28 = dtk.p(jjdVarF4, "tmdb_id");
                    int iP29 = dtk.p(jjdVarF4, "imdb_id");
                    int iP30 = dtk.p(jjdVarF4, "first_aired");
                    int iP31 = dtk.p(jjdVarF4, "title");
                    int iP32 = dtk.p(jjdVarF4, "is_watched");
                    int iP33 = dtk.p(jjdVarF4, "watched_at");
                    int iP34 = dtk.p(jjdVarF4, "user_rating");
                    int iP35 = dtk.p(jjdVarF4, "user_rating_precise");
                    int iP36 = dtk.p(jjdVarF4, "rated_at");
                    int iP37 = dtk.p(jjdVarF4, "runtime");
                    int iP38 = dtk.p(jjdVarF4, "rating");
                    int iP39 = dtk.p(jjdVarF4, "plays");
                    int iP40 = dtk.p(jjdVarF4, "episode_type");
                    int iP41 = dtk.p(jjdVarF4, "tvdb_id");
                    int iP42 = dtk.p(jjdVarF4, "still_url");
                    int iP43 = dtk.p(jjdVarF4, "rating_remote_confirmed");
                    int iP44 = dtk.p(jjdVarF4, "watched_remote_confirmed");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF4.Z()) {
                        long j = jjdVarF4.getLong(iP23);
                        String strL = jjdVarF4.L(iP24);
                        int i = iP36;
                        ArrayList arrayList2 = arrayList;
                        int i2 = (int) jjdVarF4.getLong(iP25);
                        int i3 = iP25;
                        int i4 = iP24;
                        int i5 = (int) jjdVarF4.getLong(iP26);
                        String strL2 = jjdVarF4.isNull(iP27) ? null : jjdVarF4.L(iP27);
                        Integer num = jjdVarF4.isNull(iP28) ? null : new Integer((int) jjdVarF4.getLong(iP28));
                        String strL3 = jjdVarF4.isNull(iP29) ? null : jjdVarF4.L(iP29);
                        String strL4 = jjdVarF4.isNull(iP30) ? null : jjdVarF4.L(iP30);
                        String strL5 = jjdVarF4.isNull(iP31) ? null : jjdVarF4.L(iP31);
                        boolean z = ((int) jjdVarF4.getLong(iP32)) != 0;
                        String strL6 = jjdVarF4.isNull(iP33) ? null : jjdVarF4.L(iP33);
                        Integer num2 = jjdVarF4.isNull(iP34) ? null : new Integer((int) jjdVarF4.getLong(iP34));
                        Double d = jjdVarF4.isNull(iP35) ? null : new Double(jjdVarF4.getDouble(iP35));
                        String strL7 = jjdVarF4.isNull(i) ? null : jjdVarF4.L(i);
                        int i6 = iP37;
                        Integer num3 = jjdVarF4.isNull(i6) ? null : new Integer((int) jjdVarF4.getLong(i6));
                        int i7 = iP38;
                        Double d2 = jjdVarF4.isNull(i7) ? null : new Double(jjdVarF4.getDouble(i7));
                        int i8 = iP39;
                        int i9 = (int) jjdVarF4.getLong(i8);
                        int i10 = iP40;
                        String strL8 = jjdVarF4.isNull(i10) ? null : jjdVarF4.L(i10);
                        iP39 = i8;
                        int i11 = iP41;
                        String strL9 = jjdVarF4.isNull(i11) ? null : jjdVarF4.L(i11);
                        iP41 = i11;
                        iP42 = iP42;
                        int i12 = iP44;
                        arrayList2.add(new lv4(j, strL, i2, i5, strL2, num, strL3, strL4, strL5, z, strL6, num2, d, strL7, num3, d2, i9, strL8, strL9, jjdVarF4.isNull(iP42) ? null : jjdVarF4.L(iP42), ((int) jjdVarF4.getLong(iP43)) != 0, ((int) jjdVarF4.getLong(i12)) != 0));
                        iP33 = iP33;
                        iP44 = i12;
                        iP37 = i6;
                        iP34 = iP34;
                        iP26 = iP26;
                        iP24 = i4;
                        iP36 = i;
                        iP25 = i3;
                        iP27 = iP27;
                        arrayList = arrayList2;
                        iP32 = iP32;
                        iP38 = i7;
                        iP40 = i10;
                        iP43 = iP43;
                        iP23 = iP23;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF4.close();
                }
            case 17:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0("\n        SELECT \n    COALESCE(\n        MAX(CASE WHEN watched_at != 'unknown' AND watched_at NOT LIKE '1970-01-01%' THEN watched_at END),\n        CASE WHEN COUNT(*) > 0 THEN 'unknown' END\n    )\n\n        FROM episodes\n        WHERE show_backend_id = ? AND is_watched = 1\n        ");
                try {
                    jjdVarF5.A(1, str);
                    if (jjdVarF5.Z() && !jjdVarF5.isNull(0)) {
                        lv4Var = jjdVarF5.L(0);
                        break;
                    }
                    return lv4Var;
                } finally {
                    jjdVarF5.close();
                }
            case 18:
                bjd bjdVar7 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF6 = bjdVar7.f0("\n        SELECT runtime FROM episodes\n        WHERE show_backend_id = ?\n          AND season_number > 0\n          AND runtime IS NOT NULL AND runtime > 0\n        GROUP BY runtime\n        ORDER BY COUNT(*) DESC, runtime ASC\n        LIMIT 1\n        ");
                try {
                    jjdVarF6.A(1, str);
                    if (jjdVarF6.Z() && !jjdVarF6.isNull(0)) {
                        lv4Var = new Integer((int) jjdVarF6.getLong(0));
                    }
                    return lv4Var;
                } finally {
                    jjdVarF6.close();
                }
            case 19:
                bjd bjdVar8 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF7 = bjdVar8.f0("\n        SELECT id, season_number, episode_number FROM episodes\n        WHERE show_backend_id = ? AND season_number > 0\n          AND is_watched = 0 AND plays = 0 AND user_rating IS NULL\n        ");
                try {
                    jjdVarF7.A(1, str);
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF7.Z()) {
                        arrayList3.add(new yv4((int) jjdVarF7.getLong(1), (int) jjdVarF7.getLong(2), jjdVarF7.getLong(0)));
                    }
                    jjdVarF7.close();
                    return arrayList3;
                } catch (Throwable th) {
                    jjdVarF7.close();
                    throw th;
                }
            case 20:
                bjd bjdVar9 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF8 = bjdVar9.f0("SELECT season_number, episode_number, backend_id, tmdb_id, title, first_aired, runtime, rating, still_url FROM episodes WHERE show_backend_id = ? ORDER BY season_number ASC, episode_number ASC");
                try {
                    jjdVarF8.A(1, str);
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF8.Z()) {
                        int i13 = (int) jjdVarF8.getLong(0);
                        int i14 = (int) jjdVarF8.getLong(1);
                        String strL10 = jjdVarF8.isNull(2) ? null : jjdVarF8.L(2);
                        Integer num4 = jjdVarF8.isNull(3) ? null : new Integer((int) jjdVarF8.getLong(3));
                        String strL11 = jjdVarF8.isNull(4) ? null : jjdVarF8.L(4);
                        String strL12 = jjdVarF8.isNull(5) ? null : jjdVarF8.L(5);
                        arrayList4.add(new ox4(i13, i14, jjdVarF8.isNull(7) ? null : new Double(jjdVarF8.getDouble(7)), num4, jjdVarF8.isNull(6) ? null : new Integer((int) jjdVarF8.getLong(6)), strL10, strL11, strL12, jjdVarF8.isNull(8) ? null : jjdVarF8.L(8)));
                        break;
                    }
                    return arrayList4;
                } finally {
                    jjdVarF8.close();
                }
            case 21:
                bjd bjdVar10 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF9 = bjdVar10.f0("\n        SELECT season_number, episode_number, backend_id, tmdb_id, title, runtime FROM episodes\n        WHERE show_backend_id = ? AND is_watched = 1\n    ");
                try {
                    jjdVarF9.A(1, str);
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF9.Z()) {
                        arrayList5.add(new ov4((int) jjdVarF9.getLong(0), (int) jjdVarF9.getLong(1), jjdVarF9.isNull(2) ? null : jjdVarF9.L(2), jjdVarF9.isNull(3) ? null : new Integer((int) jjdVarF9.getLong(3)), jjdVarF9.isNull(4) ? null : jjdVarF9.L(4), jjdVarF9.isNull(5) ? null : new Integer((int) jjdVarF9.getLong(5))));
                        break;
                    }
                    return arrayList5;
                } finally {
                    jjdVarF9.close();
                }
            case 22:
                bjd bjdVar11 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF10 = bjdVar11.f0("SELECT season_number, episode_number, watched_at FROM episodes WHERE show_backend_id = ? AND is_watched = 1");
                try {
                    jjdVarF10.A(1, str);
                    ArrayList arrayList6 = new ArrayList();
                    while (jjdVarF10.Z()) {
                        arrayList6.add(new o3j((int) jjdVarF10.getLong(0), (int) jjdVarF10.getLong(1), jjdVarF10.isNull(2) ? null : jjdVarF10.L(2)));
                        break;
                    }
                    return arrayList6;
                } finally {
                    jjdVarF10.close();
                }
            case 23:
                return z(obj);
            case 24:
                bjd bjdVar12 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF11 = bjdVar12.f0("SELECT COUNT(*) FROM episodes WHERE show_backend_id = ? AND is_watched = 1 AND season_number > 0");
                try {
                    jjdVarF11.A(1, str);
                    return lra.l(jjdVarF11, jjdVarF11.Z() ? (int) jjdVarF11.getLong(0) : 0);
                } catch (Throwable th2) {
                    jjdVarF11.close();
                    throw th2;
                }
            case 25:
                bjd bjdVar13 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF12 = bjdVar13.f0("\n        SELECT\n            e.show_backend_id AS showBackendId,\n            COUNT(*) AS totalAired\n        FROM episodes e\n        LEFT JOIN hidden_items h ON e.show_backend_id = h.backend_id\n            AND e.season_number = h.season_number\n            AND h.section = 'PROGRESS_WATCHED'\n            AND h.media_type = 'SEASON'\n        WHERE e.first_aired IS NOT NULL\n        AND e.first_aired <= ?\n        AND h.backend_id IS NULL\n        GROUP BY e.show_backend_id\n    ");
                try {
                    jjdVarF12.A(1, str);
                    ArrayList arrayList7 = new ArrayList();
                    while (jjdVarF12.Z()) {
                        arrayList7.add(new st4(jjdVarF12.L(0), (int) jjdVarF12.getLong(1)));
                    }
                    jjdVarF12.close();
                    return arrayList7;
                } catch (Throwable th3) {
                    jjdVarF12.close();
                    throw th3;
                }
            case 26:
                bjd bjdVar14 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF13 = bjdVar14.f0("\n        SELECT e.show_backend_id AS showBackendId,\n               COUNT(*) AS totalWatched,\n               SUM(CASE WHEN e.first_aired IS NOT NULL AND e.first_aired <= ? THEN 1 ELSE 0 END) AS airedWatched\n        FROM episodes e\n        LEFT JOIN hidden_items h ON e.show_backend_id = h.backend_id\n            AND e.season_number = h.season_number\n            AND h.section = 'PROGRESS_WATCHED'\n            AND h.media_type = 'SEASON'\n        WHERE e.is_watched = 1\n          AND h.backend_id IS NULL\n        GROUP BY e.show_backend_id\n    ");
                try {
                    jjdVarF13.A(1, str);
                    ArrayList arrayList8 = new ArrayList();
                    while (jjdVarF13.Z()) {
                        arrayList8.add(new tt4((int) jjdVarF13.getLong(1), (int) jjdVarF13.getLong(2), jjdVarF13.L(0)));
                    }
                    jjdVarF13.close();
                    return arrayList8;
                } catch (Throwable th4) {
                    jjdVarF13.close();
                    throw th4;
                }
            case 27:
                return A(obj);
            case 28:
                return B(obj);
            default:
                bjd bjdVar15 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF14 = bjdVar15.f0("UPDATE episodes SET plays = 0 WHERE show_backend_id = ?");
                try {
                    jjdVarF14.A(1, str);
                    jjdVarF14.Z();
                    return woiVar;
                } finally {
                    jjdVarF14.close();
                }
        }
    }
}
