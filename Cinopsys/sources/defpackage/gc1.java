package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class gc1 extends ojg implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gc1(Object obj, Object obj2, Object obj3, Serializable serializable, Object obj4, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = obj;
        this.y = obj2;
        this.z = obj3;
        this.A = serializable;
        this.B = obj4;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((gc1) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 1:
                return ((gc1) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                ((gc1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 3:
                return ((gc1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 4:
                ((gc1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 5:
                return ((gc1) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                ((gc1) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 7:
                ((gc1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
            case 8:
                ((gc1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 9:
                return ((gc1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                ((gc1) v((ja3) obj2, (bjd) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        Object obj3 = this.B;
        Object obj4 = this.A;
        Object obj5 = this.y;
        switch (b) {
            case 0:
                gc1 gc1Var = new gc1(obj5, obj2, obj4, obj3, ja3Var, (byte) 0);
                gc1Var.x = obj;
                return gc1Var;
            case 1:
                gc1 gc1Var2 = new gc1(obj5, obj2, obj4, obj3, ja3Var, (byte) 1);
                gc1Var2.x = obj;
                return gc1Var2;
            case 2:
                return new gc1((Long) this.x, (vv1) obj5, (qq3) obj2, (Locale) obj4, (y3h) obj3, ja3Var, (byte) 2);
            case 3:
                gc1 gc1Var3 = new gc1(obj2, (Enum) obj4, (wh9) obj3, (String) obj5, ja3Var, (byte) 3);
                gc1Var3.x = obj;
                return gc1Var3;
            case 4:
                gc1 gc1Var4 = new gc1(obj5, obj2, obj4, obj3, ja3Var, (byte) 4);
                gc1Var4.x = obj;
                return gc1Var4;
            case 5:
                return new gc1((s98) this.x, (Uri) obj5, (o1d) obj2, (o1d) obj4, (sc2) obj3, ja3Var, (byte) 5);
            case 6:
                gc1 gc1Var5 = new gc1((Collection) obj4, (vc8) obj3, (String) obj5, (String) obj2, ja3Var);
                gc1Var5.x = obj;
                return gc1Var5;
            case 7:
                gc1 gc1Var6 = new gc1(obj5, obj2, obj4, obj3, ja3Var, (byte) 7);
                gc1Var6.x = obj;
                return gc1Var6;
            case 8:
                gc1 gc1Var7 = new gc1(obj5, obj2, obj4, obj3, ja3Var, (byte) 8);
                gc1Var7.x = obj;
                return gc1Var7;
            case 9:
                gc1 gc1Var8 = new gc1(obj2, (Enum) obj4, (wh9) obj3, (String) obj5, ja3Var, (byte) 9);
                gc1Var8.x = obj;
                return gc1Var8;
            default:
                gc1 gc1Var9 = new gc1((String) obj5, (Integer) obj4, (Integer) obj3, (String) obj2, ja3Var);
                gc1Var9.x = obj;
                return gc1Var9;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        byte b = this.w;
        boolean z = false;
        z = false;
        int i = 2;
        woi woiVar = woi.a;
        Object obj2 = this.z;
        Object obj3 = this.B;
        Object obj4 = this.A;
        Object obj5 = this.y;
        switch (b) {
            case 0:
                yc1 yc1Var = (yc1) obj3;
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                String str = (String) obj5;
                if (str != null) {
                    t3aVar.e(yc1Var.c, str);
                }
                String str2 = (String) obj2;
                if (str2 != null) {
                    t3aVar.e(yc1Var.d, str2);
                }
                String str3 = (String) obj4;
                if (str3 != null) {
                    t3aVar.e(yc1Var.e, str3);
                }
                return woiVar;
            case 1:
                hc3 hc3Var = (hc3) this.x;
                d26.N(obj);
                mo1 mo1Var = (mo1) obj5;
                ja3 ja3Var = null;
                i53.A(hc3Var, null, null, new c0((Object) mo1Var, obj2, obj4, ja3Var, (byte) 16), 3);
                return i53.A(hc3Var, null, null, new a0((byte) 14, ja3Var, (Object) mo1Var, obj3), 3);
            case 2:
                d26.N(obj);
                Long l = (Long) this.x;
                if (l != null) {
                    y3h y3hVar = (y3h) obj3;
                    f4b f4bVar = y3hVar.c;
                    String strA = ((vv1) obj5).a(l.longValue(), ((qq3) obj2).c, (Locale) obj4);
                    if (!e77.i(y3hVar.c().u.toString(), strA)) {
                        syf syfVarR = xw2.r();
                        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
                        syf syfVarU = xw2.u(syfVarR);
                        try {
                            boolean zBooleanValue = ((Boolean) f4bVar.getValue()).booleanValue();
                            xw2.x(syfVarR, syfVarU, gt5VarE);
                            if (zBooleanValue) {
                                m17.c("TextFieldState does not support concurrent or nested editing.");
                            }
                            f4bVar.setValue(Boolean.TRUE);
                            q0h q0hVar = new q0h(y3hVar.c(), null, null, null, 14);
                            try {
                                q0hVar.c(0, q0hVar.u.length(), strA);
                                q6e.K(q0hVar);
                                y3hVar.a(q0hVar);
                            } finally {
                                f4bVar.setValue(Boolean.FALSE);
                                y3hVar.f(false);
                            }
                        } catch (Throwable th) {
                            xw2.x(syfVarR, syfVarU, gt5VarE);
                            throw th;
                        }
                    }
                }
                return woiVar;
            case 3:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("\n        SELECT EXISTS(\n            SELECT 1 FROM hidden_items\n            WHERE section = ?\n            AND media_type = ?\n            AND backend_id = ?\n            AND season_number = ?\n        )\n    ");
                try {
                    jjdVarF0.A(1, ((de6) obj4).name());
                    jjdVarF0.A(2, ((wh9) obj3).name());
                    jjdVarF0.A(3, (String) obj5);
                    jjdVarF0.e(4, -1L);
                    if (jjdVarF0.Z() && ((int) jjdVarF0.getLong(0)) != 0) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                } finally {
                    jjdVarF0.close();
                }
            case 4:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0((String) obj5);
                try {
                    jjdVarF1.A(1, hi2.i((de6) obj4));
                    Iterator it = ((List) obj3).iterator();
                    while (it.hasNext()) {
                        jjdVarF1.A(i, (String) it.next());
                        i++;
                    }
                    jjdVarF1.Z();
                    return woiVar;
                } finally {
                    jjdVarF1.close();
                }
            case 5:
                d26.N(obj);
                s98 s98Var = (s98) this.x;
                s98Var.getClass();
                Context context = s98Var.b;
                z1d z1dVar = n98.a;
                gu3 gu3Var = gu3.a;
                String strP = lra.p("cinopsys_backup_", gu3.c(gu3.A(), gu3.J(), ""), ".json.gz");
                ((o1d) obj4).q = strP;
                Uri uri = (Uri) obj5;
                try {
                    ContentResolver contentResolver = context.getContentResolver();
                    Uri uriBuildChildDocumentsUriUsingTree = DocumentsContract.buildChildDocumentsUriUsingTree(uri, DocumentsContract.getTreeDocumentId(uri));
                    uriBuildChildDocumentsUriUsingTree.getClass();
                    Uri uriCreateDocument = DocumentsContract.createDocument(contentResolver, uriBuildChildDocumentsUriUsingTree, "application/gzip", strP);
                    if (uriCreateDocument == null) {
                        ds.r("Could not create backup file");
                        return null;
                    }
                    ((o1d) obj2).q = uriCreateDocument;
                    OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriCreateDocument, "wt");
                    if (outputStreamOpenOutputStream == null) {
                        ds.r("Could not open output stream");
                        return null;
                    }
                    sc2 sc2Var = (sc2) obj3;
                    try {
                        g71 g71Var = s98Var.c;
                        jva jvaVar = new jva(outputStreamOpenOutputStream, new kbh());
                        g71Var.getClass();
                        g71.r(sc2Var, jvaVar);
                        outputStreamOpenOutputStream.close();
                        return uriCreateDocument;
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            nal.g(outputStreamOpenOutputStream, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    throw new d41(th4, false);
                }
            case 6:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                Object obj6 = (String) obj5;
                String str4 = (String) obj2;
                for (wv0 wv0Var : (Collection) obj4) {
                    ArrayList arrayList = vc8.j;
                    qpb qpbVarB = vc8.b(wv0Var);
                    if (obj6 == null) {
                        t3aVar2.d(qpbVarB);
                    } else {
                        t3aVar2.getClass();
                        t3aVar2.f(qpbVarB, obj6);
                        if (str4 != null && !xcg.X0(str4)) {
                            t3aVar2.f(new qpb(ul8.T(wv0Var, "local_profile_avatar_recipe")), str4);
                        }
                        t3aVar2.d(vc8.d(wv0Var));
                    }
                    t3aVar2.d(new qpb(ul8.T(wv0Var, "local_profile_avatar_recipe")));
                    t3aVar2.d(vc8.d(wv0Var));
                }
                return woiVar;
            case 7:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("\n        UPDATE shows SET\n            airs_day = COALESCE(?, airs_day),\n            airs_time = COALESCE(?, airs_time),\n            airs_timezone = COALESCE(?, airs_timezone)\n        WHERE backend_id = ?\n    ");
                try {
                    String str5 = (String) obj5;
                    if (str5 == null) {
                        jjdVarF2.j(1);
                    } else {
                        jjdVarF2.A(1, str5);
                    }
                    String str6 = (String) obj2;
                    if (str6 == null) {
                        jjdVarF2.j(2);
                    } else {
                        jjdVarF2.A(2, str6);
                    }
                    String str7 = (String) obj4;
                    if (str7 == null) {
                        jjdVarF2.j(3);
                    } else {
                        jjdVarF2.A(3, str7);
                    }
                    jjdVarF2.A(4, (String) obj3);
                    jjdVarF2.Z();
                    return woiVar;
                } finally {
                    jjdVarF2.close();
                }
            case 8:
                hc3 hc3Var2 = (hc3) this.x;
                d26.N(obj);
                q8e q8eVar = (q8e) obj2;
                i23 i23Var = (i23) obj4;
                wmf wmfVar = (wmf) obj3;
                Iterator it2 = ((List) obj5).iterator();
                while (it2.hasNext()) {
                    i53.A(hc3Var2, null, null, new pu2(q8eVar, (Object) i23Var, it2.next(), (Object) wmfVar, (ja3) null, (byte) 5), 3);
                }
                return woiVar;
            case 9:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("\n        SELECT COUNT(*) FROM sync_queue\n        WHERE operation_type = ?\n        AND media_type = ?\n        AND backend_id = ?\n    ");
                try {
                    jjdVarF3.A(1, ((rmg) obj4).name());
                    jjdVarF3.A(2, ((wh9) obj3).name());
                    jjdVarF3.A(3, (String) obj5);
                    return lra.l(jjdVarF3, jjdVarF3.Z() ? (int) jjdVarF3.getLong(0) : 0);
                } catch (Throwable th5) {
                    jjdVarF3.close();
                    throw th5;
                }
            default:
                String str8 = (String) obj5;
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("UPDATE watch_history SET watched_at = ?, watched_hour = ?, watched_day_of_week = ? WHERE backend_history_id = ? AND watched_at != ?");
                try {
                    jjdVarF4.A(1, str8);
                    Integer num = (Integer) obj4;
                    if (num == null) {
                        jjdVarF4.j(2);
                    } else {
                        jjdVarF4.e(2, num.intValue());
                    }
                    Integer num2 = (Integer) obj3;
                    if (num2 == null) {
                        jjdVarF4.j(3);
                    } else {
                        jjdVarF4.e(3, num2.intValue());
                    }
                    jjdVarF4.A(4, (String) obj2);
                    jjdVarF4.A(5, str8);
                    jjdVarF4.Z();
                    return woiVar;
                } finally {
                    jjdVarF4.close();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gc1(Object obj, Enum r2, wh9 wh9Var, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
        this.A = r2;
        this.B = wh9Var;
        this.y = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gc1(Object obj, Object obj2, Object obj3, Object obj4, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
        this.A = obj3;
        this.B = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc1(String str, Integer num, Integer num2, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 10;
        this.y = str;
        this.A = num;
        this.B = num2;
        this.z = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc1(Collection collection, vc8 vc8Var, String str, String str2, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 6;
        this.A = collection;
        this.B = vc8Var;
        this.y = str;
        this.z = str2;
    }
}
