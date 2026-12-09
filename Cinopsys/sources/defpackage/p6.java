package defpackage;

import com.cinopsys.movieshows.MainActivity;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class p6 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p6(byte b, ja3 ja3Var, Object obj, Object obj2) {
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
                ((p6) v((ja3) obj2, (v2) obj)).x(woiVar);
                return woiVar;
            case 1:
                ((p6) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 2:
                ((p6) v((ja3) obj2, (wv0) obj)).x(woiVar);
                return woiVar;
            case 3:
                ((p6) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 4:
                ((p6) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 5:
                ((p6) v((ja3) obj2, (dj4) obj)).x(woiVar);
                return woiVar;
            case 6:
                ((p6) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 7:
                ((p6) v((ja3) obj2, (vj1) obj)).x(woiVar);
                return woiVar;
            case 8:
                ((p6) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 9:
                ((p6) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 10:
                ((p6) v((ja3) obj2, (ze) obj)).x(woiVar);
                return woiVar;
            case 11:
                ((p6) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 12:
                ((p6) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((p6) v((ja3) obj2, (k3b) obj)).x(woiVar);
                return woiVar;
            case 14:
                ((p6) v((ja3) obj2, (String) obj)).x(woiVar);
                return woiVar;
            case 15:
                return ((p6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 16:
                return ((p6) v((ja3) obj2, (bjd) obj)).x(woiVar);
            case 17:
                ((p6) v((ja3) obj2, (s4c) obj)).x(woiVar);
                return woiVar;
            case 18:
                ((p6) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 19:
                ((p6) v((ja3) obj2, (gt5) obj)).x(woiVar);
                return woiVar;
            case 20:
                ((p6) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 21:
                ((p6) v((ja3) obj2, (k3b) obj)).x(woiVar);
                return woiVar;
            case 22:
                ((p6) v((ja3) obj2, (String) obj)).x(woiVar);
                return woiVar;
            case 23:
                return ((p6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 24:
                return ((p6) v((ja3) obj2, (jj7) obj)).x(woiVar);
            case 25:
                return ((p6) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 26:
                ((p6) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
            case 27:
                ((p6) v((ja3) obj2, (t3a) obj)).x(woiVar);
                return woiVar;
            case 28:
                ((p6) v((ja3) obj2, (v30) obj)).x(woiVar);
                return woiVar;
            default:
                ((p6) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                p6 p6Var = new p6((r6) obj2, ja3Var, (byte) 0);
                p6Var.x = obj;
                return p6Var;
            case 1:
                return new p6((byte) 1, ja3Var, (et5) this.x, (e4a) obj2);
            case 2:
                p6 p6Var2 = new p6((gl) obj2, ja3Var, (byte) 2);
                p6Var2.x = obj;
                return p6Var2;
            case 3:
                return new p6((byte) 3, ja3Var, (gba) this.x, (e4a) obj2);
            case 4:
                return new p6((byte) 4, ja3Var, (eb0) this.x, (ha0) obj2);
            case 5:
                p6 p6Var3 = new p6((b41) obj2, ja3Var, (byte) 5);
                p6Var3.x = obj;
                return p6Var3;
            case 6:
                p6 p6Var4 = new p6((yc1) obj2, ja3Var, (byte) 6);
                p6Var4.x = obj;
                return p6Var4;
            case 7:
                p6 p6Var5 = new p6((yj1) obj2, ja3Var, (byte) 7);
                p6Var5.x = obj;
                return p6Var5;
            case 8:
                return new p6((byte) 8, ja3Var, (dz1) this.x, (Set) obj2);
            case 9:
                return new p6((byte) 9, ja3Var, (e4a) this.x, (e4a) obj2);
            case 10:
                p6 p6Var6 = new p6((m62) obj2, ja3Var, (byte) 10);
                p6Var6.x = obj;
                return p6Var6;
            case 11:
                p6 p6Var7 = new p6((ze) obj2, ja3Var, (byte) 11);
                p6Var7.x = obj;
                return p6Var7;
            case 12:
                p6 p6Var8 = new p6((br2) obj2, ja3Var, (byte) 12);
                p6Var8.x = obj;
                return p6Var8;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                p6 p6Var9 = new p6((p93) obj2, ja3Var, (byte) 13);
                p6Var9.x = obj;
                return p6Var9;
            case 14:
                p6 p6Var10 = new p6((wd3) obj2, ja3Var, (byte) 14);
                p6Var10.x = obj;
                return p6Var10;
            case 15:
                p6 p6Var11 = new p6((bi3) obj2, ja3Var, (byte) 15);
                p6Var11.x = obj;
                return p6Var11;
            case 16:
                p6 p6Var12 = new p6((qk3) obj2, ja3Var, (byte) 16);
                p6Var12.x = obj;
                return p6Var12;
            case 17:
                p6 p6Var13 = new p6((ea4) obj2, ja3Var, (byte) 17);
                p6Var13.x = obj;
                return p6Var13;
            case 18:
                return new p6((byte) 18, ja3Var, (vtc) this.x, (cn) obj2);
            case 19:
                p6 p6Var14 = new p6((fx4) obj2, ja3Var, (byte) 19);
                p6Var14.x = obj;
                return p6Var14;
            case 20:
                return new p6((byte) 20, ja3Var, (ck5) this.x, (e4a) obj2);
            case 21:
                p6 p6Var15 = new p6((zm5) obj2, ja3Var, (byte) 21);
                p6Var15.x = obj;
                return p6Var15;
            case 22:
                p6 p6Var16 = new p6((cx5) obj2, ja3Var, (byte) 22);
                p6Var16.x = obj;
                return p6Var16;
            case 23:
                return new p6((byte) 23, ja3Var, (c46) this.x, (yj4) obj2);
            case 24:
                p6 p6Var17 = new p6((ch7) obj2, ja3Var, (byte) 24);
                p6Var17.x = obj;
                return p6Var17;
            case 25:
                return new p6((byte) 25, ja3Var, (gt5) this.x, (File) obj2);
            case 26:
                return new p6((byte) 26, ja3Var, (MainActivity) this.x, (e4a) obj2);
            case 27:
                p6 p6Var18 = new p6((n29) obj2, ja3Var, (byte) 27);
                p6Var18.x = obj;
                return p6Var18;
            case 28:
                p6 p6Var19 = new p6((fj9) obj2, ja3Var, (byte) 28);
                p6Var19.x = obj;
                return p6Var19;
            default:
                return new p6((byte) 29, ja3Var, (nv9) this.x, (gt5) obj2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        Object value;
        Object value2;
        Object value3;
        uj4 uj4VarA;
        Object value4;
        Object value5;
        mx6 mx6VarH0;
        deb debVarM0;
        Object value6;
        cn cnVar;
        et5 et5Var;
        Object value7;
        w73 w73Var;
        String str;
        String str2;
        String str3;
        String str4;
        Object acdVar;
        Object value8;
        byte b = this.w;
        int i = 0;
        int i2 = 0;
        boolean z = false;
        ja3 ja3Var = null;
        woi woiVar = woi.a;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                v2 v2Var = (v2) this.x;
                d26.N(obj);
                n5g n5gVar = ((r6) obj2).d;
                j6 j6Var = new j6(v2Var, true);
                n5gVar.getClass();
                n5gVar.n(null, j6Var);
                return woiVar;
            case 1:
                d26.N(obj);
                if (((ei) ((e4a) obj2).getValue()).k) {
                    ((et5) this.x).b();
                }
                return woiVar;
            case 2:
                wv0 wv0Var = (wv0) this.x;
                d26.N(obj);
                n5g n5gVar2 = ((gl) obj2).h;
                do {
                    value = n5gVar2.getValue();
                } while (!n5gVar2.i(value, zk.a((zk) value, false, 0, false, false, false, false, false, false, false, false, false, wv0Var, false, null, null, false, 63487)));
                return woiVar;
            case 3:
                d26.N(obj);
                if (((Boolean) ((e4a) obj2).getValue()).booleanValue()) {
                    dba dbaVar = ((gba) this.x).b;
                    i53.A(dbaVar.d, null, null, new bi8(dbaVar, null), 3);
                }
                return woiVar;
            case 4:
                d26.N(obj);
                eb0 eb0Var = (eb0) this.x;
                eb0Var.b.a((ha0) obj2);
                n5g n5gVar3 = eb0Var.d;
                do {
                    value2 = n5gVar3.getValue();
                } while (!n5gVar3.i(value2, new Integer(((Number) value2).intValue() + 1)));
                return woiVar;
            case 5:
                dj4 dj4Var = (dj4) this.x;
                d26.N(obj);
                b41 b41Var = (b41) obj2;
                n5g n5gVar4 = b41Var.c;
                do {
                    value3 = n5gVar4.getValue();
                    uj4 uj4Var = (uj4) value3;
                    if (dj4Var instanceof cj4) {
                        uj4VarA = uj4.a(uj4Var, null, null, null, false, null, true, false, null, 223);
                    } else if (dj4Var instanceof bj4) {
                        uj4VarA = uj4.a(uj4Var, null, null, null, false, null, false, false, tj4.u, 95);
                    } else {
                        uj4VarA = (!(dj4Var instanceof zi4) || ((zi4) dj4Var).a) ? uj4.a(uj4Var, null, null, null, false, null, false, false, null, 223) : uj4.a(uj4Var, null, null, null, false, null, false, false, tj4.v, 95);
                    }
                } while (!n5gVar4.i(value3, uj4VarA));
                if ((dj4Var instanceof zi4) && !((zi4) dj4Var).a) {
                    b41Var.g();
                }
                return woiVar;
            case 6:
                t3a t3aVar = (t3a) this.x;
                d26.N(obj);
                yc1 yc1Var = (yc1) obj2;
                t3aVar.d(yc1Var.b);
                t3aVar.d(yc1Var.c);
                t3aVar.d(yc1Var.d);
                t3aVar.d(yc1Var.e);
                t3aVar.d(yc1Var.f);
                t3aVar.d(yc1Var.g);
                t3aVar.d(yc1Var.h);
                yc1Var.b(t3aVar);
                return woiVar;
            case 7:
                vj1 vj1Var = (vj1) this.x;
                d26.N(obj);
                ((yj1) obj2).c.j(vj1Var);
                return woiVar;
            case 8:
                d26.N(obj);
                dz1 dz1Var = (dz1) this.x;
                Set set = (Set) obj2;
                dz1Var.getClass();
                set.getClass();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : set) {
                    if (dz1Var.e.add((String) obj3)) {
                        arrayList.add(obj3);
                    }
                }
                int size = arrayList.size();
                while (i < size) {
                    Object obj4 = arrayList.get(i);
                    i++;
                    i53.A(dz1Var.b, null, null, new a0((byte) 15, ja3Var, (Object) dz1Var, obj4), 3);
                }
                return woiVar;
            case 9:
                d26.N(obj);
                if (((Boolean) ((e4a) this.x).getValue()).booleanValue()) {
                    ((e4a) obj2).setValue(null);
                }
                return woiVar;
            case 10:
                ze zeVar = (ze) this.x;
                d26.N(obj);
                n5g n5gVar5 = ((m62) obj2).f;
                do {
                    value4 = n5gVar5.getValue();
                } while (!n5gVar5.i(value4, v82.a((v82) value4, null, zeVar, null, false, false, false, false, null, null, null, null, null, null, 8189)));
                return woiVar;
            case 11:
                t3a t3aVar2 = (t3a) this.x;
                d26.N(obj);
                ze zeVar2 = (ze) obj2;
                t3aVar2.e(o72.e, zeVar2.a.name());
                t3aVar2.e(o72.f, zeVar2.b);
                t3aVar2.e(o72.g, zeVar2.c);
                t3aVar2.e(o72.h, zeVar2.d);
                String str5 = zeVar2.e;
                if (str5 != null) {
                    t3aVar2.e(o72.i, str5);
                } else {
                    t3aVar2.d(o72.i);
                }
                String str6 = zeVar2.f;
                if (str6 != null) {
                    t3aVar2.e(o72.j, str6);
                } else {
                    t3aVar2.d(o72.j);
                }
                b3.s(zeVar2.g, t3aVar2, o72.k);
                b3.s(zeVar2.h, t3aVar2, o72.l);
                Integer num = zeVar2.i;
                if (num != null) {
                    t3aVar2.e(o72.m, new Integer(num.intValue()));
                } else {
                    t3aVar2.d(o72.m);
                }
                String str7 = zeVar2.j;
                if (str7 != null) {
                    t3aVar2.e(o72.n, str7);
                } else {
                    t3aVar2.d(o72.n);
                }
                Integer num2 = zeVar2.k;
                if (num2 != null) {
                    t3aVar2.e(o72.o, new Integer(num2.intValue()));
                } else {
                    t3aVar2.d(o72.o);
                }
                Integer num3 = zeVar2.l;
                if (num3 != null) {
                    t3aVar2.e(o72.p, new Integer(num3.intValue()));
                } else {
                    t3aVar2.d(o72.p);
                }
                Integer num4 = zeVar2.m;
                if (num4 != null) {
                    t3aVar2.e(o72.q, new Integer(num4.intValue()));
                } else {
                    t3aVar2.d(o72.q);
                }
                t3aVar2.e(o72.r, zeVar2.n.name());
                Long l = zeVar2.o;
                if (l != null) {
                    b3.s(l.longValue(), t3aVar2, o72.s);
                } else {
                    t3aVar2.d(o72.s);
                }
                String str8 = zeVar2.p;
                if (str8 != null) {
                    t3aVar2.e(o72.t, str8);
                } else {
                    t3aVar2.d(o72.t);
                }
                return woiVar;
            case 12:
                t3a t3aVar3 = (t3a) this.x;
                d26.N(obj);
                qpb qpbVar = fr2.c;
                t3aVar3.e(fr2.c, ((br2) obj2).name());
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                k3b k3bVar = (k3b) this.x;
                d26.N(obj);
                List list = (List) k3bVar.q;
                Set set2 = (Set) k3bVar.t;
                n5g n5gVar6 = ((p93) obj2).d;
                do {
                    value5 = n5gVar6.getValue();
                    mx6VarH0 = ayc.h0(list);
                    debVarM0 = ayc.m0(set2);
                    ((l93) value5).getClass();
                    mx6VarH0.getClass();
                } while (!n5gVar6.i(value5, new l93(mx6VarH0, debVarM0)));
                return woiVar;
            case 14:
                String str9 = (String) this.x;
                d26.N(obj);
                ((wd3) obj2).h(str9);
                return woiVar;
            case 15:
                hc3 hc3Var = (hc3) this.x;
                d26.N(obj);
                bi3 bi3Var = (bi3) obj2;
                AtomicReference atomicReference = bi3Var.b;
                p4g p4gVarA = i53.A(hc3Var, null, null, new cr((byte) 9, ja3Var, (u97) atomicReference.getAndSet(null), bi3Var), 3);
                while (!atomicReference.compareAndSet(null, p4gVarA)) {
                    if (atomicReference.get() != null) {
                        return Boolean.valueOf(z);
                    }
                }
                z = true;
                return Boolean.valueOf(z);
            case 16:
                bjd bjdVar = (bjd) this.x;
                d26.N(obj);
                jjd jjdVarF0 = bjdVar.f0("SELECT * FROM custom_media_images");
                try {
                    int iP = dtk.p(jjdVarF0, "id");
                    int iP2 = dtk.p(jjdVarF0, "media_type");
                    int iP3 = dtk.p(jjdVarF0, "tmdb_id");
                    int iP4 = dtk.p(jjdVarF0, "entity_backend_id");
                    int iP5 = dtk.p(jjdVarF0, "custom_poster_url");
                    int iP6 = dtk.p(jjdVarF0, "custom_backdrop_url");
                    int iP7 = dtk.p(jjdVarF0, "updated_at");
                    ArrayList arrayList2 = new ArrayList();
                    while (jjdVarF0.Z()) {
                        arrayList2.add(new rk3(jjdVarF0.getLong(iP), hi2.o(jjdVarF0.L(iP2)), (int) jjdVarF0.getLong(iP3), jjdVarF0.L(iP4), jjdVarF0.isNull(iP5) ? null : jjdVarF0.L(iP5), jjdVarF0.isNull(iP6) ? null : jjdVarF0.L(iP6), jjdVarF0.getLong(iP7)));
                        break;
                    }
                    return arrayList2;
                } finally {
                    jjdVarF0.close();
                }
            case 17:
                s4c s4cVar = (s4c) this.x;
                d26.N(obj);
                n5g n5gVar7 = ((ea4) obj2).h;
                do {
                    value6 = n5gVar7.getValue();
                } while (!n5gVar7.i(value6, u94.a((u94) value6, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, false, null, null, null, false, null, false, s4cVar, null, null, 2013265919)));
                return woiVar;
            case 18:
                d26.N(obj);
                if (((vtc) this.x) == vtc.t && (cnVar = (cn) obj2) != null && (et5Var = cnVar.f) != null) {
                    et5Var.b();
                }
                return woiVar;
            case 19:
                gt5 gt5Var = (gt5) this.x;
                d26.N(obj);
                ((fx4) obj2).w(gt5Var);
                return woiVar;
            case 20:
                d26.N(obj);
                if (((Boolean) ((e4a) obj2).getValue()).booleanValue()) {
                    ck5.b((ck5) this.x);
                }
                return woiVar;
            case 21:
                zm5 zm5Var = (zm5) obj2;
                k3b k3bVar2 = (k3b) this.x;
                d26.N(obj);
                Map map = (Map) k3bVar2.q;
                Map map2 = (Map) k3bVar2.t;
                List listN1 = ql2.n1(map.entrySet(), new n75((byte) 17));
                ArrayList arrayList3 = new ArrayList(rl2.t0(listN1, 10));
                Iterator it = listN1.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) ((Map.Entry) it.next()).getKey()).intValue();
                    jgb jgbVar = (jgb) bjb.g(iIntValue, map2);
                    if (jgbVar != null) {
                        str = jgbVar.f;
                        str2 = jgbVar.g;
                        str3 = jgbVar.h;
                        str4 = jgbVar.i;
                    } else {
                        str = null;
                        str2 = null;
                        str3 = null;
                        str4 = null;
                    }
                    arrayList3.add(new an5(str, iIntValue, str2, str3, str4));
                }
                n5g n5gVar8 = zm5Var.g;
                do {
                    value7 = n5gVar8.getValue();
                } while (!n5gVar8.i(value7, vm5.a((vm5) value7, ayc.h0(arrayList3), null, false, false, 28)));
                ArrayList arrayList4 = new ArrayList();
                int size2 = arrayList3.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj5 = arrayList3.get(i3);
                    i3++;
                    if (((an5) obj5).b == null) {
                        arrayList4.add(obj5);
                    }
                }
                ArrayList arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
                int size3 = arrayList4.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj6 = arrayList4.get(i4);
                    i4++;
                    arrayList5.add(new Integer(((an5) obj6).a));
                }
                ArrayList arrayList6 = new ArrayList();
                int size4 = arrayList5.size();
                while (i2 < size4) {
                    Object obj7 = arrayList5.get(i2);
                    i2++;
                    if (zm5Var.i.add(Integer.valueOf(((Number) obj7).intValue()))) {
                        arrayList6.add(obj7);
                    }
                }
                if (!arrayList6.isEmpty() && (w73Var = (w73) zm5Var.e.get(zm5Var.b)) != null) {
                    i53.A(e9e.r(zm5Var), null, null, new n54(arrayList6, w73Var, zm5Var, (ja3) null), 3);
                }
                return woiVar;
            case 22:
                String str10 = (String) this.x;
                d26.N(obj);
                ((cx5) obj2).e(str10);
                return woiVar;
            case 23:
                d26.N(obj);
                d46 d46Var = ((c46) this.x).e;
                String str11 = ((yj4) obj2).a;
                d46Var.getClass();
                return d46.e(d46.a(str11));
            case 24:
                d26.N(obj);
                jj7 jj7Var = (jj7) this.x;
                jv5 jv5Var = (jv5) jj7Var.c(5);
                if (!jv5Var.q.equals(jj7Var)) {
                    jv5Var.d();
                    jv5.e(jv5Var.t, jj7Var);
                }
                ch7 ch7Var = (ch7) obj2;
                ij7 ij7Var = (ij7) jv5Var;
                int iQ = ((jj7) ij7Var.t).q();
                ij7Var.d();
                ((jj7) ij7Var.t).s(iQ);
                ij7Var.d();
                ((jj7) ij7Var.t).n();
                for (Map.Entry entry : ch7Var.b.entrySet()) {
                    nj7 nj7Var = (nj7) entry.getKey();
                    int iIntValue2 = ((Number) entry.getValue()).intValue();
                    if (ch7Var.e.contains(new Integer(iIntValue2))) {
                        kj7 kj7VarO = lj7.o();
                        kj7VarO.d();
                        ((lj7) kj7VarO.t).p(nj7Var);
                        kj7VarO.d();
                        ((lj7) kj7VarO.t).q(iIntValue2);
                        ij7Var.d();
                        ((jj7) ij7Var.t).m((lj7) kj7VarO.b());
                    }
                }
                return ij7Var.b();
            case 25:
                File file = (File) obj2;
                d26.N(obj);
                try {
                    ((gt5) this.x).j(file);
                    acdVar = file.getAbsolutePath();
                    break;
                } catch (CancellationException e) {
                    file.delete();
                    throw e;
                } catch (Exception e2) {
                    file.delete();
                    acdVar = new acd(e2);
                }
                return new dcd(acdVar);
            case 26:
                d26.N(obj);
                int i5 = MainActivity.M0;
                if (((Boolean) ((e4a) obj2).getValue()).booleanValue()) {
                    ((MainActivity) this.x).w();
                }
                return woiVar;
            case 27:
                t3a t3aVar4 = (t3a) this.x;
                d26.N(obj);
                qpb qpbVar2 = m29.b;
                n29 n29Var = (n29) obj2;
                t3aVar4.e(m29.b, new Integer(n29Var.a));
                t3aVar4.e(m29.c, new Integer(n29Var.b));
                b3.s(n29Var.c, t3aVar4, m29.d);
                return woiVar;
            case 28:
                v30 v30Var = (v30) this.x;
                d26.N(obj);
                n5g n5gVar9 = ((fj9) obj2).c;
                do {
                    value8 = n5gVar9.getValue();
                } while (!n5gVar9.i(value8, ej9.a((ej9) value8, false, null, null, false, v30Var, 15)));
                return woiVar;
            default:
                gt5 gt5Var2 = (gt5) obj2;
                d26.N(obj);
                if (gk7.B((nv9) this.x) != null) {
                    gt5Var2.j(ow9.a);
                    gt5Var2.j(sw9.a);
                    gt5Var2.j(rw9.a);
                }
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p6(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
    }
}
