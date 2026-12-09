package defpackage;

import android.content.Context;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class ju6 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju6(Context context, ahk ahkVar, String str, e4a e4aVar, e4a e4aVar2, e4a e4aVar3, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.z = context;
        this.A = ahkVar;
        this.B = str;
        this.x = e4aVar;
        this.y = e4aVar2;
        this.C = e4aVar3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((ju6) v((ja3) obj2, (hc3) obj)).x(woiVar);
                break;
            case 1:
                ((ju6) v((ja3) obj2, (hc3) obj)).x(woiVar);
                break;
            case 2:
                ((ju6) v((ja3) obj2, (bjd) obj)).x(woiVar);
                break;
            case 3:
                ((ju6) v((ja3) obj2, (bjd) obj)).x(woiVar);
                break;
            case 4:
                ((ju6) v((ja3) obj2, (bjd) obj)).x(woiVar);
                break;
            default:
                ((ju6) v((ja3) obj2, (hc3) obj)).x(woiVar);
                break;
        }
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.y;
        Object obj3 = this.x;
        Object obj4 = this.C;
        Object obj5 = this.B;
        Object obj6 = this.A;
        switch (b) {
            case 0:
                ju6 ju6Var = new ju6((yz) obj6, (rma) obj4, (yz) obj5, (e4a) obj3, (e4a) obj2, ja3Var);
                ju6Var.z = obj;
                return ju6Var;
            case 1:
                return new ju6((Context) this.z, (ahk) obj6, (String) obj5, (e4a) obj3, (e4a) obj2, (e4a) obj4, ja3Var);
            case 2:
                ju6 ju6Var2 = new ju6(obj6, obj5, (Serializable) obj4, obj3, (Serializable) obj2, ja3Var, (byte) 2);
                ju6Var2.z = obj;
                return ju6Var2;
            case 3:
                ju6 ju6Var3 = new ju6(obj6, obj5, (Serializable) obj4, obj3, (Serializable) obj2, ja3Var, (byte) 3);
                ju6Var3.z = obj;
                return ju6Var3;
            case 4:
                ju6 ju6Var4 = new ju6(obj6, obj5, (Serializable) obj4, obj3, (Serializable) obj2, ja3Var, (byte) 4);
                ju6Var4.z = obj;
                return ju6Var4;
            default:
                ju6 ju6Var5 = new ju6(obj6, obj5, (Serializable) obj4, obj3, (Serializable) obj2, ja3Var, (byte) 5);
                ju6Var5.z = obj;
                return ju6Var5;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        byte b2 = 5;
        Object obj2 = this.A;
        byte b3 = 4;
        woi woiVar = woi.a;
        byte b4 = 3;
        Object obj3 = this.y;
        Object obj4 = this.x;
        Object obj5 = this.C;
        Object obj6 = this.B;
        switch (b) {
            case 0:
                rma rmaVar = (rma) obj5;
                yz yzVar = (yz) obj6;
                e4a e4aVar = (e4a) obj4;
                hc3 hc3Var = (hc3) this.z;
                d26.N(obj);
                yz yzVar2 = (yz) obj2;
                ja3 ja3Var = null;
                if (((Number) yzVar2.d()).floatValue() > 1.5f) {
                    i53.A(hc3Var, null, null, new om1(yzVar2, ja3Var, b4), 3);
                    i53.A(hc3Var, null, null, new om1(yzVar, ja3Var, b3), 3);
                } else {
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (rmaVar.a >> 32)) - (((int) (as4.t(e4aVar) >> 32)) / 2.0f))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (rmaVar.a & 4294967295L)) - (((int) (((a57) e4aVar.getValue()).a & 4294967295L)) / 2.0f))) & 4294967295L);
                    e4a e4aVar2 = (e4a) obj3;
                    long jS = as4.s(e4aVar, e4aVar2, (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))) * 1.5f)) << 32) | (((long) Float.floatToRawIntBits((-Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L))) * 1.5f)) & 4294967295L), 2.5f);
                    i53.A(hc3Var, null, null, new om1(yzVar2, ja3Var, b2), 3);
                    i53.A(hc3Var, null, null, new iu6(yzVar, jS, ja3Var, (byte) 0), 3);
                }
                return woiVar;
            case 1:
                d26.N(obj);
                vjk vjkVar = new vjk((Context) this.z, (byte) 20);
                vjkVar.j(1, "controls");
                vjkVar.j(1, "fs");
                hr6 hr6Var = new hr6((JSONObject) vjkVar.q, (byte) 0);
                ahk ahkVar = (ahk) obj2;
                z17 z17Var = new z17((String) obj6, (e4a) obj4, (e4a) obj3, (e4a) obj5);
                ahkVar.getClass();
                if (ahkVar.u) {
                    ds.r("YouTubePlayerView: If you want to initialize this view manually, you need to set 'enableAutomaticInitialization' to false.");
                    return null;
                }
                jq7 jq7Var = ahkVar.t;
                jq7Var.getClass();
                jq7Var.a(z17Var, true, hr6Var, null);
                return woiVar;
            case 2:
                bjd bjdVar = (bjd) this.z;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        UPDATE local_lists\n        SET backend_id = ?, slug = ?, share_link = ?, updated_at = ?\n        WHERE local_id = ?\n    ");
                try {
                    jjdVarF0.A(1, (String) obj2);
                    jjdVarF0.A(2, (String) obj6);
                    String str = (String) obj5;
                    if (str == null) {
                        jjdVarF0.j(3);
                    } else {
                        jjdVarF0.A(3, str);
                    }
                    jjdVarF0.A(4, (String) obj4);
                    jjdVarF0.A(5, (String) obj3);
                    jjdVarF0.Z();
                    return woiVar;
                } finally {
                    jjdVarF0.close();
                }
            case 3:
                bjd bjdVar2 = (bjd) this.z;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("UPDATE movies SET\n        title = CASE WHEN title = '' THEN ? ELSE title END,\n        year = COALESCE(year, ?),\n        tmdb_id = COALESCE(tmdb_id, ?),\n        imdb_id = COALESCE(imdb_id, ?)\n        WHERE backend_id = ?");
                try {
                    jjdVarF1.A(1, (String) obj2);
                    Integer num = (Integer) obj6;
                    if (num == null) {
                        jjdVarF1.j(2);
                    } else {
                        jjdVarF1.e(2, num.intValue());
                    }
                    Integer num2 = (Integer) obj5;
                    if (num2 == null) {
                        jjdVarF1.j(3);
                    } else {
                        jjdVarF1.e(3, num2.intValue());
                    }
                    String str2 = (String) obj4;
                    if (str2 == null) {
                        jjdVarF1.j(4);
                    } else {
                        jjdVarF1.A(4, str2);
                    }
                    jjdVarF1.A(5, (String) obj3);
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            case 4:
                d3j d3jVar = (d3j) obj6;
                bjd bjdVar3 = (bjd) this.z;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("\n        UPDATE movies SET\n            watch_state = ?,\n            watched_at = CASE WHEN ? = 'WATCHED' AND watched_at IS NULL THEN ? ELSE watched_at END,\n            watchlisted_at = CASE WHEN ? = 'WATCHLIST' AND watchlisted_at IS NULL THEN ? ELSE watchlisted_at END\n        WHERE backend_id = ?\n        AND (\n            (watch_state = 'DEFAULT' AND ? != 'DEFAULT')\n            OR (watch_state = 'WATCHLIST' AND ? = 'WATCHED')\n        )\n    ");
                try {
                    jjdVarF2.A(1, hi2.n(d3jVar));
                    jjdVarF2.A(2, d3jVar.name());
                    String str3 = (String) obj5;
                    if (str3 == null) {
                        jjdVarF2.j(3);
                    } else {
                        jjdVarF2.A(3, str3);
                    }
                    jjdVarF2.A(4, d3jVar.name());
                    String str4 = (String) obj4;
                    if (str4 == null) {
                        jjdVarF2.j(5);
                    } else {
                        jjdVarF2.A(5, str4);
                    }
                    jjdVarF2.A(6, (String) obj3);
                    jjdVarF2.A(7, d3jVar.name());
                    jjdVarF2.A(8, d3jVar.name());
                    jjdVarF2.Z();
                    return woiVar;
                } finally {
                    jjdVarF2.close();
                }
            default:
                hc3 hc3Var2 = (hc3) this.z;
                d26.N(obj);
                int i = r8e.a;
                q8e q8eVar = new q8e(4);
                List list = (List) obj2;
                qgh qghVar = (qgh) obj6;
                AtomicInteger atomicInteger = (AtomicInteger) obj5;
                ut5 ut5Var = (ut5) obj4;
                AtomicInteger atomicInteger2 = (AtomicInteger) obj3;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    i53.A(hc3Var2, null, null, new pgh(q8eVar, (w68) it.next(), qghVar, atomicInteger, ut5Var, atomicInteger2, list, null), 3);
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju6(yz yzVar, rma rmaVar, yz yzVar2, e4a e4aVar, e4a e4aVar2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.A = yzVar;
        this.C = rmaVar;
        this.B = yzVar2;
        this.x = e4aVar;
        this.y = e4aVar2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ju6(Object obj, Object obj2, Serializable serializable, Object obj3, Serializable serializable2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
        this.B = obj2;
        this.C = serializable;
        this.x = obj3;
        this.y = serializable2;
    }
}
