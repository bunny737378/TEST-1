package defpackage;

import java.io.Serializable;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class j45 extends ojg implements ut5 {
    public final /* synthetic */ Serializable A;
    public final /* synthetic */ int B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Serializable E;
    public final /* synthetic */ byte w = 1;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j45(String str, Integer num, Integer num2, String str2, Integer num3, String str3, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = str;
        this.C = num;
        this.D = num2;
        this.z = str2;
        this.E = num3;
        this.A = str3;
        this.B = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((j45) v((ja3) obj2, (bjd) obj)).x(woiVar);
                break;
            case 1:
                ((j45) v((ja3) obj2, (bjd) obj)).x(woiVar);
                break;
            default:
                ((j45) v((ja3) obj2, (hc3) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Serializable serializable = this.E;
        Object obj2 = this.D;
        Object obj3 = this.C;
        Serializable serializable2 = this.A;
        Object obj4 = this.z;
        Object obj5 = this.y;
        switch (b) {
            case 0:
                j45 j45Var = new j45((String) obj5, (String) obj4, this.B, (Long) obj3, (String) serializable2, (m45) obj2, (wh9) serializable, ja3Var);
                j45Var.x = obj;
                return j45Var;
            case 1:
                j45 j45Var2 = new j45((String) obj5, (Integer) obj3, (Integer) obj2, (String) obj4, (Integer) serializable, (String) serializable2, this.B, ja3Var);
                j45Var2.x = obj;
                return j45Var2;
            default:
                j45 j45Var3 = new j45((List) obj5, (wci) obj4, (AtomicInteger) serializable2, this.B, (f1i) obj3, (q8e) obj2, (AtomicInteger) serializable, ja3Var);
                j45Var3.x = obj;
                return j45Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        Object obj2 = this.D;
        woi woiVar = woi.a;
        Serializable serializable = this.E;
        Object obj3 = this.C;
        int i = this.B;
        Object obj4 = this.y;
        Object obj5 = this.z;
        Serializable serializable2 = this.A;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        UPDATE favourite_items SET\n            listed_at = ?,\n            notes = ?,\n            rank = ?,\n            list_item_id = ?,\n            remote_confirmed = 1\n        WHERE backend_id = ? AND item_media_type = ?\n        ");
                try {
                    jjdVarF0.A(1, (String) obj4);
                    String str = (String) obj5;
                    if (str == null) {
                        jjdVarF0.j(2);
                    } else {
                        jjdVarF0.A(2, str);
                    }
                    jjdVarF0.e(3, i);
                    Long l = (Long) obj3;
                    if (l == null) {
                        jjdVarF0.j(4);
                    } else {
                        jjdVarF0.e(4, l.longValue());
                    }
                    jjdVarF0.A(5, (String) serializable2);
                    jjdVarF0.A(6, hi2.j((wh9) serializable));
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("\n        UPDATE seasons SET\n            backend_id = COALESCE(?, backend_id),\n            tmdb_id = COALESCE(?, tmdb_id),\n            aired_episodes = COALESCE(?, aired_episodes),\n            last_watched_at = ?,\n            completed_episodes = COALESCE(?, completed_episodes)\n        WHERE show_backend_id = ? AND season_number = ?\n    ");
                try {
                    String str2 = (String) obj4;
                    if (str2 == null) {
                        jjdVarF1.j(1);
                    } else {
                        jjdVarF1.A(1, str2);
                    }
                    Integer num = (Integer) obj3;
                    if (num == null) {
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.e(2, num.intValue());
                    }
                    Integer num2 = (Integer) obj2;
                    if (num2 == null) {
                        jjdVarF1.j(3);
                    } else {
                        jjdVarF1.e(3, num2.intValue());
                    }
                    String str3 = (String) obj5;
                    if (str3 == null) {
                        jjdVarF1.j(4);
                    } else {
                        jjdVarF1.A(4, str3);
                    }
                    Integer num3 = (Integer) serializable;
                    if (num3 == null) {
                        jjdVarF1.j(5);
                    } else {
                        jjdVarF1.e(5, num3.intValue());
                    }
                    jjdVarF1.A(6, (String) serializable2);
                    jjdVarF1.e(7, i);
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            default:
                AtomicInteger atomicInteger = (AtomicInteger) serializable2;
                wci wciVar = (wci) obj5;
                hc3 hc3Var = (hc3) this.x;
                d26.N(obj);
                for (u38 u38Var : (List) obj4) {
                    wh9 wh9Var = u38Var.b;
                    if (wh9Var == wh9.t || wh9Var == wh9.u) {
                        f1i f1iVar = (f1i) obj3;
                        wci wciVar2 = wciVar;
                        r0i r0iVar = new r0i(wciVar2, atomicInteger, this.B, f1iVar, u38Var, (AtomicInteger) serializable, null);
                        Set set = f1i.r;
                        f1iVar.getClass();
                        i53.A(hc3Var, null, null, new ji((q8e) obj2, r0iVar, f1iVar, (ja3) null), 3);
                        wciVar = wciVar2;
                    } else {
                        wciVar.g(new Integer(atomicInteger.addAndGet(1)), new Integer(i), null);
                    }
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j45(String str, String str2, int i, Long l, String str3, m45 m45Var, wh9 wh9Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = str;
        this.z = str2;
        this.B = i;
        this.C = l;
        this.A = str3;
        this.D = m45Var;
        this.E = wh9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j45(List list, wci wciVar, AtomicInteger atomicInteger, int i, f1i f1iVar, q8e q8eVar, AtomicInteger atomicInteger2, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = list;
        this.z = wciVar;
        this.A = atomicInteger;
        this.B = i;
        this.C = f1iVar;
        this.D = q8eVar;
        this.E = atomicInteger2;
    }
}
