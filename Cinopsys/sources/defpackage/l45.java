package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class l45 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ byte w = 3;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l45(zk zkVar, dj4 dj4Var, String str, String str2, gl glVar, hc3 hc3Var, cyf cyfVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = zkVar;
        this.A = dj4Var;
        this.x = str;
        this.y = str2;
        this.B = glVar;
        this.C = hc3Var;
        this.D = cyfVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((l45) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((l45) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 2:
                ((l45) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 3:
                ((l45) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            default:
                return ((l45) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.D;
        Object obj3 = this.C;
        Object obj4 = this.B;
        Object obj5 = this.A;
        Object obj6 = this.y;
        Object obj7 = this.x;
        switch (b) {
            case 0:
                l45 l45Var = new l45((String) obj7, (String) obj6, (Long) obj4, (String) obj5, (m45) obj3, (wh9) obj2, ja3Var);
                l45Var.z = obj;
                return l45Var;
            case 1:
                return new l45((zk) this.z, (dj4) obj5, (String) obj7, (String) obj6, (gl) obj4, (hc3) obj3, (cyf) obj2, ja3Var);
            case 2:
                l45 l45Var2 = new l45((Integer) obj4, (String) obj7, (Integer) obj3, (Double) obj2, (String) obj6, (String) obj5, ja3Var);
                l45Var2.z = obj;
                return l45Var2;
            case 3:
                return new l45((e4a) this.z, (yj2) obj7, (e4a) obj6, (e4a) obj5, (e4a) obj4, (e4a) obj3, (e4a) obj2, ja3Var);
            default:
                l45 l45Var3 = new l45((List) obj7, (q8e) obj6, (etj) obj5, (zrj) obj4, (z25) obj3, (List) obj2, ja3Var);
                l45Var3.z = obj;
                return l45Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        String str;
        byte b = this.w;
        ja3 ja3Var = null;
        byte b2 = 1;
        woi woiVar = woi.a;
        Object obj2 = this.C;
        Object obj3 = this.D;
        Object obj4 = this.y;
        Object obj5 = this.x;
        Object obj6 = this.A;
        Object obj7 = this.B;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.z;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        UPDATE favourite_items SET\n            listed_at = ?,\n            notes = ?,\n            list_item_id = ?,\n            remote_confirmed = 1\n        WHERE backend_id = ? AND item_media_type = ?\n        ");
                try {
                    jjdVarF0.A(1, (String) obj5);
                    String str2 = (String) obj4;
                    if (str2 == null) {
                        jjdVarF0.j(2);
                    } else {
                        jjdVarF0.A(2, str2);
                    }
                    Long l = (Long) obj7;
                    if (l == null) {
                        jjdVarF0.j(3);
                    } else {
                        jjdVarF0.e(3, l.longValue());
                    }
                    jjdVarF0.A(4, (String) obj6);
                    jjdVarF0.A(5, hi2.j((wh9) obj3));
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                gl glVar = (gl) obj7;
                d26.N(obj);
                if (((zk) this.z).p) {
                    dj4 dj4Var = (dj4) obj6;
                    if (dj4Var instanceof bj4) {
                        str = (String) obj5;
                    } else if (dj4Var instanceof zi4) {
                        str = (String) obj4;
                        if (((zi4) dj4Var).a) {
                            str = null;
                        }
                    }
                    glVar.e(ck.a);
                    ((c46) glVar.f).e();
                    if (str != null) {
                        i53.A((hc3) obj2, null, null, new g93((cyf) obj3, str, ja3Var, b2), 3);
                    }
                }
                return woiVar;
            case 2:
                bjd bjdVar2 = (bjd) this.z;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("UPDATE movies SET\n              tmdb_id = COALESCE(?, tmdb_id),\n              imdb_id = COALESCE(?, imdb_id),\n              runtime = COALESCE(?, runtime),\n              rating = COALESCE(?, rating),\n              release_date = COALESCE(?, release_date)\n              WHERE backend_id = ?");
                try {
                    Integer num = (Integer) obj7;
                    if (num == null) {
                        jjdVarF1.j(1);
                    } else {
                        jjdVarF1.e(1, num.intValue());
                    }
                    String str3 = (String) obj5;
                    if (str3 == null) {
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.A(2, str3);
                    }
                    Integer num2 = (Integer) obj2;
                    if (num2 == null) {
                        jjdVarF1.j(3);
                    } else {
                        jjdVarF1.e(3, num2.intValue());
                    }
                    Double d = (Double) obj3;
                    if (d == null) {
                        jjdVarF1.j(4);
                    } else {
                        jjdVarF1.h(d.doubleValue(), 4);
                    }
                    String str4 = (String) obj4;
                    if (str4 == null) {
                        jjdVarF1.j(5);
                    } else {
                        jjdVarF1.A(5, str4);
                    }
                    jjdVarF1.A(6, (String) obj6);
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            case 3:
                e4a e4aVar = (e4a) obj3;
                e4a e4aVar2 = (e4a) obj2;
                e4a e4aVar3 = (e4a) obj7;
                d26.N(obj);
                e4a e4aVar4 = (e4a) obj4;
                float f = h9c.a;
                e4a e4aVar5 = (e4a) obj6;
                if (((lcc) e4aVar4.getValue()).o0 == ((a1a) e4aVar5.getValue()) && ((lcc) e4aVar4.getValue()).p0 == ((i1f) e4aVar3.getValue()) && ((lcc) e4aVar4.getValue()).q0 == ((i1f) e4aVar2.getValue()) && ((lcc) e4aVar4.getValue()).b0 == ((v58) e4aVar.getValue())) {
                    b2 = 0;
                }
                e4aVar5.setValue(((lcc) e4aVar4.getValue()).o0);
                e4aVar3.setValue(((lcc) e4aVar4.getValue()).p0);
                e4aVar2.setValue(((lcc) e4aVar4.getValue()).q0);
                e4aVar.setValue(((lcc) e4aVar4.getValue()).b0);
                if (b2 != 0) {
                    ((e4a) this.z).setValue(Boolean.FALSE);
                    ((yj2) obj5).f(0.0f);
                }
                return woiVar;
            default:
                zrj zrjVar = (zrj) obj7;
                etj etjVar = (etj) obj6;
                hc3 hc3Var = (hc3) this.z;
                d26.N(obj);
                Iterator it = ((List) obj5).iterator();
                while (it.hasNext()) {
                    i53.A(hc3Var, null, null, new pu2((q8e) obj4, (Object) etjVar, it.next(), (Object) zrjVar, (ja3) null, (byte) 6), 3);
                }
                return i53.A(hc3Var, null, null, new y7a(obj2, obj3, (Object) etjVar, (Object) zrjVar, (ja3) null, (byte) 27), 3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l45(e4a e4aVar, yj2 yj2Var, e4a e4aVar2, e4a e4aVar3, e4a e4aVar4, e4a e4aVar5, e4a e4aVar6, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = e4aVar;
        this.x = yj2Var;
        this.y = e4aVar2;
        this.A = e4aVar3;
        this.B = e4aVar4;
        this.C = e4aVar5;
        this.D = e4aVar6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l45(Integer num, String str, Integer num2, Double d, String str2, String str3, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = num;
        this.x = str;
        this.C = num2;
        this.D = d;
        this.y = str2;
        this.A = str3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l45(String str, String str2, Long l, String str3, m45 m45Var, wh9 wh9Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = str;
        this.y = str2;
        this.B = l;
        this.A = str3;
        this.C = m45Var;
        this.D = wh9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l45(List list, q8e q8eVar, etj etjVar, zrj zrjVar, z25 z25Var, List list2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = list;
        this.y = q8eVar;
        this.A = etjVar;
        this.B = zrjVar;
        this.C = z25Var;
        this.D = list2;
    }
}
