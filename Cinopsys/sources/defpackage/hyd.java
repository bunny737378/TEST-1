package defpackage;

import android.content.Context;
import android.content.IntentSender;
import android.content.res.Resources;
import android.os.Parcel;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hyd implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ hyd(z4h z4hVar, a40 a40Var, xv7 xv7Var) {
        this.q = (byte) 28;
        this.t = a40Var;
        this.u = xv7Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0088  */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        a5h a5hVarB;
        a5h a5hVarB2;
        a5h a5hVarB3;
        ew ewVarL;
        u4h u4hVar;
        byte b = this.q;
        boolean z = false;
        f2gVarD = null;
        f2g f2gVarD = null;
        char c = 1;
        woi woiVar = woi.a;
        Object obj2 = this.u;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                ns7 ns7Var = (ns7) obj3;
                ((kd4) obj).getClass();
                h5 h5Var = new h5((wzd) obj2, (byte) 3);
                ns7Var.h().a(h5Var);
                return new db1(ns7Var, h5Var, (byte) 9);
            case 1:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((ut5) obj3).p(obj2, bool);
                return woiVar;
            case 2:
                ece eceVar = (ece) obj;
                eceVar.getClass();
                return z6e.h0(eceVar, (Context) obj3, ((mge) obj2).c);
            case 3:
                dh7 dh7Var = (dh7) obj;
                dh7Var.getClass();
                ((Map) obj3).put((q6h) obj2, new rma(i53.e(dh7Var, true).d()));
                return woiVar;
            case 4:
                sie sieVar = (sie) obj3;
                ztk ztkVar = (ztk) obj2;
                ei7 ei7Var = (ei7) obj;
                ei7Var.getClass();
                float f = sieVar.b / 2.0f;
                oy1 oy1Var = ei7Var.q;
                ((p26) oy1Var.t.t).E(f, f);
                try {
                    sieVar.b(ei7Var, ztkVar);
                    return woiVar;
                } finally {
                    float f2 = -f;
                    ((p26) oy1Var.t.t).E(f2, f2);
                }
            case 5:
                ut5 ut5Var = (ut5) obj3;
                j56 j56Var = (j56) obj2;
                ((kd4) obj).getClass();
                ut5Var.p(j56Var, Boolean.TRUE);
                return new db1(ut5Var, j56Var, (byte) 10);
            case 6:
                ph4 ph4Var = (ph4) obj;
                ph4Var.getClass();
                float fFloatValue = ((Number) ((d5g) obj3).getValue()).floatValue();
                float f3 = fFloatValue - 200.0f;
                ph4.U0(ph4Var, new fv7((List) obj2, null, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(fFloatValue)) << 32) | (((long) Float.floatToRawIntBits(fFloatValue)) & 4294967295L)), 0L, 0L, 0.0f, null, 0, 126);
                return woiVar;
            case 7:
                ((bze) obj3).V(new zve((nx4) obj2, ((Double) obj).doubleValue()));
                return woiVar;
            case 8:
                ns7 ns7Var2 = (ns7) obj3;
                ((kd4) obj).getClass();
                h5 h5Var2 = new h5((bze) obj2, (byte) 4);
                ns7Var2.h().a(h5Var2);
                return new db1(ns7Var2, h5Var2, (byte) 11);
            case 9:
                Integer num = (Integer) obj;
                num.getClass();
                ((bze) obj3).V(cve.a);
                ((gt5) obj2).j(num);
                return woiVar;
            case 10:
                cte cteVar = (cte) obj2;
                Integer num2 = (Integer) obj;
                num2.intValue();
                ((vt5) obj3).g(cteVar.a, num2, h7e.W(cteVar));
                return woiVar;
            case 11:
                cte cteVar2 = (cte) obj3;
                e4a e4aVar = (e4a) obj2;
                d0e d0eVar = (d0e) obj;
                d0eVar.getClass();
                int i = d0eVar.a;
                String str = d0eVar.h;
                if (str == null) {
                    str = cteVar2.a;
                }
                String str2 = str;
                wh9 wh9Var = wh9.v;
                String strC = d0eVar.d;
                if (strC == null) {
                    strC = bjb.C(i, "Season ");
                }
                String str3 = strC;
                Integer num3 = cteVar2.c;
                Double d = d0eVar.i;
                String str4 = d0eVar.j;
                String str5 = cteVar2.e;
                Integer numW = h7e.W(cteVar2);
                Integer numValueOf = Integer.valueOf(i);
                String str6 = cteVar2.a;
                Integer numW2 = h7e.W(cteVar2);
                String str7 = cteVar2.b;
                ea8 ea8Var = d0eVar.f;
                e4aVar.setValue(new snc(str2, wh9Var, str3, null, num3, d, null, null, mp4.q, str4, str5, null, null, null, null, false, numW, null, null, null, numValueOf, null, str6, numW2, str7, jsh.q, null, d3j.q, ea8Var != null ? ea8Var.toString() : null, false, null, false, null, false, false, null, false, false, false, -1641512952, -10, 63));
                return woiVar;
            case 12:
                Map map = (Map) obj2;
                iji ijiVar = (iji) obj;
                ijiVar.getClass();
                int iIntValue = ((Number) ijiVar.q).intValue();
                int iIntValue2 = ((Number) ijiVar.t).intValue();
                lv4 lv4Var = (lv4) ((LinkedHashMap) obj3).get(new k3b(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
                if ((lv4Var != null ? lv4Var.o : null) == null && !map.containsKey(new k3b(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)))) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.h = edg.v0(kadVar.a.c(uaf.Companion.serializer(), (uaf) obj3));
                kadVar.e((String) obj2, "allow_rewatch", false);
                return woiVar;
            case 14:
                ((Integer) obj).getClass();
                return ((Parcel) obj3).readValue((ClassLoader) obj2);
            case 15:
                l8e l8eVar = (l8e) obj;
                l8eVar.getClass();
                j8e.j(l8eVar, (String) obj3);
                j8e.l(l8eVar, (ArrayList) obj2);
                return woiVar;
            case 16:
                return ((Resources) obj3).getString(R.string.stats_count_of, x7g.d(((Long) obj).longValue()), (String) obj2);
            case 17:
                zd9 zd9Var = (zd9) obj3;
                zd9 zd9Var2 = (zd9) obj2;
                l8e l8eVar2 = (l8e) obj;
                l8eVar2.getClass();
                j8e.s(l8eVar2, zd9Var == zd9Var2);
                return woiVar;
            case 18:
                gt5 gt5Var = (gt5) obj3;
                Integer num4 = (Integer) obj;
                int iIntValue3 = num4.intValue();
                gt5Var.j(((Set) obj2).contains(num4) ? new a34(iIntValue3) : new z24(iIntValue3));
                return woiVar;
            case 19:
                int iIntValue4 = ((Integer) obj).intValue();
                return ((mx6) obj3).get(iIntValue4) + " " + ((ArrayList) obj2).get(iIntValue4);
            case 20:
                int iIntValue5 = ((Integer) obj).intValue();
                return ((List) obj3).get(iIntValue5) + " " + ((ArrayList) obj2).get(iIntValue5);
            case 21:
                ((kd4) obj).getClass();
                return new db1((ohg) obj3, (e4a) obj2, (byte) 12);
            case 22:
                l8e l8eVar3 = (l8e) obj;
                l8eVar3.getClass();
                j8e.j(l8eVar3, ((gfg) obj3).c + " " + ((String) obj2));
                return woiVar;
            case 23:
                ti8 ti8Var = (ti8) obj2;
                IntentSender intentSender = (IntentSender) obj;
                intentSender.getClass();
                if (((Boolean) ((e4a) obj3).getValue()).booleanValue()) {
                    ti8Var.P(new q57(intentSender, null, 0, 0), null);
                }
                return woiVar;
            case 24:
                ku1 ku1Var = (ku1) obj;
                return ku1Var.a(new hyd((Object) ((fje) obj3).a(ku1Var.q.i(), ku1Var.q.getLayoutDirection(), ku1Var), obj2, (byte) 25));
            case 25:
                v76.G((ph4) obj, (uua) obj3, ((i1h) obj2).a(), 0.0f, 60);
                return woiVar;
            case 26:
                return new db1((e4a) obj3, (c3a) obj2, (byte) 13);
            case 27:
                d3h d3hVar = (d3h) obj2;
                f0h f0hVar = (f0h) obj;
                ((et5) obj3).b();
                if (d3hVar != null ? ((Boolean) d3hVar.b()).booleanValue() : true) {
                    f0hVar.close();
                }
                return woiVar;
            case 28:
                a40 a40Var = (a40) obj3;
                c4b c4bVar = ((xv7) obj2).b;
                ezg ezgVar = (ezg) obj;
                pv7 pv7Var = (pv7) a40Var.a;
                a5h a5hVarB4 = pv7Var.b();
                f2g f2gVar = a5hVarB4 != null ? a5hVarB4.a : null;
                f2g f2gVarD2 = ((c4bVar.h() & 1) == 0 || (a5hVarB3 = pv7Var.b()) == null) ? null : a5hVarB3.b;
                if (f2gVar != null) {
                    f2gVarD2 = f2gVar.d(f2gVarD2);
                }
                f2g f2gVarD3 = ((c4bVar.h() & 2) == 0 || (a5hVarB2 = pv7Var.b()) == null) ? null : a5hVarB2.c;
                if (f2gVarD2 != null) {
                    f2gVarD3 = f2gVarD2.d(f2gVarD3);
                }
                if ((c4bVar.h() & 4) != 0 && (a5hVarB = pv7Var.b()) != null) {
                    f2gVarD = a5hVarB.d;
                }
                if (f2gVarD3 != null) {
                    f2gVarD = f2gVarD3.d(f2gVarD);
                }
                j1d j1dVar = new j1d();
                b40 b40Var = ezgVar.a;
                dng dngVar = new dng(j1dVar, a40Var, f2gVarD, c == true ? 1 : 0);
                z30 z30Var = new z30(b40Var);
                z30Var.e(dngVar);
                ezgVar.b = z30Var.j();
                return woiVar;
            default:
                z4h z4hVar = (z4h) obj3;
                a40 a40Var2 = (a40) obj2;
                xcd xcdVar = (xcd) obj;
                b40 b40Var2 = z4hVar.b;
                f4b f4bVar = z4hVar.a;
                u4h u4hVar2 = (u4h) f4bVar.getValue();
                if (!b40Var2.equals(u4hVar2 != null ? u4hVar2.a.a : null) || (u4hVar = (u4h) f4bVar.getValue()) == null) {
                    ewVarL = null;
                } else {
                    q1a q1aVar = u4hVar.b;
                    a40 a40VarC = z4h.c(a40Var2, u4hVar);
                    if (a40VarC != null) {
                        int i2 = a40VarC.c;
                        int i3 = a40VarC.b;
                        ewVarL = u4hVar.l(i3, i2);
                        b1d b1dVarB = u4hVar.b(i3);
                        int i4 = i2 - 1;
                        ewVarL.o(((((long) Float.floatToRawIntBits(q1aVar.d(i3) == q1aVar.d(i4) ? Math.min(u4hVar.b(i4).a, b1dVarB.a) : 0.0f)) << 32) | (((long) Float.floatToRawIntBits(b1dVarB.b)) & 4294967295L)) ^ (-9223372034707292160L));
                    } else {
                        ewVarL = null;
                    }
                }
                fje y4hVar = ewVarL != null ? new y4h(ewVarL) : null;
                if (y4hVar != null) {
                    xcdVar.s(y4hVar);
                    xcdVar.f(true);
                }
                return woiVar;
        }
    }

    public /* synthetic */ hyd(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
