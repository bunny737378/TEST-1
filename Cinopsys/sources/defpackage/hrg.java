package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class hrg extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hrg(utg utgVar, String str, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        vh9 vh9Var = wh9.Companion;
        this.y = utgVar;
        this.z = str;
        this.A = str2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((hrg) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 1:
                return ((hrg) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 2:
                return ((hrg) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                return ((hrg) v((ja3) obj2, (bjd) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        Object obj3 = this.z;
        Object obj4 = this.y;
        switch (b) {
            case 0:
                hrg hrgVar = new hrg((Set) obj4, (zsg) obj3, (wv0) obj2, ja3Var, (byte) 0);
                hrgVar.x = obj;
                return hrgVar;
            case 1:
                vh9 vh9Var = wh9.Companion;
                hrg hrgVar2 = new hrg((utg) obj4, (String) obj3, (String) obj2, ja3Var);
                hrgVar2.x = obj;
                return hrgVar2;
            case 2:
                hrg hrgVar3 = new hrg((String) obj4, (Integer) obj3, (Integer) obj2, ja3Var, (byte) 2);
                hrgVar3.x = obj;
                return hrgVar3;
            default:
                hrg hrgVar4 = new hrg((String) obj4, (List) obj3, (w1j) obj2, ja3Var, (byte) 3);
                hrgVar4.x = obj;
                return hrgVar4;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        Object obj2 = this.A;
        Object obj3 = this.z;
        int i = 1;
        Object obj4 = this.y;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) obj2;
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                Set set = (Set) obj4;
                if (set.isEmpty()) {
                    t3aVar.d(zsg.N(wv0Var));
                } else {
                    qpb qpbVarN = zsg.N(wv0Var);
                    t3aVar.getClass();
                    t3aVar.f(qpbVarN, set);
                }
                return woi.a;
            case 1:
                utg utgVar = (utg) obj4;
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT COUNT(*) FROM sync_queue\n        WHERE operation_type = ?\n        AND media_type = ?\n        AND backend_id = ?\n        AND season_number = ?\n        AND episode_number = ?\n        AND watched_at = ?\n    ");
                try {
                    hi2 hi2Var = utgVar.c;
                    jjdVarF0.A(1, "ADD_HISTORY");
                    vh9 vh9Var = wh9.Companion;
                    jjdVarF0.A(2, "EPISODE");
                    jjdVarF0.A(3, (String) obj3);
                    jjdVarF0.e(4, 1L);
                    jjdVarF0.e(5, 1L);
                    jjdVarF0.A(6, (String) obj2);
                    return lra.l(jjdVarF0, jjdVarF0.Z() ? (int) jjdVarF0.getLong(0) : 0);
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 2:
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        SELECT COUNT(*) FROM watch_history\n        WHERE provenance IN ('LOCAL','UNBOUND','RESTORED')\n        AND media_type = 'episode'\n        AND show_backend_id = ?\n        AND (? IS NULL OR season_number = ?)\n        AND (? IS NULL OR episode_number = ?)\n        AND NOT EXISTS (\n            SELECT 1 FROM sync_queue q\n            WHERE q.operation_type = 'ADD_HISTORY'\n            AND q.watched_at = watch_history.watched_at\n            AND q.media_type = 'EPISODE'\n            AND q.backend_id = watch_history.show_backend_id\n            AND q.season_number IS watch_history.season_number\n            AND q.episode_number IS watch_history.episode_number\n        )\n    ");
                try {
                    jjdVarF1.A(1, (String) obj4);
                    if (num2 == null) {
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.e(2, num2.intValue());
                    }
                    if (num2 == null) {
                        jjdVarF1.j(3);
                    } else {
                        jjdVarF1.e(3, num2.intValue());
                    }
                    if (num == null) {
                        jjdVarF1.j(4);
                    } else {
                        jjdVarF1.e(4, num.intValue());
                    }
                    if (num == null) {
                        jjdVarF1.j(5);
                    } else {
                        jjdVarF1.e(5, num.intValue());
                    }
                    return lra.l(jjdVarF1, jjdVarF1.Z() ? (int) jjdVarF1.getLong(0) : 0);
                } catch (Throwable th2) {
                    jjdVarF1.close();
                    throw th2;
                }
            default:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0((String) obj4);
                try {
                    Iterator it = ((List) obj3).iterator();
                    while (it.hasNext()) {
                        jjdVarF2.A(i, (String) it.next());
                        i++;
                    }
                    int iP = dtk.p(jjdVarF2, "id");
                    int iP2 = dtk.p(jjdVarF2, "backend_history_id");
                    int iP3 = dtk.p(jjdVarF2, "watched_at");
                    int iP4 = dtk.p(jjdVarF2, "media_action");
                    int iP5 = dtk.p(jjdVarF2, "media_type");
                    int iP6 = dtk.p(jjdVarF2, "media_backend_id");
                    int iP7 = dtk.p(jjdVarF2, "media_tmdb_id");
                    int iP8 = dtk.p(jjdVarF2, "media_title");
                    int iP9 = dtk.p(jjdVarF2, "media_year");
                    int iP10 = dtk.p(jjdVarF2, "show_backend_id");
                    int iP11 = dtk.p(jjdVarF2, "show_title");
                    int iP12 = dtk.p(jjdVarF2, "season_number");
                    int iP13 = dtk.p(jjdVarF2, "episode_number");
                    int iP14 = dtk.p(jjdVarF2, "runtime");
                    int iP15 = dtk.p(jjdVarF2, "still_url");
                    int iP16 = dtk.p(jjdVarF2, "show_tmdb_id");
                    int iP17 = dtk.p(jjdVarF2, "watched_hour");
                    int iP18 = dtk.p(jjdVarF2, "watched_day_of_week");
                    int iP19 = dtk.p(jjdVarF2, "created_at");
                    int iP20 = dtk.p(jjdVarF2, "provenance");
                    int iP21 = dtk.p(jjdVarF2, "kind");
                    int iP22 = dtk.p(jjdVarF2, "seed_attempts");
                    int iP23 = dtk.p(jjdVarF2, "last_seed_at");
                    int iP24 = dtk.p(jjdVarF2, "pushed_at");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF2.Z()) {
                        long j = jjdVarF2.getLong(iP);
                        String strL = jjdVarF2.L(iP2);
                        String strL2 = jjdVarF2.L(iP3);
                        String strL3 = jjdVarF2.L(iP4);
                        String strL4 = jjdVarF2.L(iP5);
                        String strL5 = jjdVarF2.L(iP6);
                        Integer num3 = jjdVarF2.isNull(iP7) ? null : new Integer((int) jjdVarF2.getLong(iP7));
                        String strL6 = jjdVarF2.isNull(iP8) ? null : jjdVarF2.L(iP8);
                        Integer num4 = jjdVarF2.isNull(iP9) ? null : new Integer((int) jjdVarF2.getLong(iP9));
                        String strL7 = jjdVarF2.isNull(iP10) ? null : jjdVarF2.L(iP10);
                        String strL8 = jjdVarF2.isNull(iP11) ? null : jjdVarF2.L(iP11);
                        Integer num5 = jjdVarF2.isNull(iP12) ? null : new Integer((int) jjdVarF2.getLong(iP12));
                        Integer num6 = jjdVarF2.isNull(iP13) ? null : new Integer((int) jjdVarF2.getLong(iP13));
                        Integer num7 = jjdVarF2.isNull(iP14) ? null : new Integer((int) jjdVarF2.getLong(iP14));
                        int i2 = iP15;
                        String strL9 = jjdVarF2.isNull(i2) ? null : jjdVarF2.L(i2);
                        int i3 = iP16;
                        Integer num8 = jjdVarF2.isNull(i3) ? null : new Integer((int) jjdVarF2.getLong(i3));
                        int i4 = iP17;
                        Integer num9 = jjdVarF2.isNull(i4) ? null : new Integer((int) jjdVarF2.getLong(i4));
                        int i5 = iP18;
                        Integer num10 = jjdVarF2.isNull(i5) ? null : new Integer((int) jjdVarF2.getLong(i5));
                        int i6 = iP19;
                        long j2 = jjdVarF2.getLong(i6);
                        int i7 = iP20;
                        String strL10 = jjdVarF2.L(i7);
                        strL10.getClass();
                        se6 se6VarValueOf = se6.valueOf(strL10);
                        int i8 = iP;
                        int i9 = iP21;
                        String strL11 = jjdVarF2.L(i9);
                        strL11.getClass();
                        iP21 = i9;
                        int i10 = iP22;
                        int i11 = iP23;
                        int i12 = iP24;
                        arrayList.add(new x1j(j, strL, strL2, strL3, strL4, strL5, num3, strL6, num4, strL7, strL8, num5, num6, num7, strL9, num8, num9, num10, j2, se6VarValueOf, re6.valueOf(strL11), (int) jjdVarF2.getLong(i10), jjdVarF2.getLong(i11), jjdVarF2.getLong(i12)));
                        iP4 = iP4;
                        iP15 = i2;
                        iP5 = iP5;
                        iP16 = i3;
                        iP17 = i4;
                        iP18 = i5;
                        iP20 = i7;
                        iP24 = i12;
                        iP = i8;
                        iP19 = i6;
                        iP22 = i10;
                        iP2 = iP2;
                        iP23 = i11;
                        iP3 = iP3;
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF2.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hrg(Object obj, Object obj2, Object obj3, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
    }
}
