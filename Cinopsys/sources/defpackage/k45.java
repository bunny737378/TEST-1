package defpackage;

import android.util.Log;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public final class k45 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ int y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k45(qpc qpcVar, g4d g4dVar, int i, qcb qcbVar, Date date, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.x = qpcVar;
        this.z = g4dVar;
        this.y = i;
        this.B = qcbVar;
        this.A = date;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((k45) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((k45) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 2:
                return ((k45) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                ((k45) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.A;
        Object obj3 = this.B;
        Object obj4 = this.z;
        switch (b) {
            case 0:
                k45 k45Var = new k45(this.y, (String) obj4, obj3, (wh9) obj2, ja3Var, (byte) 0);
                k45Var.x = obj;
                return k45Var;
            case 1:
                k45 k45Var2 = new k45(this.y, (String) obj4, obj3, (wh9) obj2, ja3Var, (byte) 1);
                k45Var2.x = obj;
                return k45Var2;
            case 2:
                return new k45((qpc) this.x, (g4d) obj4, this.y, (qcb) obj3, (Date) obj2, ja3Var);
            default:
                k45 k45Var3 = new k45((String) obj4, (Integer) obj3, (String) obj2, this.y, ja3Var);
                k45Var3.x = obj;
                return k45Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        g4d g4dVar;
        int i;
        switch (this.w) {
            case 0:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("UPDATE favourite_items SET rank = ? WHERE backend_id = ? AND item_media_type = ?");
                try {
                    jjdVarF0.e(1, this.y);
                    jjdVarF0.A(2, (String) this.z);
                    jjdVarF0.A(3, hi2.j((wh9) this.A));
                    jjdVarF0.Z();
                    return woi.a;
                } finally {
                    jjdVarF0.close();
                }
            case 1:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("UPDATE media_cache SET tmdb_id = ?, cached_at = 0 WHERE backend_id = ? AND media_type = ?");
                try {
                    jjdVarF1.e(1, this.y);
                    jjdVarF1.A(2, (String) this.z);
                    jjdVarF1.A(3, ((wh9) this.A).name());
                    jjdVarF1.Z();
                    return woi.a;
                } finally {
                    jjdVarF1.close();
                }
            case 2:
                d26.N(obj);
                try {
                    try {
                        try {
                            o4d o4dVar = r4d.Companion;
                            byte[] bArr = ((qpc) this.x).a;
                            o4dVar.getClass();
                            r4d r4dVar = (r4d) dc7.a.b(o4dVar.serializer(), edg.t0(bArr));
                            g4d g4dVar2 = (g4d) this.z;
                            Object obj2 = g4dVar2.o;
                            int i2 = this.y;
                            qcb qcbVar = (qcb) this.B;
                            qpc qpcVar = (qpc) this.x;
                            Date date = (Date) this.A;
                            synchronized (obj2) {
                                if (g4dVar2.n.get() != i2) {
                                    woi woiVar = woi.a;
                                    ((g4d) this.z).k(this.y);
                                    return woiVar;
                                }
                                g4dVar2.h(qcbVar, r4dVar, qpcVar, date);
                                g4dVar = (g4d) this.z;
                                i = this.y;
                                g4dVar.k(i);
                                return woi.a;
                            }
                        } catch (o9e e) {
                            Log.e("[Purchases] - ERROR", "Failed to parse remote config response. Keeping the cached configuration.", e);
                            g4dVar = (g4d) this.z;
                            i = this.y;
                            int i3 = g4d.x;
                        }
                    } catch (rpc e2) {
                        Log.e("[Purchases] - ERROR", "Failed to decode remote config response. Keeping the cached configuration.", e2);
                        g4dVar = (g4d) this.z;
                        i = this.y;
                        int i4 = g4d.x;
                    }
                } catch (Throwable th) {
                    g4d g4dVar3 = (g4d) this.z;
                    int i5 = this.y;
                    int i6 = g4d.x;
                    g4dVar3.k(i5);
                    throw th;
                }
                break;
            default:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("\n        UPDATE seasons SET\n        backend_id = COALESCE(?, backend_id),\n        tmdb_id = COALESCE(?, tmdb_id)\n        WHERE show_backend_id = ? AND season_number = ?\n    ");
                try {
                    String str = (String) this.z;
                    if (str == null) {
                        jjdVarF2.j(1);
                    } else {
                        jjdVarF2.A(1, str);
                    }
                    Integer num = (Integer) this.B;
                    if (num == null) {
                        jjdVarF2.j(2);
                    } else {
                        jjdVarF2.e(2, num.intValue());
                    }
                    jjdVarF2.A(3, (String) this.A);
                    jjdVarF2.e(4, this.y);
                    jjdVarF2.Z();
                    return woi.a;
                } finally {
                    jjdVarF2.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k45(int i, String str, Object obj, wh9 wh9Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = i;
        this.z = str;
        this.B = obj;
        this.A = wh9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k45(String str, Integer num, String str2, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.z = str;
        this.B = num;
        this.A = str2;
        this.y = i;
    }
}
