package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class dc1 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc1(e4a e4aVar, yj2 yj2Var, zz zzVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 7;
        this.x = e4aVar;
        this.y = yj2Var;
        this.z = zzVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((dc1) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((dc1) v((ja3) obj2, (ze) obj)).x(woiVar);
                return woiVar;
            case 2:
                return ((dc1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 3:
                ((dc1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 4:
                return ((dc1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 5:
                return ((dc1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 6:
                Object obj3 = ((j42) obj).a;
                dc1 dc1Var = new dc1((byte) 6, (ja3) obj2, this.y, this.z);
                dc1Var.x = obj3;
                dc1Var.x(woiVar);
                return woiVar;
            case 7:
                ((dc1) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 8:
                return ((dc1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 9:
                return ((dc1) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                ((dc1) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        Object obj3 = this.y;
        switch (b) {
            case 0:
                dc1 dc1Var = new dc1((byte) 0, ja3Var, obj3, obj2);
                dc1Var.x = obj;
                return dc1Var;
            case 1:
                dc1 dc1Var2 = new dc1((byte) 1, ja3Var, obj3, obj2);
                dc1Var2.x = obj;
                return dc1Var2;
            case 2:
                dc1 dc1Var3 = new dc1((byte) 2, ja3Var, obj3, obj2);
                dc1Var3.x = obj;
                return dc1Var3;
            case 3:
                return new dc1((String) obj2, (Context) this.x, (fj3) obj3, ja3Var);
            case 4:
                dc1 dc1Var4 = new dc1(ja3Var, (String) obj2, (List) obj3);
                dc1Var4.x = obj;
                return dc1Var4;
            case 5:
                dc1 dc1Var5 = new dc1((byte) 5, ja3Var, obj3, obj2);
                dc1Var5.x = obj;
                return dc1Var5;
            case 6:
                dc1 dc1Var6 = new dc1((byte) 6, ja3Var, obj3, obj2);
                dc1Var6.x = ((j42) obj).a;
                return dc1Var6;
            case 7:
                return new dc1((e4a) this.x, (yj2) obj3, (zz) obj2, ja3Var);
            case 8:
                dc1 dc1Var7 = new dc1((byte) 8, ja3Var, obj3, obj2);
                dc1Var7.x = obj;
                return dc1Var7;
            case 9:
                dc1 dc1Var8 = new dc1((byte) 9, ja3Var, obj3, obj2);
                dc1Var8.x = obj;
                return dc1Var8;
            default:
                dc1 dc1Var9 = new dc1((byte) 10, ja3Var, obj3, obj2);
                dc1Var9.x = obj;
                return dc1Var9;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Object value;
        byte b = this.w;
        Object obj2 = this.y;
        woi woiVar = woi.a;
        Object obj3 = this.z;
        switch (b) {
            case 0:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                t3aVar.e(((yc1) obj2).f, (String) obj3);
                return woiVar;
            case 1:
                ze zeVar = (ze) this.x;
                d26.N(obj);
                w62 w62Var = (w62) obj2;
                p4g p4gVar = w62Var.k;
                ja3 ja3Var = null;
                if (p4gVar != null) {
                    p4gVar.l(null);
                }
                w62Var.k = null;
                if (zeVar != null) {
                    if (!w62Var.h) {
                        w62Var.d();
                    }
                    w62Var.h = true;
                    w62Var.k = i53.A((da3) obj3, null, null, new a0((byte) 22, ja3Var, (Object) w62Var, (Object) zeVar), 3);
                } else {
                    NotificationManager notificationManager = (NotificationManager) w62Var.b.getSystemService(NotificationManager.class);
                    if (notificationManager != null) {
                        notificationManager.cancel(9999);
                    }
                    w62Var.i = null;
                    w62Var.j = null;
                    w62Var.h = false;
                }
                return woiVar;
            case 2:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT backend_id FROM collected_items WHERE item_media_type = ?");
                try {
                    jjdVarF0.A(1, ((wh9) obj3).name());
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList.add(jjdVarF0.L(0));
                    }
                    jjdVarF0.close();
                    return arrayList;
                } catch (Throwable th) {
                    jjdVarF0.close();
                    throw th;
                }
            case 3:
                d26.N(obj);
                String str = (String) obj3;
                if (str != null) {
                    Toast.makeText((Context) this.x, str, 0).show();
                    n5g n5gVar = ((fj3) obj2).i;
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33550335)));
                }
                return woiVar;
            case 4:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0((String) obj3);
                try {
                    Iterator it = ((List) obj2).iterator();
                    int i = 1;
                    while (it.hasNext()) {
                        jjdVarF1.A(i, (String) it.next());
                        i++;
                    }
                    int iP = dtk.p(jjdVarF1, "id");
                    int iP2 = dtk.p(jjdVarF1, "show_backend_id");
                    int iP3 = dtk.p(jjdVarF1, "season_number");
                    int iP4 = dtk.p(jjdVarF1, "episode_number");
                    int iP5 = dtk.p(jjdVarF1, "backend_id");
                    int iP6 = dtk.p(jjdVarF1, "tmdb_id");
                    int iP7 = dtk.p(jjdVarF1, "imdb_id");
                    int iP8 = dtk.p(jjdVarF1, "first_aired");
                    int iP9 = dtk.p(jjdVarF1, "title");
                    int iP10 = dtk.p(jjdVarF1, "is_watched");
                    int iP11 = dtk.p(jjdVarF1, "watched_at");
                    int iP12 = dtk.p(jjdVarF1, "user_rating");
                    int iP13 = dtk.p(jjdVarF1, "user_rating_precise");
                    int iP14 = dtk.p(jjdVarF1, "rated_at");
                    int iP15 = dtk.p(jjdVarF1, "runtime");
                    int iP16 = dtk.p(jjdVarF1, "rating");
                    int iP17 = dtk.p(jjdVarF1, "plays");
                    int iP18 = dtk.p(jjdVarF1, "episode_type");
                    int iP19 = dtk.p(jjdVarF1, "tvdb_id");
                    int iP20 = dtk.p(jjdVarF1, "still_url");
                    int iP21 = dtk.p(jjdVarF1, "rating_remote_confirmed");
                    int iP22 = dtk.p(jjdVarF1, "watched_remote_confirmed");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        long j = jjdVarF1.getLong(iP);
                        String strL = jjdVarF1.L(iP2);
                        int i2 = iP2;
                        int i3 = iP14;
                        int i4 = (int) jjdVarF1.getLong(iP3);
                        int i5 = (int) jjdVarF1.getLong(iP4);
                        String strL2 = jjdVarF1.isNull(iP5) ? null : jjdVarF1.L(iP5);
                        Integer num = jjdVarF1.isNull(iP6) ? null : new Integer((int) jjdVarF1.getLong(iP6));
                        String strL3 = jjdVarF1.isNull(iP7) ? null : jjdVarF1.L(iP7);
                        String strL4 = jjdVarF1.isNull(iP8) ? null : jjdVarF1.L(iP8);
                        String strL5 = jjdVarF1.isNull(iP9) ? null : jjdVarF1.L(iP9);
                        boolean z = ((int) jjdVarF1.getLong(iP10)) != 0;
                        String strL6 = jjdVarF1.isNull(iP11) ? null : jjdVarF1.L(iP11);
                        Integer num2 = jjdVarF1.isNull(iP12) ? null : new Integer((int) jjdVarF1.getLong(iP12));
                        Double d = jjdVarF1.isNull(iP13) ? null : new Double(jjdVarF1.getDouble(iP13));
                        String strL7 = jjdVarF1.isNull(i3) ? null : jjdVarF1.L(i3);
                        int i6 = iP15;
                        Integer num3 = jjdVarF1.isNull(i6) ? null : new Integer((int) jjdVarF1.getLong(i6));
                        int i7 = iP16;
                        Double d2 = jjdVarF1.isNull(i7) ? null : new Double(jjdVarF1.getDouble(i7));
                        int i8 = iP17;
                        int i9 = (int) jjdVarF1.getLong(i8);
                        iP18 = iP18;
                        String strL8 = jjdVarF1.isNull(iP18) ? null : jjdVarF1.L(iP18);
                        iP17 = i8;
                        int i10 = iP19;
                        String strL9 = jjdVarF1.isNull(i10) ? null : jjdVarF1.L(i10);
                        iP19 = i10;
                        iP20 = iP20;
                        int i11 = iP22;
                        arrayList2.add(new lv4(j, strL, i4, i5, strL2, num, strL3, strL4, strL5, z, strL6, num2, d, strL7, num3, d2, i9, strL8, strL9, jjdVarF1.isNull(iP20) ? null : jjdVarF1.L(iP20), ((int) jjdVarF1.getLong(iP21)) != 0, ((int) jjdVarF1.getLong(i11)) != 0));
                        iP3 = iP3;
                        iP15 = i6;
                        iP22 = i11;
                        iP2 = i2;
                        iP14 = i3;
                        iP13 = iP13;
                        iP16 = i7;
                        iP21 = iP21;
                        iP = iP;
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
            case 5:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("SELECT backend_id FROM favourite_items WHERE item_media_type = ?");
                try {
                    jjdVarF2.A(1, ((wh9) obj3).name());
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        arrayList3.add(jjdVarF2.L(0));
                    }
                    jjdVarF2.close();
                    return arrayList3;
                } catch (Throwable th2) {
                    jjdVarF2.close();
                    throw th2;
                }
            case 6:
                Object obj4 = this.x;
                d26.N(obj);
                o1d o1dVar = (o1d) obj2;
                boolean z2 = obj4 instanceof i42;
                if (!z2) {
                    o1dVar.q = obj4;
                }
                s32 s32Var = (s32) obj3;
                if (z2) {
                    h42 h42Var = obj4 instanceof h42 ? (h42) obj4 : null;
                    Throwable th3 = h42Var != null ? h42Var.a : null;
                    if (th3 != null) {
                        throw th3;
                    }
                    s32Var.l(new x92());
                    o1dVar.q = aka.c;
                }
                return woiVar;
            case 7:
                d26.N(obj);
                if (((Boolean) ((e4a) this.x).getValue()).booleanValue()) {
                    float f = sj6.a;
                    ((yj2) obj2).f(((Number) ((zz) obj3).getValue()).floatValue());
                }
                return woiVar;
            case 8:
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("\n        SELECT DISTINCT backend_id FROM local_list_items\n        WHERE media_type = ? AND list_local_id NOT IN (SELECT local_id FROM local_lists WHERE list_type IN ('auto', 'recommendations', 'recommendation', 'favorite', 'dynamic', 'external'))\n        ");
                try {
                    jjdVarF3.A(1, ((wh9) obj3).name());
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        arrayList4.add(jjdVarF3.L(0));
                    }
                    jjdVarF3.close();
                    return arrayList4;
                } catch (Throwable th4) {
                    jjdVarF3.close();
                    throw th4;
                }
            case 9:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("\n        SELECT backend_id FROM notes\n        WHERE media_type = ?\n        AND season_number = -1\n        AND episode_number = -1\n        ");
                try {
                    jjdVarF4.A(1, ((wh9) obj3).name());
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF4.Z()) {
                        arrayList5.add(jjdVarF4.L(0));
                    }
                    jjdVarF4.close();
                    return arrayList5;
                } catch (Throwable th5) {
                    jjdVarF4.close();
                    throw th5;
                }
            default:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                boolean zC = bjg.c(t3aVar2);
                ((big) obj3).j(t3aVar2);
                boolean zC2 = bjg.c(t3aVar2);
                if (zC) {
                    if (!zC2) {
                        t3aVar2.e(bjg.p, Boolean.TRUE);
                    }
                } else if (zC2) {
                    t3aVar2.d(bjg.p);
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc1(ja3 ja3Var, String str, List list) {
        super(2, ja3Var);
        this.w = (byte) 4;
        this.z = str;
        this.y = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dc1(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dc1(String str, Context context, fj3 fj3Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 3;
        this.z = str;
        this.x = context;
        this.y = fj3Var;
    }
}
