package defpackage;

import android.util.Log;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class vi extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vi(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.x = obj;
        this.y = obj2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((vi) v((ja3) obj2, (Boolean) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((vi) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 2:
                return ((vi) v((ja3) obj2, (String) obj)).x(woiVar);
            case 3:
                return ((vi) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 4:
                ((vi) v((ja3) obj2, (tdb) obj)).x(woiVar);
                return woiVar;
            case 5:
                ((vi) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 6:
                return ((vi) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 7:
                return ((vi) v((ja3) obj2, (c5g) obj)).x(woiVar);
            case 8:
                return ((vi) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 9:
                return ((vi) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 10:
                return ((vi) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                ((vi) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 12:
                return ((vi) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((vi) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 14:
                ((vi) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 15:
                return ((vi) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 16:
                return ((vi) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                ((vi) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 18:
                return ((vi) v((ja3) obj2, (t3a) obj)).x(woiVar);
            case 19:
                return ((vi) v((ja3) obj2, (hae) obj)).x(woiVar);
            case 20:
                return ((vi) v((ja3) obj2, (bjd) obj)).x(woiVar);
            default:
                ((vi) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                vi viVar = new vi((xi) obj2, ja3Var, (byte) 0);
                viVar.x = obj;
                return viVar;
            case 1:
                return new vi((byte) 1, ja3Var, (ze) this.x, (e4a) obj2);
            case 2:
                vi viVar2 = new vi((gck) obj2, ja3Var, (byte) 2);
                viVar2.x = obj;
                return viVar2;
            case 3:
                vi viVar3 = new vi((ok2) obj2, ja3Var, (byte) 3);
                viVar3.x = obj;
                return viVar3;
            case 4:
                vi viVar4 = new vi((ui3) obj2, ja3Var, (byte) 4);
                viVar4.x = obj;
                return viVar4;
            case 5:
                return new vi((byte) 5, ja3Var, (e4a) this.x, (fj3) obj2);
            case 6:
                vi viVar5 = new vi((qk3) obj2, ja3Var, (byte) 6);
                viVar5.x = obj;
                return viVar5;
            case 7:
                vi viVar6 = new vi((nn3) obj2, ja3Var, (byte) 7);
                viVar6.x = obj;
                return viVar6;
            case 8:
                vi viVar7 = new vi((m45) obj2, ja3Var, (byte) 8);
                viVar7.x = obj;
                return viVar7;
            case 9:
                vi viVar8 = new vi((sc6) obj2, ja3Var, (byte) 9);
                viVar8.x = obj;
                return viVar8;
            case 10:
                vi viVar9 = new vi((et5) obj2, ja3Var, (byte) 10);
                viVar9.x = obj;
                return viVar9;
            case 11:
                vi viVar10 = new vi((es7) obj2, ja3Var, (byte) 11);
                viVar10.x = obj;
                return viVar10;
            case 12:
                vi viVar11 = new vi((ob8) obj2, ja3Var, (byte) 12);
                viVar11.x = obj;
                return viVar11;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new vi((byte) 13, ja3Var, (ArrayList) this.x, (kzf) obj2);
            case 14:
                return new vi((byte) 14, ja3Var, (e03) this.x, (ds7) obj2);
            case 15:
                return new vi((byte) 15, ja3Var, (g4d) this.x, (l4d) obj2);
            case 16:
                vi viVar12 = new vi((ut5) obj2, ja3Var, (byte) 16);
                viVar12.x = obj;
                return viVar12;
            case 17:
                return new vi((byte) 17, ja3Var, (e4a) this.x, (e4a) obj2);
            case 18:
                vi viVar13 = new vi((Set) obj2, ja3Var, (byte) 18);
                viVar13.x = obj;
                return viVar13;
            case 19:
                vi viVar14 = new vi((vpe) obj2, ja3Var, (byte) 19);
                viVar14.x = obj;
                return viVar14;
            case 20:
                vi viVar15 = new vi((mmg) obj2, ja3Var, (byte) 20);
                viVar15.x = obj;
                return viVar15;
            default:
                vi viVar16 = new vi((zsg) obj2, ja3Var, (byte) 21);
                viVar16.x = obj;
                return viVar16;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        boolean z;
        Object value;
        Unsafe unsafe;
        long j;
        int intVolatile;
        boolean z2;
        boolean z3 = true;
        ja3 ja3Var = null;
        switch (this.w) {
            case 0:
                Boolean bool = (Boolean) this.x;
                d26.N(obj);
                ((xi) this.y).a = bool;
                return woi.a;
            case 1:
                d26.N(obj);
                ze zeVar = (ze) this.x;
                if (zeVar != null) {
                    ((e4a) this.y).setValue(zeVar);
                }
                return woi.a;
            case 2:
                String str = (String) this.x;
                d26.N(obj);
                gck gckVar = (gck) this.y;
                WorkDatabase workDatabase = gckVar.c;
                pck pckVar = gckVar.d;
                Object obj2 = z6e.Q(workDatabase, pckVar, str).t.get();
                obj2.getClass();
                Object obj3 = z6e.R(workDatabase, pckVar, str).t.get();
                obj3.getClass();
                ArrayList arrayListF1 = ql2.f1((Collection) obj2, (Iterable) obj3);
                if (arrayListF1.isEmpty()) {
                    z = false;
                } else {
                    int size = arrayListF1.size();
                    int i = 0;
                    while (i < size) {
                        Object obj4 = arrayListF1.get(i);
                        i++;
                        if (!((eck) obj4).b.a()) {
                            z = true;
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case 3:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM collected_items WHERE remote_confirmed = 0 AND item_media_type IN ('SHOW', 'MOVIE')");
                try {
                    int iP = dtk.p(jjdVarF0, "backend_id");
                    int iP2 = dtk.p(jjdVarF0, "item_media_type");
                    int iP3 = dtk.p(jjdVarF0, "collected_at");
                    int iP4 = dtk.p(jjdVarF0, "updated_at");
                    int iP5 = dtk.p(jjdVarF0, "collected_episode_count");
                    int iP6 = dtk.p(jjdVarF0, "collected_season_count");
                    int iP7 = dtk.p(jjdVarF0, "remote_confirmed");
                    ArrayList arrayList = new ArrayList();
                    while (jjdVarF0.Z()) {
                        String strL = jjdVarF0.L(iP);
                        String strL2 = jjdVarF0.L(iP2);
                        hi2 hi2Var = ((ok2) this.y).c;
                        arrayList.add(new pk2(strL, hi2.o(strL2), jjdVarF0.L(iP3), jjdVarF0.isNull(iP4) ? null : jjdVarF0.L(iP4), jjdVarF0.isNull(iP5) ? null : new Integer((int) jjdVarF0.getLong(iP5)), jjdVarF0.isNull(iP6) ? null : new Integer((int) jjdVarF0.getLong(iP6)), ((int) jjdVarF0.getLong(iP7)) != 0));
                        break;
                    }
                    return arrayList;
                } finally {
                    jjdVarF0.close();
                }
            case 4:
                tdb tdbVar = (tdb) this.x;
                d26.N(obj);
                pf9.a(((ui3) this.y).b, tdbVar);
                return woi.a;
            case 5:
                d26.N(obj);
                if (((yj3) ((e4a) this.x).getValue()).m != null) {
                    n5g n5gVar = ((fj3) this.y).i;
                    do {
                        value = n5gVar.getValue();
                    } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, false, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33546239)));
                }
                return woi.a;
            case 6:
                bjd bjdVar2 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF1 = bjdVar2.f0("SELECT * FROM custom_media_images");
                try {
                    int iP8 = dtk.p(jjdVarF1, "id");
                    int iP9 = dtk.p(jjdVarF1, "media_type");
                    int iP10 = dtk.p(jjdVarF1, "tmdb_id");
                    int iP11 = dtk.p(jjdVarF1, "entity_backend_id");
                    int iP12 = dtk.p(jjdVarF1, "custom_poster_url");
                    int iP13 = dtk.p(jjdVarF1, "custom_backdrop_url");
                    int iP14 = dtk.p(jjdVarF1, "updated_at");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF1.Z()) {
                        long j2 = jjdVarF1.getLong(iP8);
                        String strL3 = jjdVarF1.L(iP9);
                        hi2 hi2Var2 = ((qk3) this.y).c;
                        arrayList2.add(new rk3(j2, hi2.o(strL3), (int) jjdVarF1.getLong(iP10), jjdVarF1.L(iP11), jjdVarF1.isNull(iP12) ? null : jjdVarF1.L(iP12), jjdVarF1.isNull(iP13) ? null : jjdVarF1.L(iP13), jjdVarF1.getLong(iP14)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF1.close();
                }
            case 7:
                c5g c5gVar = (c5g) this.x;
                d26.N(obj);
                return Boolean.valueOf((c5gVar instanceof nn3) && ((nn3) c5gVar).a <= ((nn3) this.y).a);
            case 8:
                bjd bjdVar3 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF2 = bjdVar3.f0("SELECT * FROM favourite_items WHERE remote_confirmed = 0");
                try {
                    int iP15 = dtk.p(jjdVarF2, "backend_id");
                    int iP16 = dtk.p(jjdVarF2, "item_media_type");
                    int iP17 = dtk.p(jjdVarF2, "listed_at");
                    int iP18 = dtk.p(jjdVarF2, "notes");
                    int iP19 = dtk.p(jjdVarF2, "rank");
                    int iP20 = dtk.p(jjdVarF2, "list_item_id");
                    int iP21 = dtk.p(jjdVarF2, "remote_confirmed");
                    ArrayList arrayList3 = new ArrayList();
                    while (jjdVarF2.Z()) {
                        String strL4 = jjdVarF2.L(iP15);
                        String strL5 = jjdVarF2.L(iP16);
                        hi2 hi2Var3 = ((m45) this.y).c;
                        arrayList3.add(new n45(strL4, hi2.o(strL5), jjdVarF2.L(iP17), jjdVarF2.isNull(iP18) ? null : jjdVarF2.L(iP18), (int) jjdVarF2.getLong(iP19), jjdVarF2.isNull(iP20) ? null : new Long(jjdVarF2.getLong(iP20)), ((int) jjdVarF2.getLong(iP21)) != 0));
                        break;
                    }
                    return arrayList3;
                } finally {
                    jjdVarF2.close();
                }
            case 9:
                sc6 sc6Var = (sc6) this.y;
                bjd bjdVar4 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF3 = bjdVar4.f0("SELECT * FROM hidden_items WHERE remote_confirmed = 0");
                try {
                    int iP22 = dtk.p(jjdVarF3, "section");
                    int iP23 = dtk.p(jjdVarF3, "media_type");
                    int iP24 = dtk.p(jjdVarF3, "backend_id");
                    int iP25 = dtk.p(jjdVarF3, "season_number");
                    int iP26 = dtk.p(jjdVarF3, "hidden_at");
                    int iP27 = dtk.p(jjdVarF3, "updated_at");
                    int iP28 = dtk.p(jjdVarF3, "rating");
                    int iP29 = dtk.p(jjdVarF3, "remote_confirmed");
                    ArrayList arrayList4 = new ArrayList();
                    while (jjdVarF3.Z()) {
                        String strL6 = jjdVarF3.L(iP22);
                        hi2 hi2Var4 = sc6Var.c;
                        strL6.getClass();
                        arrayList4.add(new tc6(de6.valueOf(strL6), hi2.o(jjdVarF3.L(iP23)), jjdVarF3.L(iP24), (int) jjdVarF3.getLong(iP25), jjdVarF3.L(iP26), jjdVarF3.getLong(iP27), jjdVarF3.isNull(iP28) ? null : new Double(jjdVarF3.getDouble(iP28)), ((int) jjdVarF3.getLong(iP29)) != 0));
                        iP25 = iP25;
                        break;
                    }
                    return arrayList4;
                } finally {
                    jjdVarF3.close();
                }
            case 10:
                hc3 hc3Var = (hc3) this.x;
                d26.N(obj);
                yb3 yb3VarI = hc3Var.i();
                et5 et5Var = (et5) this.y;
                try {
                    f8h f8hVar = new f8h();
                    f8hVar.z = ick.e0(ick.X(yb3VarI), f8hVar);
                    try {
                        do {
                            unsafe = gf0.a;
                            j = f8h.A;
                            intVolatile = unsafe.getIntVolatile(f8hVar, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    f8h.p(intVolatile);
                                    throw null;
                                }
                            }
                            return et5Var.b();
                        } while (!unsafe.compareAndSwapInt(f8hVar, j, intVolatile, 0));
                        return et5Var.b();
                    } finally {
                        f8hVar.o();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 11:
                d26.N(obj);
                hc3 hc3Var2 = (hc3) this.x;
                es7 es7Var = (es7) this.y;
                ss7 ss7Var = es7Var.q;
                if (ss7Var.i.compareTo(ds7.t) >= 0) {
                    ss7Var.a(es7Var);
                } else {
                    ick.x(hc3Var2.i(), null);
                }
                return woi.a;
            case 12:
                bjd bjdVar5 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF4 = bjdVar5.f0("SELECT DISTINCT backend_id, media_type FROM local_list_items WHERE poster_url IS NULL");
                try {
                    ArrayList arrayList5 = new ArrayList();
                    while (jjdVarF4.Z()) {
                        String strL7 = jjdVarF4.L(0);
                        String strL8 = jjdVarF4.L(1);
                        hi2 hi2Var5 = ((ob8) this.y).c;
                        arrayList5.add(new u38(hi2.o(strL8), strL7));
                    }
                    jjdVarF4.close();
                    return arrayList5;
                } catch (Throwable th) {
                    jjdVarF4.close();
                    throw th;
                }
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                d26.N(obj);
                ArrayList arrayList6 = (ArrayList) this.x;
                kzf kzfVar = (kzf) this.y;
                if (arrayList6.size() <= 0) {
                    return woi.a;
                }
                if (arrayList6.get(0) != null) {
                    w46.o();
                    return null;
                }
                kzfVar.getClass();
                w2 w2Var = tl8.q(kzfVar).c;
                new ArrayList(w2Var.b());
                if (w2Var.size() <= 0) {
                    throw null;
                }
                w2Var.get(0).getClass();
                w46.o();
                return null;
            case 14:
                d26.N(obj);
                e03 e03Var = (e03) this.x;
                e03Var.u = (ds7) this.y;
                e03Var.a();
                return woi.a;
            case 15:
                d26.N(obj);
                g4d g4dVar = (g4d) this.x;
                if (g4dVar.l) {
                    return g4dVar.g.a((l4d) this.y);
                }
                return null;
            case 16:
                d26.N(obj);
                wb3 wb3VarR = ((hc3) this.x).i().R(xe8.L);
                wb3VarR.getClass();
                ac3 ac3Var = (ac3) wb3VarR;
                sv2 sv2VarA = e77.a();
                i53.z(t26.q, ac3Var, lc3.v, new oy0((byte) 23, ja3Var, (Object) sv2VarA, this.y));
                while (sv2VarA.a0() instanceof qy6) {
                    try {
                        return bf3.b0(ac3Var, new x40(sv2VarA, ja3Var, (byte) 17));
                    } catch (InterruptedException unused) {
                    }
                }
                return sv2VarA.U();
            case 17:
                d26.N(obj);
                ((e4a) this.y).setValue(Boolean.valueOf(((wv0) ((e4a) this.x).getValue()) != null));
                return woi.a;
            case 18:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                Set setKeySet = t3aVar.a().keySet();
                ArrayList arrayList7 = new ArrayList(rl2.t0(setKeySet, 10));
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    arrayList7.add(((qpb) it.next()).a);
                }
                Set set = (Set) this.y;
                if (set != ope.a) {
                    Set set2 = set;
                    if ((set2 instanceof Collection) && set2.isEmpty()) {
                        z3 = false;
                    } else {
                        Iterator it2 = set2.iterator();
                        while (it2.hasNext()) {
                            if (!arrayList7.contains((String) it2.next())) {
                            }
                        }
                        z3 = false;
                    }
                }
                return Boolean.valueOf(z3);
            case 19:
                d26.N(obj);
                hae haeVar = (hae) this.x;
                vpe vpeVar = (vpe) this.y;
                hsb hsbVar = vpeVar.f;
                boolean zD = vpeVar.d(haeVar);
                Map mapC = haeVar.c;
                if (mapC != null) {
                    hsbVar.getClass();
                    if (hsbVar.f) {
                        z2 = false;
                    } else {
                        ArrayList arrayListA = i70.a(hsbVar.a);
                        ArrayList arrayList8 = new ArrayList();
                        int size2 = arrayListA.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj5 = arrayListA.get(i2);
                            i2++;
                            jsb jsbVar = (jsb) obj5;
                            fsb fsbVar = (fsb) mapC.get(jsbVar.a);
                            k3b k3bVar = fsbVar != null ? new k3b(jsbVar, fsbVar) : null;
                            if (k3bVar != null) {
                                arrayList8.add(k3bVar);
                            }
                        }
                        if (!arrayList8.isEmpty()) {
                            int size3 = arrayList8.size();
                            int i3 = 0;
                            while (true) {
                                if (i3 < size3) {
                                    Object obj6 = arrayList8.get(i3);
                                    i3++;
                                    k3b k3bVar2 = (k3b) obj6;
                                    jsb jsbVar2 = (jsb) k3bVar2.q;
                                    fsb fsbVar2 = (fsb) k3bVar2.t;
                                    boolean zI = e77.i(hsbVar.a(), jsbVar2.a);
                                    int i4 = jsbVar2.b;
                                    if (zI) {
                                        if (i4 == fsbVar2.a && hsbVar.b().equals(fsbVar2.b)) {
                                            z2 = false;
                                        }
                                    } else if (i4 == fsbVar2.a) {
                                        z2 = false;
                                    }
                                }
                            }
                        }
                        z2 = true;
                    }
                    if (z2) {
                        Log.d("FirebaseSessions", "Cold app start detected");
                    }
                } else {
                    Log.d("FirebaseSessions", "No process data map");
                    z2 = true;
                }
                boolean zC = vpeVar.c(haeVar);
                if (z2) {
                    mapC = hsbVar.c(np4.q);
                } else if (zC) {
                    mapC = hsbVar.c(mapC);
                }
                lae laeVar = z2 ? null : haeVar.a;
                if (!zD && !z2) {
                    return zC ? hae.a(haeVar, null, null, hsbVar.c(mapC), 3) : haeVar;
                }
                lae laeVarA = vpeVar.b.a(laeVar);
                sae saeVar = vpeVar.c;
                i53.A(bv3.a(saeVar.e), null, null, new qae(saeVar, laeVarA, null), 3);
                hsbVar.f = true;
                return new hae(laeVarA, null, mapC);
            case 20:
                bjd bjdVar6 = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF5 = bjdVar6.f0("SELECT * FROM sync_metadata");
                try {
                    int iP30 = dtk.p(jjdVarF5, "category");
                    int iP31 = dtk.p(jjdVarF5, "last_pulled_remote_activity_at");
                    int iP32 = dtk.p(jjdVarF5, "last_sync_attempt_at");
                    ArrayList arrayList9 = new ArrayList();
                    while (jjdVarF5.Z()) {
                        String strL9 = jjdVarF5.L(iP30);
                        strL9.getClass();
                        arrayList9.add(new nmg(skg.valueOf(strL9), jjdVarF5.isNull(iP31) ? null : jjdVarF5.L(iP31), jjdVarF5.isNull(iP32) ? null : new Long(jjdVarF5.getLong(iP32))));
                        break;
                    }
                    return arrayList9;
                } finally {
                    jjdVarF5.close();
                }
            default:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                zsg zsgVar = (zsg) this.y;
                t3aVar2.d(zsgVar.m);
                t3aVar2.d(zsgVar.n);
                return woi.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vi(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
    }
}
