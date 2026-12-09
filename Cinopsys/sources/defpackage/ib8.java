package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ib8 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ long y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib8(zsg zsgVar, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.z = zsgVar;
        this.y = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((ib8) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 1:
                ((ib8) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            default:
                ((ib8) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                ib8 ib8Var = new ib8((byte) 0, this.y, ja3Var, (ob8) obj2);
                ib8Var.x = obj;
                return ib8Var;
            case 1:
                ib8 ib8Var2 = new ib8((zsg) obj2, this.y, ja3Var);
                ib8Var2.x = obj;
                return ib8Var2;
            default:
                ib8 ib8Var3 = new ib8((byte) 2, this.y, ja3Var, (LinkedHashSet) obj2);
                ib8Var3.x = obj;
                return ib8Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.z;
        long j = this.y;
        Object obj3 = this.x;
        switch (b) {
            case 0:
                d26.N(obj);
                jjd jjdVarF0 = ((bjd) obj3).f0("\n        SELECT DISTINCT i.tmdb_id AS tmdb_id, i.media_type AS media_type FROM local_list_items i\n        WHERE i.tmdb_id > 0 AND i.media_type IN ('MOVIE', 'SHOW')\n          AND NOT EXISTS (SELECT 1 FROM movies m WHERE i.media_type = 'MOVIE' AND m.tmdb_id = i.tmdb_id)\n          AND NOT EXISTS (SELECT 1 FROM shows s WHERE i.media_type = 'SHOW' AND s.tmdb_id = i.tmdb_id)\n          AND COALESCE((SELECT MAX(c.updated_at) FROM credits c\n                        WHERE c.tmdb_id = i.tmdb_id AND c.media_type = lower(i.media_type)), 0) < ?\n        ORDER BY i.media_type, i.tmdb_id\n    ");
                try {
                    jjdVarF0.e(1, j);
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        int i = (int) jjdVarF0.getLong(0);
                        String strL = jjdVarF0.L(1);
                        hi2 hi2Var = ((ob8) obj2).c;
                        arrayList.add(new w68(i, hi2.o(strL)));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 1:
                t3a t3aVar = (t3a) obj3;
                d26.N(obj);
                zsg zsgVar = (zsg) obj2;
                qpb qpbVar = zsgVar.m;
                Integer num = (Integer) t3aVar.c(qpbVar);
                t3aVar.f(qpbVar, new Integer((num != null ? num.intValue() : 0) + 1));
                b3.s(j, t3aVar, zsgVar.n);
                return woiVar;
            default:
                t3a t3aVar2 = (t3a) obj3;
                d26.N(obj);
                qpb qpbVar2 = rch.e;
                if (t3aVar2.c(qpbVar2) == null) {
                    t3aVar2.f(qpbVar2, new Long(j));
                    Long l = (Long) t3aVar2.c(rch.b);
                    long jLongValue = l != null ? l.longValue() : 0L;
                    if (jLongValue != 0 && j - jLongValue > 604800000) {
                        qpb qpbVar3 = rch.c;
                        Set set = (Set) t3aVar2.c(qpbVar3);
                        if (set == null) {
                            set = tp4.q;
                        }
                        t3aVar2.f(qpbVar3, cce.n0(set, (LinkedHashSet) obj2));
                    }
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ib8(byte b, long j, ja3 ja3Var, Object obj) {
        super(2, ja3Var);
        this.w = b;
        this.y = j;
        this.z = obj;
    }
}
