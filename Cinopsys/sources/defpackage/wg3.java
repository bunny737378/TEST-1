package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class wg3 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ int C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w = 2;
    public /* synthetic */ Object x;
    public final /* synthetic */ String y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg3(int i, int i2, ja3 ja3Var, Integer num, String str, String str2, String str3) {
        super(2, ja3Var);
        this.y = str;
        this.D = num;
        this.z = str2;
        this.B = str3;
        this.A = i;
        this.C = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((wg3) v(ja3Var, bjdVar)).x(woiVar);
            case 1:
                ((wg3) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            case 2:
                ((wg3) v(ja3Var, bjdVar)).x(woiVar);
                return woiVar;
            default:
                return ((wg3) v(ja3Var, bjdVar)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.D;
        Object obj3 = this.B;
        Object obj4 = this.z;
        switch (b) {
            case 0:
                int i = this.C;
                wg3 wg3Var = new wg3(this.A, this.y, (String) obj4, (String) obj3, (String) obj2, i, ja3Var);
                wg3Var.x = obj;
                return wg3Var;
            case 1:
                int i2 = this.C;
                wg3 wg3Var2 = new wg3(this.y, (String) obj4, this.A, (String) obj3, (List) obj2, i2, ja3Var);
                wg3Var2.x = obj;
                return wg3Var2;
            case 2:
                wg3 wg3Var3 = new wg3(this.A, this.C, ja3Var, (Integer) obj2, this.y, (String) obj4, (String) obj3);
                wg3Var3.x = obj;
                return wg3Var3;
            default:
                int i3 = this.C;
                wg3 wg3Var4 = new wg3(this.y, (List) obj4, (utg) obj3, this.A, (List) obj2, i3, ja3Var);
                wg3Var4.x = obj;
                return wg3Var4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.B;
        int i = this.C;
        Object obj3 = this.D;
        Object obj4 = this.z;
        String str = this.y;
        int i2 = this.A;
        switch (b) {
            case 0:
                String str2 = (String) obj3;
                String str3 = (String) obj2;
                String str4 = (String) obj4;
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT c.tmdb_id, 'movie' as media_type, COALESCE(mc.title, m.title, 'Unknown') as title,\n               mc.poster_url, m.backend_id as backend_id, NULL as anime_type, NULL as aired_episodes\n        FROM credits c\n        INNER JOIN movies m ON c.tmdb_id = m.tmdb_id AND c.media_type = 'movie'\n        LEFT JOIN media_cache mc ON c.tmdb_id = mc.tmdb_id AND mc.media_type = 'MOVIE'\n        WHERE c.person_id = ? AND c.credit_type = ?\n        AND (? IS NULL OR c.job = ?)\n        AND m.watch_state = 'WATCHED'\n        AND (? IS NULL OR m.watched_at >= ?)\n        AND (? IS NULL OR m.watched_at < ?)\n        AND (? = 0 OR m.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'MOVIE' AND section IN ('CALENDAR', 'DROPPED')))\n        GROUP BY c.tmdb_id\n        UNION ALL\n        SELECT c.tmdb_id, 'show' as media_type, COALESCE(mc.title, s.title, 'Unknown') as title,\n               mc.poster_url, s.backend_id as backend_id, s.anime_type, s.aired_episodes\n        FROM credits c\n        INNER JOIN shows s ON c.tmdb_id = s.tmdb_id AND c.media_type = 'show'\n        LEFT JOIN media_cache mc ON c.tmdb_id = mc.tmdb_id AND mc.media_type = 'SHOW'\n        WHERE c.person_id = ? AND c.credit_type = ?\n        AND (? IS NULL OR c.job = ?)\n        AND s.backend_id IN (\n            SELECT DISTINCT show_backend_id FROM episodes WHERE is_watched = 1\n            AND (? IS NULL OR watched_at >= ?)\n            AND (? IS NULL OR watched_at < ?)\n        )\n        AND (? = 0 OR s.backend_id NOT IN (SELECT backend_id FROM hidden_items WHERE media_type = 'SHOW' AND section IN ('CALENDAR', 'DROPPED')))\n        GROUP BY c.tmdb_id\n        ORDER BY title ASC\n        ");
                long j = i2;
                try {
                    jjdVarF0.e(1, j);
                    jjdVarF0.A(2, str);
                    if (str4 == null) {
                        jjdVarF0.j(3);
                        jjdVarF0.j(4);
                    } else {
                        jjdVarF0.A(3, str4);
                        jjdVarF0.A(4, str4);
                    }
                    if (str3 == null) {
                        jjdVarF0.j(5);
                        jjdVarF0.j(6);
                    } else {
                        jjdVarF0.A(5, str3);
                        jjdVarF0.A(6, str3);
                    }
                    if (str2 == null) {
                        jjdVarF0.j(7);
                    } else {
                        jjdVarF0.A(7, str2);
                    }
                    if (str2 == null) {
                        jjdVarF0.j(8);
                    } else {
                        jjdVarF0.A(8, str2);
                    }
                    long j2 = i;
                    jjdVarF0.e(9, j2);
                    jjdVarF0.e(10, j);
                    jjdVarF0.A(11, str);
                    if (str4 == null) {
                        jjdVarF0.j(12);
                    } else {
                        jjdVarF0.A(12, str4);
                    }
                    if (str4 == null) {
                        jjdVarF0.j(13);
                    } else {
                        jjdVarF0.A(13, str4);
                    }
                    if (str3 == null) {
                        jjdVarF0.j(14);
                    } else {
                        jjdVarF0.A(14, str3);
                    }
                    if (str3 == null) {
                        jjdVarF0.j(15);
                    } else {
                        jjdVarF0.A(15, str3);
                    }
                    if (str2 == null) {
                        jjdVarF0.j(16);
                    } else {
                        jjdVarF0.A(16, str2);
                    }
                    if (str2 == null) {
                        jjdVarF0.j(17);
                    } else {
                        jjdVarF0.A(17, str2);
                    }
                    jjdVarF0.e(18, j2);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(new mgb((int) jjdVarF0.getLong(0), jjdVarF0.L(1), jjdVarF0.L(2), jjdVarF0.isNull(3) ? null : jjdVarF0.L(3), jjdVarF0.L(4), jjdVarF0.isNull(5) ? null : jjdVarF0.L(5), jjdVarF0.isNull(6) ? null : new Integer((int) jjdVarF0.getLong(6))));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0(str);
                try {
                    jjdVarF1.e(1, 1L);
                    String str5 = (String) obj4;
                    if (str5 == null) {
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.A(2, str5);
                    }
                    jjdVarF1.e(3, i2);
                    jjdVarF1.A(4, (String) obj2);
                    Iterator it = ((List) obj3).iterator();
                    int i3 = 5;
                    while (it.hasNext()) {
                        jjdVarF1.A(i3, (String) it.next());
                        i3++;
                    }
                    jjdVarF1.e(i + 5, 1L);
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("\n        UPDATE episodes SET\n        backend_id = COALESCE(?, backend_id),\n        tmdb_id = COALESCE(?, tmdb_id),\n        imdb_id = COALESCE(?, imdb_id)\n        WHERE show_backend_id = ? AND season_number = ? AND episode_number = ?\n    ");
                try {
                    if (str == null) {
                        jjdVarF2.j(1);
                    } else {
                        jjdVarF2.A(1, str);
                    }
                    Integer num = (Integer) obj3;
                    if (num == null) {
                        jjdVarF2.j(2);
                    } else {
                        jjdVarF2.e(2, num.intValue());
                    }
                    String str6 = (String) obj4;
                    if (str6 == null) {
                        jjdVarF2.j(3);
                    } else {
                        jjdVarF2.A(3, str6);
                    }
                    jjdVarF2.A(4, (String) obj2);
                    jjdVarF2.e(5, i2);
                    jjdVarF2.e(6, i);
                    jjdVarF2.Z();
                    jjdVarF2.close();
                    return woiVar;
                } catch (Throwable th) {
                    jjdVarF2.close();
                    throw th;
                }
            default:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0(str);
                try {
                    Iterator it2 = ((List) obj4).iterator();
                    int i4 = 1;
                    while (it2.hasNext()) {
                        jjdVarF3.A(i4, hi2.l((rmg) it2.next()));
                        i4++;
                    }
                    int i5 = i2 + 1;
                    Iterator it3 = ((List) obj3).iterator();
                    int i6 = i5;
                    while (it3.hasNext()) {
                        jjdVarF3.A(i6, (String) it3.next());
                        i6++;
                    }
                    jjdVarF3.e(i5 + i, 500L);
                    int iP = dtk.p(jjdVarF3, "id");
                    int iP2 = dtk.p(jjdVarF3, "operation_type");
                    int iP3 = dtk.p(jjdVarF3, "media_type");
                    int iP4 = dtk.p(jjdVarF3, "backend_id");
                    int iP5 = dtk.p(jjdVarF3, "season_number");
                    int iP6 = dtk.p(jjdVarF3, "episode_number");
                    int iP7 = dtk.p(jjdVarF3, "payload");
                    int iP8 = dtk.p(jjdVarF3, "rated_at");
                    int iP9 = dtk.p(jjdVarF3, "listed_at");
                    int iP10 = dtk.p(jjdVarF3, "watched_at");
                    int iP11 = dtk.p(jjdVarF3, "created_at");
                    int iP12 = dtk.p(jjdVarF3, "retry_count");
                    int iP13 = dtk.p(jjdVarF3, "last_error");
                    int iP14 = dtk.p(jjdVarF3, "hidden_section");
                    int iP15 = dtk.p(jjdVarF3, "note_text");
                    int iP16 = dtk.p(jjdVarF3, "backend_note_id");
                    int iP17 = dtk.p(jjdVarF3, "owner_slug");
                    int iP18 = dtk.p(jjdVarF3, "is_rewatch");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        long j3 = jjdVarF3.getLong(iP);
                        rmg rmgVarQ = hi2.q(jjdVarF3.L(iP2));
                        wh9 wh9VarO = hi2.o(jjdVarF3.L(iP3));
                        String strL = jjdVarF3.L(iP4);
                        Integer num2 = jjdVarF3.isNull(iP5) ? null : new Integer((int) jjdVarF3.getLong(iP5));
                        Integer num3 = jjdVarF3.isNull(iP6) ? null : new Integer((int) jjdVarF3.getLong(iP6));
                        String strL2 = jjdVarF3.isNull(iP7) ? null : jjdVarF3.L(iP7);
                        String strL3 = jjdVarF3.isNull(iP8) ? null : jjdVarF3.L(iP8);
                        String strL4 = jjdVarF3.isNull(iP9) ? null : jjdVarF3.L(iP9);
                        String strL5 = jjdVarF3.isNull(iP10) ? null : jjdVarF3.L(iP10);
                        long j4 = jjdVarF3.getLong(iP11);
                        int i7 = (int) jjdVarF3.getLong(iP12);
                        String strL6 = jjdVarF3.isNull(iP13) ? null : jjdVarF3.L(iP13);
                        String strL7 = jjdVarF3.isNull(iP14) ? null : jjdVarF3.L(iP14);
                        int i8 = iP15;
                        String strL8 = jjdVarF3.isNull(i8) ? null : jjdVarF3.L(i8);
                        int i9 = iP;
                        int i10 = iP16;
                        String strL9 = jjdVarF3.isNull(i10) ? null : jjdVarF3.L(i10);
                        iP16 = i10;
                        iP17 = iP17;
                        String strL10 = jjdVarF3.isNull(iP17) ? null : jjdVarF3.L(iP17);
                        int i11 = iP18;
                        arrayList2.add(new vtg(j3, rmgVarQ, wh9VarO, strL, num2, num3, strL2, strL3, strL4, strL5, j4, i7, strL6, strL7, strL8, strL9, strL10, ((int) jjdVarF3.getLong(i11)) != 0));
                        iP = i9;
                        iP15 = i8;
                        iP18 = i11;
                        iP2 = iP2;
                        iP3 = iP3;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF3.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg3(int i, String str, String str2, String str3, String str4, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.A = i;
        this.y = str;
        this.z = str2;
        this.B = str3;
        this.D = str4;
        this.C = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg3(String str, String str2, int i, String str3, List list, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = str;
        this.z = str2;
        this.A = i;
        this.B = str3;
        this.D = list;
        this.C = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg3(String str, List list, utg utgVar, int i, List list2, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = str;
        this.z = list;
        this.B = utgVar;
        this.A = i;
        this.D = list2;
        this.C = i2;
    }
}
