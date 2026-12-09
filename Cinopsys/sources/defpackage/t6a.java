package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.glance.session.SessionWorker;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class t6a extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t6a(byte b, ja3 ja3Var, Object obj, Object obj2) {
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
                ((t6a) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((t6a) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 2:
                ((t6a) v((ja3) obj2, (List) obj)).x(woiVar);
                return woiVar;
            case 3:
                ((t6a) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 4:
                ((t6a) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 5:
                ((t6a) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 6:
                ((t6a) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 7:
                ((t6a) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 8:
                ((t6a) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 9:
                ((t6a) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 10:
                ((t6a) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 11:
                ((t6a) v((ja3) obj2, (t6d) obj)).x(woiVar);
                return woiVar;
            case 12:
                ((t6a) v((ja3) obj2, (d8d) obj)).x(woiVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((t6a) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 14:
                return ((t6a) v((ja3) obj2, (bbe) obj)).x(woiVar);
            case 15:
                ((t6a) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 16:
                ((t6a) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 17:
                return ((t6a) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 18:
                ((t6a) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 19:
                ((t6a) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 20:
                return ((t6a) v((ja3) obj2, (hae) obj)).x(woiVar);
            case 21:
                ((t6a) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 22:
                ((t6a) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 23:
                ((t6a) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 24:
                ((t6a) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 25:
                ((t6a) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 26:
                return ((t6a) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 27:
                ((t6a) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 28:
                ((t6a) v((ja3) obj2, (a3g) obj)).x(woiVar);
                return woiVar;
            default:
                ((t6a) v((ja3) obj2, (k3b) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                t6a t6aVar = new t6a((lw3) obj2, ja3Var, (byte) 0);
                t6aVar.x = obj;
                return t6aVar;
            case 1:
                t6a t6aVar2 = new t6a((mx3) obj2, ja3Var, (byte) 1);
                t6aVar2.x = obj;
                return t6aVar2;
            case 2:
                t6a t6aVar3 = new t6a((l8a) obj2, ja3Var, (byte) 2);
                t6aVar3.x = obj;
                return t6aVar3;
            case 3:
                t6a t6aVar4 = new t6a((LinkedHashSet) obj2, ja3Var, (byte) 3);
                t6aVar4.x = obj;
                return t6aVar4;
            case 4:
                return new t6a((byte) 4, ja3Var, (List) this.x, (e4a) obj2);
            case 5:
                return new t6a((byte) 5, ja3Var, (pxa) this.x, (eu0) obj2);
            case 6:
                return new t6a((byte) 6, ja3Var, (vgb) this.x, (pgb) obj2);
            case 7:
                t6a t6aVar5 = new t6a((sja) obj2, ja3Var, (byte) 7);
                t6aVar5.x = obj;
                return t6aVar5;
            case 8:
                t6a t6aVar6 = new t6a((lv1) obj2, ja3Var, (byte) 8);
                t6aVar6.x = obj;
                return t6aVar6;
            case 9:
                t6a t6aVar7 = new t6a((v4c) obj2, ja3Var, (byte) 9);
                t6aVar7.x = obj;
                return t6aVar7;
            case 10:
                return new t6a((byte) 10, ja3Var, (ArrayList) this.x, (k3d) obj2);
            case 11:
                t6a t6aVar8 = new t6a((u6d) obj2, ja3Var, (byte) 11);
                t6aVar8.x = obj;
                return t6aVar8;
            case 12:
                t6a t6aVar9 = new t6a((e8d) obj2, ja3Var, (byte) 12);
                t6aVar9.x = obj;
                return t6aVar9;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new t6a((byte) 13, ja3Var, (gt5) this.x, (String) obj2);
            case 14:
                t6a t6aVar10 = new t6a((SessionWorker) obj2, ja3Var, (byte) 14);
                t6aVar10.x = obj;
                return t6aVar10;
            case 15:
                t6a t6aVar11 = new t6a((tfe) obj2, ja3Var, (byte) 15);
                t6aVar11.x = obj;
                return t6aVar11;
            case 16:
                t6a t6aVar12 = new t6a((ck5) obj2, ja3Var, (byte) 16);
                t6aVar12.x = obj;
                return t6aVar12;
            case 17:
                return new t6a((byte) 17, ja3Var, (Context) this.x, (Bitmap) obj2);
            case 18:
                return new t6a((byte) 18, ja3Var, (e1g) this.x, (e4a) obj2);
            case 19:
                t6a t6aVar13 = new t6a((ipe) obj2, ja3Var, (byte) 19);
                t6aVar13.x = obj;
                return t6aVar13;
            case 20:
                t6a t6aVar14 = new t6a((vpe) obj2, ja3Var, (byte) 20);
                t6aVar14.x = obj;
                return t6aVar14;
            case 21:
                return new t6a((byte) 21, ja3Var, (loe) this.x, (moe) obj2);
            case 22:
                return new t6a((byte) 22, ja3Var, (cte) this.x, (gt5) obj2);
            case 23:
                return new t6a((byte) 23, ja3Var, (bze) this.x, (e4a) obj2);
            case 24:
                t6a t6aVar15 = new t6a((v30) obj2, ja3Var, (byte) 24);
                t6aVar15.x = obj;
                return t6aVar15;
            case 25:
                t6a t6aVar16 = new t6a((r0e) obj2, ja3Var, (byte) 25);
                t6aVar16.x = obj;
                return t6aVar16;
            case 26:
                t6a t6aVar17 = new t6a((r1f) obj2, ja3Var, (byte) 26);
                t6aVar17.x = obj;
                return t6aVar17;
            case 27:
                t6a t6aVar18 = new t6a((cof) obj2, ja3Var, (byte) 27);
                t6aVar18.x = obj;
                return t6aVar18;
            case 28:
                t6a t6aVar19 = new t6a((u3g) obj2, ja3Var, (byte) 28);
                t6aVar19.x = obj;
                return t6aVar19;
            default:
                t6a t6aVar20 = new t6a((dcg) obj2, ja3Var, (byte) 29);
                t6aVar20.x = obj;
                return t6aVar20;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Object value;
        c8a c8aVar;
        String str;
        Object value2;
        rgb rgbVar;
        Integer num;
        String str2;
        Object value3;
        e1g e1gVar;
        Object value4;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object value5;
        ccg ccgVar;
        deb debVarM0;
        ArrayList arrayList;
        Object value6;
        Object next;
        Object value7;
        boolean z6;
        byte b = this.w;
        byte b2 = 2;
        byte b3 = 3;
        byte b4 = 1;
        ja3 ja3Var = null;
        byte b5 = 0;
        int i = 0;
        int i2 = 0;
        woi woiVar = woi.a;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                t3aVar.e(z6a.d, ((lw3) obj2).q);
                return woiVar;
            case 1:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                t3aVar2.e(z6a.e, ((mx3) obj2).q);
                return woiVar;
            case 2:
                List list = (List) this.x;
                d26.N(obj);
                l8a l8aVar = (l8a) obj2;
                n5g n5gVar = l8aVar.h;
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(((oqi) it.next()).a);
                }
                Set setKeySet = ((c8a) n5gVar.getValue()).a.keySet();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : setKeySet) {
                    if (!linkedHashSet.contains((String) obj3)) {
                        arrayList2.add(obj3);
                    }
                }
                if (!arrayList2.isEmpty()) {
                    do {
                        value = n5gVar.getValue();
                        c8aVar = (c8a) value;
                    } while (!n5gVar.i(value, c8a.a(c8aVar, jk8.U(c8aVar.a, ql2.D1(arrayList2)), null, null, null, null, null, 0, 0, 254)));
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        oqi oqiVar = (oqi) l8aVar.k.get((String) obj4);
                        if (oqiVar != null) {
                            arrayList3.add(oqiVar);
                        }
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList4 = new ArrayList();
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj5 = arrayList3.get(i4);
                        i4++;
                        oqi oqiVar2 = (oqi) obj5;
                        if (hashSet.add(new k3b(Integer.valueOf(oqiVar2.f), Boolean.valueOf(oqiVar2.e)))) {
                            arrayList4.add(obj5);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        rp1 rp1Var = l8aVar.i;
                        oqi oqiVar3 = (oqi) ql2.l1(arrayList4);
                        if (oqiVar3 == null || (str = oqiVar3.g) == null || xcg.X0(str)) {
                            str = null;
                        }
                        rp1Var.j(new smd(str, arrayList4.size()));
                    }
                }
                int iQ = kk8.Q(rl2.t0(list, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                for (Object obj6 : list) {
                    linkedHashMap.put(((oqi) obj6).a, obj6);
                }
                l8aVar.k = linkedHashMap;
                ArrayList arrayList5 = new ArrayList();
                for (Object obj7 : list) {
                    oqi oqiVar4 = (oqi) obj7;
                    String str3 = oqiVar4.i;
                    if (str3 == null || xcg.X0(str3) || xcg.X0(oqiVar4.g)) {
                        arrayList5.add(obj7);
                    }
                }
                ArrayList arrayList6 = new ArrayList(rl2.t0(arrayList5, 10));
                int size3 = arrayList5.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj8 = arrayList5.get(i5);
                    i5++;
                    oqi oqiVar5 = (oqi) obj8;
                    arrayList6.add(new k3b(Integer.valueOf(oqiVar5.f), Boolean.valueOf(oqiVar5.e)));
                }
                List listY1 = ql2.y1(ql2.C1(arrayList6));
                ArrayList arrayList7 = new ArrayList();
                for (Object obj9 : listY1) {
                    if (l8aVar.p.add((k3b) obj9)) {
                        arrayList7.add(obj9);
                    }
                }
                int size4 = arrayList7.size();
                int i6 = 0;
                while (i6 < size4) {
                    Object obj10 = arrayList7.get(i6);
                    i6++;
                    k3b k3bVar = (k3b) obj10;
                    i53.A(e9e.r(l8aVar), null, null, new e8a(l8aVar, k3bVar, ((Number) k3bVar.q).intValue(), ((Boolean) k3bVar.t).booleanValue(), null), 3);
                }
                ArrayList arrayListC = r7a.c(list, np4.q);
                ArrayList arrayList8 = new ArrayList();
                int size5 = arrayListC.size();
                while (b5 < size5) {
                    vl2.x0(arrayList8, ((zk0) arrayListC.get(b5)).b);
                    b5++;
                }
                l8aVar.v(arrayList8);
                return woiVar;
            case 3:
                t3a t3aVar3 = (t3a) this.x;
                d26.N(obj);
                t3aVar3.e(yia.k, ql2.R0(ql2.m1((LinkedHashSet) obj2), ",", null, null, null, 62));
                return woiVar;
            case 4:
                List list2 = (List) this.x;
                d26.N(obj);
                e4a e4aVar = (e4a) obj2;
                if (((cyb) e4aVar.getValue()) != null && !ql2.E0(list2, (cyb) e4aVar.getValue())) {
                    e4aVar.setValue((cyb) ql2.M0(list2));
                }
                return woiVar;
            case 5:
                d26.N(obj);
                if (!((pxa) this.x).x0) {
                    ((eu0) obj2).e(false);
                }
                return woiVar;
            case 6:
                d26.N(obj);
                vgb vgbVar = (vgb) this.x;
                pgb pgbVar = (pgb) obj2;
                vgbVar.getClass();
                vgbVar.t = pgbVar;
                p4g p4gVar = vgbVar.m;
                if (p4gVar != null) {
                    p4gVar.l(null);
                }
                p4g p4gVar2 = vgbVar.n;
                if (p4gVar2 != null) {
                    p4gVar2.l(null);
                }
                p4g p4gVar3 = vgbVar.o;
                if (p4gVar3 != null) {
                    p4gVar3.l(null);
                }
                p4g p4gVar4 = vgbVar.p;
                if (p4gVar4 != null) {
                    p4gVar4.l(null);
                }
                vgbVar.q = null;
                vgbVar.r = null;
                vgbVar.s = null;
                n5g n5gVar2 = vgbVar.k;
                do {
                    value2 = n5gVar2.getValue();
                    rgbVar = (rgb) value2;
                    num = pgbVar.d;
                    str2 = pgbVar.c;
                } while (!n5gVar2.i(value2, rgb.a(rgbVar, null, true, null, false, num, (str2 == null || edg.I0(10, str2) == null) ? null : str2, false, false, false, false, false, false, null, 4992)));
                vgbVar.m = i53.A(e9e.r(vgbVar), null, null, new lg0((byte) 11, ja3Var, (Object) pgbVar, (Object) vgbVar), 3);
                return woiVar;
            case 7:
                t3a t3aVar4 = (t3a) this.x;
                d26.N(obj);
                t3aVar4.e(csb.i, ((sja) obj2).q);
                return woiVar;
            case 8:
                t3a t3aVar5 = (t3a) this.x;
                d26.N(obj);
                t3aVar5.e(q6c.F, ((lv1) obj2).name());
                return woiVar;
            case 9:
                t3a t3aVar6 = (t3a) this.x;
                d26.N(obj);
                t3aVar6.e(q6c.e0, ((v4c) obj2).name());
                return woiVar;
            case 10:
                d26.N(obj);
                ArrayList arrayList9 = (ArrayList) this.x;
                k3d k3dVar = (k3d) obj2;
                int size6 = arrayList9.size();
                int i7 = 0;
                while (i7 < size6) {
                    Object obj11 = arrayList9.get(i7);
                    i7++;
                    String str4 = (String) obj11;
                    z1d z1dVar = m4d.a;
                    str4.getClass();
                    if (m4d.a.e(str4) && !k3dVar.a.d(str4)) {
                        k3dVar.b(str4, g3d.LOW);
                        i2++;
                    }
                }
                se8 se8Var = se8.VERBOSE;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Enqueued " + i2 + " remote config blob(s) for prefetch.");
                }
                return woiVar;
            case 11:
                t6d t6dVar = (t6d) this.x;
                d26.N(obj);
                n5g n5gVar3 = ((u6d) obj2).c;
                do {
                    value3 = n5gVar3.getValue();
                } while (!n5gVar3.i(value3, s6d.a((s6d) value3, false, t6dVar.a, t6dVar.b, t6dVar.c, t6dVar.d, 1)));
                return woiVar;
            case 12:
                d8d d8dVar = (d8d) this.x;
                d26.N(obj);
                ((e8d) obj2).c.j(d8dVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                d26.N(obj);
                ((gt5) this.x).j((String) obj2);
                return woiVar;
            case 14:
                d26.N(obj);
                return (rc0) ((bbe) this.x).a.get(((SessionWorker) obj2).k);
            case 15:
                t3a t3aVar7 = (t3a) this.x;
                d26.N(obj);
                tfe tfeVar = (tfe) obj2;
                for (Map.Entry entry : tfeVar.a.entrySet()) {
                    String str5 = (String) entry.getKey();
                    wa7 wa7Var = (wa7) entry.getValue();
                    zb7 zb7Var = wa7Var instanceof zb7 ? (zb7) wa7Var : null;
                    if (zb7Var != null) {
                        if (wfe.c.contains(str5)) {
                            Boolean boolD = xa7.d(zb7Var);
                            if (boolD != null) {
                                str5.getClass();
                                qpb qpbVar = new qpb(str5);
                                t3aVar7.getClass();
                                t3aVar7.f(qpbVar, boolD);
                            }
                        } else if (wfe.d.q.containsKey(str5) && zb7Var.f()) {
                            qpb qpbVarQ = bv3.Q(str5);
                            String strD = zb7Var.d();
                            t3aVar7.getClass();
                            t3aVar7.f(qpbVarQ, strD);
                        }
                    }
                }
                Set setKeySet2 = tfeVar.a.keySet();
                Set set = setKeySet2;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator it2 = set.iterator();
                    while (it2.hasNext()) {
                        if (wfe.b.contains((String) it2.next())) {
                            if (!setKeySet2.contains("action_button_order") && !setKeySet2.contains("action_button_disabled")) {
                                t3aVar7.d(new qpb("action_button_order"));
                                t3aVar7.d(new qpb("action_button_disabled"));
                            }
                        }
                    }
                }
                return woiVar;
            case 16:
                d26.N(obj);
                try {
                    ck5.b((ck5) obj2);
                    break;
                } catch (Throwable unused) {
                }
                return woiVar;
            case 17:
                d26.N(obj);
                File file = new File(((Context) this.x).getCacheDir(), "share_cards");
                file.mkdirs();
                File[] fileArrListFiles = file.listFiles(new oje());
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        file2.delete();
                    }
                }
                File file3 = new File(file, bs.k());
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                    try {
                        ((Bitmap) obj2).compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                        return file3;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            nal.g(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (IOException unused2) {
                    return null;
                }
            case 18:
                d26.N(obj);
                if (!((Boolean) ((e4a) obj2).getValue()).booleanValue() && (e1gVar = (e1g) this.x) != null) {
                    ((e04) e1gVar).a();
                }
                return woiVar;
            case 19:
                hc3 hc3Var = (hc3) this.x;
                d26.N(obj);
                ipe ipeVar = (ipe) obj2;
                z23 z23Var = ipeVar.c;
                z23 z23Var2 = ipeVar.c;
                if (z23Var.h()) {
                    i53.A(hc3Var, null, null, new hpe(ipeVar, ja3Var, b5), 3);
                }
                if (z23Var2.i()) {
                    i53.A(hc3Var, null, null, new hpe(ipeVar, ja3Var, b4), 3);
                }
                if (z23Var2.j()) {
                    i53.A(hc3Var, null, null, new hpe(ipeVar, ja3Var, b2), 3);
                }
                if (((Boolean) ((f4b) z23Var2.e).getValue()).booleanValue()) {
                    i53.A(hc3Var, null, null, new hpe(ipeVar, ja3Var, b3), 3);
                }
                return woiVar;
            case 20:
                d26.N(obj);
                hae haeVar = (hae) this.x;
                ((vpe) obj2).d.getClass();
                return hae.a(haeVar, null, sah.a(), null, 5);
            case 21:
                d26.N(obj);
                loe loeVar = (loe) this.x;
                if (loeVar.d.j()) {
                    loeVar.b.A.k(loeVar.a);
                }
                return woiVar;
            case 22:
                gt5 gt5Var = (gt5) obj2;
                d26.N(obj);
                if (h7e.W((cte) this.x) != null) {
                    gt5Var.j(que.a);
                    gt5Var.j(uue.a);
                    gt5Var.j(tue.a);
                }
                return woiVar;
            case 23:
                d26.N(obj);
                if (((nxe) ((e4a) obj2).getValue()).d != null) {
                    ((bze) this.x).V(sue.a);
                }
                return woiVar;
            case 24:
                t3a t3aVar8 = (t3a) this.x;
                d26.N(obj);
                t3aVar8.e(l0f.t, ((v30) obj2).q);
                return woiVar;
            case 25:
                t3a t3aVar9 = (t3a) this.x;
                d26.N(obj);
                t3aVar9.e(l0f.u, ((r0e) obj2).q);
                return woiVar;
            case 26:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT media_type AS mediaType, backend_id AS backendId, season_number AS seasonNumber, episode_number AS episodeNumber FROM shown_notifications");
                try {
                    ArrayList arrayList10 = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList10.add(new t1f(hi2.o(jjdVarF0.L(0)), jjdVarF0.L(1), jjdVarF0.isNull(2) ? null : new Integer((int) jjdVarF0.getLong(2)), jjdVarF0.isNull(3) ? null : new Integer((int) jjdVarF0.getLong(3))));
                        break;
                    }
                    return arrayList10;
                } finally {
                    jjdVarF0.close();
                }
            case 27:
                t3a t3aVar10 = (t3a) this.x;
                d26.N(obj);
                cof cofVar = (cof) obj2;
                for (String str6 : bn1.O("shows", "movies", "anime")) {
                    t3aVar10.d(cof.h(str6));
                    t3aVar10.d(cof.c(str6));
                    t3aVar10.d(cof.b(str6));
                }
                t3aVar10.d(cofVar.b);
                return woiVar;
            case 28:
                a3g a3gVar = (a3g) this.x;
                d26.N(obj);
                n5g n5gVar4 = ((u3g) obj2).e;
                do {
                    value4 = n5gVar4.getValue();
                    z = a3gVar.a;
                    z2 = a3gVar.b;
                    z3 = a3gVar.c;
                    z4 = a3gVar.d;
                    z5 = a3gVar.e;
                    ((t3g) value4).getClass();
                } while (!n5gVar4.i(value4, new t3g(z, z2, z3, z4, z5)));
                return woiVar;
            default:
                k3b k3bVar2 = (k3b) this.x;
                d26.N(obj);
                Set set2 = (Set) k3bVar2.q;
                List list3 = (List) k3bVar2.t;
                dcg dcgVar = (dcg) obj2;
                n5g n5gVar5 = dcgVar.d;
                do {
                    value5 = n5gVar5.getValue();
                    ccgVar = (ccg) value5;
                    debVarM0 = ayc.m0(set2);
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Object obj12 : list3) {
                        Integer numValueOf = Integer.valueOf(((ngc) obj12).d);
                        Object objV = linkedHashMap2.get(numValueOf);
                        if (objV == null) {
                            objV = cg5.v(linkedHashMap2, numValueOf);
                        }
                        ((List) objV).add(obj12);
                    }
                    arrayList = new ArrayList(linkedHashMap2.size());
                    Iterator it3 = linkedHashMap2.entrySet().iterator();
                    while (true) {
                        Object next2 = null;
                        z6 = false;
                        if (it3.hasNext()) {
                            Iterator it4 = ((List) ((Map.Entry) it3.next()).getValue()).iterator();
                            if (it4.hasNext()) {
                                next2 = it4.next();
                                if (it4.hasNext()) {
                                    int i8 = ((ngc) next2).g;
                                    do {
                                        Object next3 = it4.next();
                                        int i9 = ((ngc) next3).g;
                                        if (i8 > i9) {
                                            next2 = next3;
                                            i8 = i9;
                                        }
                                    } while (it4.hasNext());
                                }
                            }
                            next2.getClass();
                            arrayList.add((ngc) next2);
                        }
                    }
                } while (!n5gVar5.i(value5, ccg.a(ccgVar, null, null, null, debVarM0, null, dcg.h(arrayList), false, false, false, null, 983)));
                p4g p4gVar5 = dcgVar.g;
                if (p4gVar5 != null) {
                    p4gVar5.l(null);
                }
                if (set2.isEmpty()) {
                    do {
                        value7 = n5gVar5.getValue();
                    } while (!n5gVar5.i(value7, ccg.a((ccg) value7, null, null, null, null, dvf.t, null, false, false, false, null, 1007)));
                } else {
                    ArrayList arrayList11 = new ArrayList();
                    for (Object obj13 : list3) {
                        if (set2.contains(Integer.valueOf(((ngc) obj13).d))) {
                            arrayList11.add(obj13);
                        }
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    int size7 = arrayList11.size();
                    while (i < size7) {
                        Object obj14 = arrayList11.get(i);
                        i++;
                        Integer numValueOf2 = Integer.valueOf(((ngc) obj14).d);
                        Object objV2 = linkedHashMap3.get(numValueOf2);
                        if (objV2 == null) {
                            objV2 = cg5.v(linkedHashMap3, numValueOf2);
                        }
                        ((List) objV2).add(obj14);
                    }
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap(kk8.Q(linkedHashMap3.size()));
                    for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
                        Object key = entry2.getKey();
                        Iterator it5 = ((List) entry2.getValue()).iterator();
                        if (it5.hasNext()) {
                            next = it5.next();
                            if (it5.hasNext()) {
                                int i10 = ((ngc) next).g;
                                do {
                                    Object next4 = it5.next();
                                    int i11 = ((ngc) next4).g;
                                    if (i10 > i11) {
                                        next = next4;
                                        i10 = i11;
                                    }
                                } while (it5.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        next.getClass();
                        linkedHashMap4.put(key, (ngc) next);
                    }
                    Set setL0 = cce.l0(set2, linkedHashMap4.keySet());
                    if (setL0.isEmpty()) {
                        do {
                            value6 = n5gVar5.getValue();
                        } while (!n5gVar5.i(value6, ccg.a((ccg) value6, null, null, null, null, dcg.h(linkedHashMap4.values()), null, false, false, false, null, 1007)));
                    } else {
                        dcgVar.g = i53.A(e9e.r(dcgVar), null, null, new rzd((Object) dcgVar, (Object) setL0, (Object) linkedHashMap4, (ja3) (z6 ? 1 : 0), (byte) 23), 3);
                    }
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t6a(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
    }
}
