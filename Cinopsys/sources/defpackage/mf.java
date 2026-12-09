package defpackage;

import android.net.Uri;
import android.util.Log;
import com.amazon.device.iap.model.UserData;
import com.cinopsys.movieshows.MainActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mf implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ mf(ru7 ru7Var, t8g t8gVar, et5 et5Var, e4a e4aVar) {
        this.q = (byte) 17;
        this.v = ru7Var;
        this.w = t8gVar;
        this.u = et5Var;
        this.t = e4aVar;
    }

    private final Object a(Object obj) throws JSONException {
        Long lValueOf;
        Object string;
        Object next;
        ai2 ai2Var = (ai2) this.u;
        wla wlaVar = (wla) this.v;
        Object obj2 = (String) this.w;
        wla wlaVar2 = (wla) this.t;
        List<ljc> list = (List) obj;
        list.getClass();
        boolean zIsEmpty = list.isEmpty();
        woi woiVar = woi.a;
        if (!zIsEmpty) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((ljc) it.next()).c.u == ntb.INAPP) {
                    ujc ujcVar = new ujc(wjc.UnsupportedError, "Offline entitlements are not supported for one time purchases. Found one time purchases. See for more info: https://rev.cat/offline-entitlements");
                    Log.e("[Purchases] - ERROR", String.format("Error computing offline CustomerInfo. Will return original error. Creation error: %s", Arrays.copyOf(new Object[]{ujcVar}, 1)));
                    m64 m64Var = (m64) ai2Var.v;
                    if (m64Var != null) {
                        m64Var.b(ujcVar);
                    }
                    wlaVar.j(ujcVar);
                    return woiVar;
                }
            }
        }
        JSONObject jSONObject = new JSONObject();
        Date date = new Date();
        Object objB = b97.b(date);
        jSONObject.put("request_date", objB);
        jSONObject.put("request_date_ms", date.getTime());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("original_app_user_id", obj2);
        jSONObject2.put("original_application_version", "1.0");
        ArrayList arrayList = new ArrayList();
        for (ljc ljcVar : list) {
            List list2 = ljcVar.d;
            ArrayList arrayList2 = new ArrayList(rl2.t0(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(new k3b((String) it2.next(), ljcVar));
            }
            vl2.x0(arrayList, arrayList2);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj3 = arrayList.get(i);
            i++;
            k3b k3bVar = (k3b) obj3;
            String str = (String) k3bVar.q;
            Object objU = linkedHashMap.get(str);
            if (objU == null) {
                objU = cg5.u(str, linkedHashMap);
            }
            ((List) objU).add((ljc) k3bVar.t);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kk8.Q(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            List list3 = (List) entry.getValue();
            Iterator it3 = list3.iterator();
            if (it3.hasNext()) {
                next = it3.next();
                if (it3.hasNext()) {
                    Date date2 = ((ljc) next).e;
                    long time = date2 != null ? date2.getTime() : Long.MAX_VALUE;
                    do {
                        Object next2 = it3.next();
                        Date date3 = ((ljc) next2).e;
                        long time2 = date3 != null ? date3.getTime() : Long.MAX_VALUE;
                        if (time < time2) {
                            next = next2;
                            time = time2;
                        }
                    } while (it3.hasNext());
                }
            } else {
                next = null;
            }
            ljc ljcVar2 = (ljc) next;
            if (ljcVar2 == null) {
                ljcVar2 = (ljc) ql2.K0(list3);
            }
            linkedHashMap2.put(key, ljcVar2);
        }
        JSONObject jSONObject3 = new JSONObject();
        Iterator it4 = linkedHashMap2.entrySet().iterator();
        while (it4.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it4.next();
            String str2 = (String) entry2.getKey();
            ljc ljcVar3 = (ljc) entry2.getValue();
            JSONObject jSONObject4 = new JSONObject();
            Iterator it5 = it4;
            Date date4 = ljcVar3.e;
            jSONObject4.put("expires_date", date4 != null ? b97.b(date4) : null);
            jSONObject4.put("product_identifier", ljcVar3.a);
            wla wlaVar3 = wlaVar2;
            ai2 ai2Var2 = ai2Var;
            jSONObject4.put("purchase_date", b97.b(new Date(ljcVar3.c.v)));
            String str3 = ljcVar3.b;
            if (str3 != null) {
                jSONObject4.put("product_plan_identifier", str3);
            }
            jSONObject3.put(str2, jSONObject4);
            it4 = it5;
            wlaVar2 = wlaVar3;
            ai2Var = ai2Var2;
        }
        wla wlaVar4 = wlaVar2;
        ai2 ai2Var3 = ai2Var;
        jSONObject2.put("entitlements", jSONObject3);
        jSONObject2.put("first_seen", objB);
        Iterator it6 = list.iterator();
        if (it6.hasNext()) {
            Iterator it7 = it6;
            lValueOf = Long.valueOf(((ljc) it6.next()).c.v);
            while (it7.hasNext()) {
                Iterator it8 = it7;
                List list4 = list;
                Long lValueOf2 = Long.valueOf(((ljc) it7.next()).c.v);
                if (lValueOf.compareTo(lValueOf2) > 0) {
                    lValueOf = lValueOf2;
                }
                list = list4;
                it7 = it8;
            }
        } else {
            lValueOf = null;
        }
        List list5 = list;
        if (lValueOf != null) {
            Date date5 = new Date(lValueOf.longValue());
            TimeZone timeZone = xr6.a;
            GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone, Locale.US);
            gregorianCalendar.setTime(date5);
            StringBuilder sb = new StringBuilder(19 + (timeZone.getRawOffset() == 0 ? 1 : 6));
            xr6.a(sb, gregorianCalendar.get(1), 4);
            sb.append('-');
            xr6.a(sb, gregorianCalendar.get(2) + 1, 2);
            sb.append('-');
            xr6.a(sb, gregorianCalendar.get(5), 2);
            sb.append('T');
            xr6.a(sb, gregorianCalendar.get(11), 2);
            sb.append(':');
            xr6.a(sb, gregorianCalendar.get(12), 2);
            sb.append(':');
            xr6.a(sb, gregorianCalendar.get(13), 2);
            int offset = timeZone.getOffset(gregorianCalendar.getTimeInMillis());
            if (offset != 0) {
                int i2 = offset / 60000;
                int iAbs = Math.abs(i2 / 60);
                int iAbs2 = Math.abs(i2 % 60);
                sb.append(offset < 0 ? '-' : '+');
                xr6.a(sb, iAbs, 2);
                sb.append(':');
                xr6.a(sb, iAbs2, 2);
            } else {
                sb.append('Z');
            }
            string = sb.toString();
        } else {
            string = null;
        }
        String str4 = "original_purchase_date";
        jSONObject2.put("original_purchase_date", string);
        jSONObject2.put("non_subscriptions", new JSONObject());
        JSONObject jSONObject5 = new JSONObject();
        Iterator it9 = list5.iterator();
        while (it9.hasNext()) {
            ljc ljcVar4 = (ljc) it9.next();
            String str5 = ljcVar4.a;
            JSONObject jSONObject6 = new JSONObject();
            Object objB2 = JSONObject.NULL;
            Iterator it10 = it9;
            jSONObject6.put("billing_issues_detected_at", objB2);
            List list6 = list5;
            jSONObject6.put("is_sandbox", false);
            woi woiVar2 = woiVar;
            Date date6 = new Date(ljcVar4.c.v);
            jSONObject6.put(str4, b97.b(date6));
            jSONObject6.put("purchase_date", b97.b(date6));
            ai2 ai2Var4 = ai2Var3;
            String strName = ((k90) ai2Var4.u).c.name();
            Locale locale = Locale.ROOT;
            String lowerCase = strName.toLowerCase(locale);
            lowerCase.getClass();
            String str6 = str4;
            jSONObject6.put("store", lowerCase);
            jSONObject6.put("unsubscribe_detected_at", objB2);
            jSONObject6.put("product_plan_identifier", ljcVar4.b);
            Date date7 = ljcVar4.e;
            if (date7 != null) {
                objB2 = b97.b(date7);
            }
            jSONObject6.put("expires_date", objB2);
            jSONObject6.put("management_url", ai2Var4.A());
            String lowerCase2 = ljcVar4.g.name().toLowerCase(locale);
            lowerCase2.getClass();
            jSONObject6.put("period_type", lowerCase2);
            jSONObject5.put(str5, jSONObject6);
            list5 = list6;
            str4 = str6;
            woiVar = woiVar2;
            ai2Var3 = ai2Var4;
            it9 = it10;
        }
        woi woiVar3 = woiVar;
        jSONObject2.put("subscriptions", jSONObject5);
        jSONObject2.put("management_url", ai2Var3.A());
        jSONObject.put("subscriber", jSONObject2);
        yxi yxiVar = yxi.VERIFIED_ON_DEVICE;
        cm3 cm3Var = cm3.OFFLINE_ENTITLEMENTS;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : list5) {
            if (!((ljc) obj4).f) {
                arrayList3.add(obj4);
            }
        }
        ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj5 = arrayList3.get(i3);
            i3++;
            arrayList4.add(((ljc) obj5).a);
        }
        wlaVar4.j(pp6.f(jSONObject, date, yxiVar, cm3Var, false, ql2.D1(arrayList4)));
        return woiVar3;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0274  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        ph4 ph4Var;
        float f;
        ph4 ph4Var2;
        rma rmaVar;
        rma rmaVar2;
        lob lobVar;
        Boolean bool;
        byte b = this.q;
        byte b2 = 24;
        byte b3 = 14;
        byte b4 = 5;
        float f2 = 0.0f;
        byte b5 = 2;
        boolean zBooleanValue = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        byte b6 = 1;
        woi woiVar = woi.a;
        Object obj2 = this.t;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.u;
        switch (b) {
            case 0:
                Object[] objArr3 = ' ';
                ArrayList arrayList = (ArrayList) obj3;
                gt5 gt5Var = (gt5) obj2;
                ph4 ph4Var3 = (ph4) obj;
                ph4Var3.getClass();
                float fFloatValue = ((Number) ((et5) obj5).b()).floatValue();
                float fL = dg.l(fFloatValue);
                ListIterator listIterator = ((pw7) obj4).listIterator(0);
                while (true) {
                    ow7 ow7Var = (ow7) listIterator;
                    if (!ow7Var.hasNext()) {
                        Object[] objArr4 = objArr3;
                        ph4 ph4Var4 = ph4Var3;
                        float f3 = f2;
                        int size = arrayList.size();
                        int i = 0;
                        int i2 = 0;
                        while (i < size) {
                            Object obj6 = arrayList.get(i);
                            i++;
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            int iIntValue = ((Number) obj6).intValue();
                            float f4 = f3;
                            float fT = zsk.t((fFloatValue - (((i2 * 0.07f) + 0.42f) + 0.2f)) / 0.12f, f4, 1.0f);
                            if (0.001f > fT || fT > 0.999f) {
                                ph4Var = ph4Var4;
                            } else {
                                ph4Var = ph4Var4;
                                ph4.X0(ph4Var, wl2.c((1.0f - fT) * 0.5f * fL, ((ag5) dg.m.get(i2)).a), (nl4.d.b(fT) * ph4Var4.y0(14.0f)) + (ph4Var4.y0(52.0f) / 2.0f), (((long) Float.floatToRawIntBits((ph4Var4.y0(52.0f) / 2.0f) + ph4Var4.y0(((cf4) gt5Var.j(Integer.valueOf(iIntValue))).q))) << (objArr4 == true ? 1L : 0L)) | (((long) Float.floatToRawIntBits(ph4Var4.y0(202.0f))) & 4294967295L), 0.0f, new gdg(ph4Var4.y0(2.0f), 0.0f, 0, 0, null, 30), 0, 104);
                            }
                            i2 = i3;
                            f3 = f4;
                            ph4Var4 = ph4Var;
                        }
                        return woiVar;
                    }
                    np7 np7Var = (np7) ow7Var.next();
                    long jM = dg.m(np7Var.b, ph4Var3);
                    long jM2 = dg.m(np7Var.c, ph4Var3);
                    long jM3 = dg.m(np7Var.d, ph4Var3);
                    float f5 = (fFloatValue - np7Var.e) / np7Var.f;
                    sh3 sh3Var = nl4.e;
                    float fB = sh3Var.b(zsk.t(f5, f2, 1.0f));
                    Object[] objArr5 = objArr3;
                    float fB2 = sh3Var.b(zsk.t(f5 - 0.4f, f2, 1.0f));
                    if (f5 > f2 && fB > fB2) {
                        long j = dg.j(fB2, jM, jM2, jM3);
                        int i4 = b6;
                        while (i4 < 21) {
                            float f6 = i4 / 20.0f;
                            long j2 = dg.j(lra.c(fB, fB2, f6, fB2), jM, jM2, jM3);
                            float f7 = f2;
                            ph4 ph4Var5 = ph4Var3;
                            ph4.x(ph4Var5, wl2.c(0.6f * f6 * f6 * fL, np7Var.a.a), j, j2, ph4Var3.y0((f6 * 8.0f) + 1.0f + f7), 1, null, 0.0f, 480);
                            i4++;
                            ph4Var3 = ph4Var5;
                            j = j2;
                            jM = jM;
                            jM2 = jM2;
                            jM3 = jM3;
                            f2 = f7;
                        }
                    }
                    objArr3 = objArr5 == true ? 1 : 0;
                    ph4Var3 = ph4Var3;
                    f2 = f2;
                    b6 = 1;
                }
                break;
            case 1:
                final vn vnVar = (vn) obj5;
                final gt5 gt5Var2 = (gt5) obj2;
                final Set set = (Set) obj4;
                final gt5 gt5Var3 = (gt5) obj3;
                ujc ujcVar = (ujc) obj;
                if (ujcVar == null) {
                    vnVar.E.c(new gt5() { // from class: qn
                        @Override // defpackage.gt5
                        public final Object j(Object obj7) {
                            vn.C(vnVar, set, gt5Var3, gt5Var2, (UserData) obj7);
                            return woi.a;
                        }
                    }, gt5Var2);
                } else {
                    gt5Var2.j(ujcVar);
                }
                return woiVar;
            case 2:
                List list = (List) obj5;
                uj0 uj0Var = (uj0) obj4;
                vj0 vj0Var = (vj0) obj3;
                e4a e4aVar = (e4a) obj2;
                ph4 ph4Var6 = (ph4) obj;
                ph4Var6.getClass();
                long jI = ph4Var6.i();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (jI >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jI & 4294967295L));
                if (list != null) {
                    tdb tdbVar = uj0Var.c;
                    float fA = ((tk0) e4aVar.getValue()).a(fIntBitsToFloat, fIntBitsToFloat2);
                    tk0 tk0Var = (tk0) e4aVar.getValue();
                    float fA2 = (fIntBitsToFloat / 2.0f) - (tk0Var.a(fIntBitsToFloat, fIntBitsToFloat2) * tk0Var.b);
                    tk0 tk0Var2 = (tk0) e4aVar.getValue();
                    ok0.h(ph4Var6, list, tdbVar, fA, fA2, (fIntBitsToFloat2 / 2.0f) - (tk0Var2.a(fIntBitsToFloat, fIntBitsToFloat2) * tk0Var2.c), vj0Var);
                }
                return woiVar;
            case 3:
                mx6 mx6Var = (mx6) obj4;
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7Var.u0(((k0) mx6Var).size(), null, new nv1(mx6Var, (byte) 2), new cz2(802480018, true, new ov1((List) mx6Var, obj3, obj2, obj5, (byte) 2)));
                return woiVar;
            case 4:
                mx6 mx6Var2 = (mx6) obj4;
                mn7 mn7Var2 = (mn7) obj;
                mn7Var2.getClass();
                mn7Var2.u0(((k0) mx6Var2).size(), null, new nv1(mx6Var2, (byte) 1), new cz2(802480018, true, new ov1((List) mx6Var2, obj3, obj2, obj5, (byte) 1)));
                return woiVar;
            case 5:
                mx6 mx6Var3 = (mx6) obj4;
                mn7 mn7Var3 = (mn7) obj;
                mn7Var3.getClass();
                mn7Var3.u0(((k0) mx6Var3).size(), null, new nv1(mx6Var3, (byte) 0), new cz2(802480018, true, new ov1((List) mx6Var3, obj3, obj2, obj5, (byte) 0)));
                return woiVar;
            case 6:
                Integer num = (Integer) obj;
                int iIntValue2 = num.intValue();
                ((e4a) obj4).setValue(num);
                i53.A((hc3) obj5, null, null, new p12(obj3, obj2, iIntValue2, (ja3) null, (byte) 0), 3);
                return woiVar;
            case 7:
                eq7 eq7Var = (eq7) obj5;
                i4h i4hVar = (i4h) obj4;
                c4h c4hVar = (c4h) obj3;
                ww6 ww6Var = (ww6) obj2;
                if (eq7Var.c()) {
                    oj8 oj8Var = eq7Var.d;
                    ya3 ya3Var = eq7Var.v;
                    ya3 ya3Var2 = eq7Var.w;
                    o1d o1dVar = new o1d();
                    dng dngVar = new dng(oj8Var, ya3Var, o1dVar, b5);
                    jkb jkbVar = i4hVar.a;
                    jkbVar.g(c4hVar, ww6Var, dngVar, ya3Var2);
                    m4h m4hVar = new m4h(i4hVar, jkbVar);
                    i4hVar.b.set(m4hVar);
                    o1dVar.q = m4hVar;
                    eq7Var.e = m4hVar;
                }
                return new sw((byte) 1);
            case 8:
                ArrayList arrayList2 = (ArrayList) obj3;
                mn7 mn7Var4 = (mn7) obj;
                mn7Var4.getClass();
                mn7Var4.u0(arrayList2.size(), new g6(new as3((byte) 28), arrayList2, (byte) 21), new vw(arrayList2, (byte) 1), new cz2(802480018, true, new ov1((List) arrayList2, (gt5) obj2, obj5, obj4, (byte) 3)));
                return woiVar;
            case 9:
                do7 do7Var = (do7) obj5;
                ml7 ml7Var = (ml7) obj4;
                ea4 ea4Var = (ea4) obj3;
                lv1 lv1Var = (lv1) obj;
                lv1Var.getClass();
                if (lv1Var != ((u94) ((e4a) obj2).getValue()).C) {
                    pq6 pq6Var = do7.w;
                    do7Var.j(0, 0);
                    pq6 pq6Var2 = ml7.u;
                    ml7Var.j(0, 0);
                    ea4Var.p(new g84(lv1Var));
                }
                return woiVar;
            case 10:
                bw6 bw6Var = (bw6) obj5;
                gt5 gt5Var4 = (gt5) obj2;
                gt5 gt5Var5 = (gt5) obj4;
                euh euhVar = (euh) obj;
                euhVar.getClass();
                ((e4a) obj3).setValue(null);
                String str = euhVar.a;
                if (bw6Var == bw6.q) {
                    gt5Var4.j(str);
                } else {
                    gt5Var5.j(str);
                }
                return woiVar;
            case 11:
                xcd xcdVar = (xcd) obj;
                xcdVar.getClass();
                float fFloatValue2 = ((Number) ((d5g) obj5).getValue()).floatValue() - ((b4b) obj4).h();
                float fH = ((b4b) obj3).h() - ((b4b) obj2).h();
                if (fH < 0.0f) {
                    fH = 0.0f;
                }
                xcdVar.D(zsk.t(fFloatValue2, 0.0f, fH));
                return woiVar;
            case 12:
                mx6 mx6Var4 = (mx6) obj4;
                mn7 mn7Var5 = (mn7) obj;
                mn7Var5.getClass();
                mn7Var5.u0(((k0) mx6Var4).size(), null, new nv1(mx6Var4, (byte) 9), new cz2(802480018, true, new ov1((List) mx6Var4, obj3, obj2, obj5, (byte) 4)));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                mx6 mx6Var5 = (mx6) obj4;
                mn7 mn7Var6 = (mn7) obj;
                mn7Var6.getClass();
                mn7Var6.u0(((k0) mx6Var5).size(), null, new nv1(mx6Var5, (byte) 10), new cz2(802480018, true, new ov1((List) mx6Var5, obj3, obj2, obj5, (byte) 7)));
                return woiVar;
            case 14:
                mx6 mx6Var6 = (mx6) obj4;
                mn7 mn7Var7 = (mn7) obj;
                mn7Var7.getClass();
                mn7Var7.u0(((k0) mx6Var6).size(), null, new nv1(mx6Var6, (byte) 11), new cz2(802480018, true, new ov1((List) mx6Var6, obj3, obj2, obj5, (byte) 8)));
                return woiVar;
            case 15:
                mx6 mx6Var7 = (mx6) obj5;
                mn7 mn7Var8 = (mn7) obj;
                mn7Var8.getClass();
                mn7Var8.u0(((k0) mx6Var7).size(), new gl5(new fw4((byte) 22), mx6Var7, b6), new nv1(mx6Var7, (byte) 14), new cz2(802480018, true, new ov1((List) mx6Var7, (gt5) obj2, obj4, obj3, (byte) 10)));
                return woiVar;
            case 16:
                List list2 = (List) obj5;
                nk7 nk7Var = (nk7) obj;
                nk7Var.getClass();
                nk7Var.t0(list2.size(), new gl5(new fw4((byte) 25), list2, b5), null, new h6(list2, (byte) 17), new cz2(-1117249557, true, new ov1(list2, obj4, obj2, obj3, (byte) 11)));
                return woiVar;
            case 17:
                ru7 ru7Var = (ru7) obj4;
                t8g t8gVar = (t8g) obj3;
                ph4 ph4Var7 = (ph4) obj;
                ph4Var7.getClass();
                float fFloatValue3 = ((Number) ((et5) obj5).b()).floatValue();
                Integer num2 = (Integer) ((e4a) obj2).getValue();
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (ph4Var7.i() >> 32)) * fFloatValue3;
                float fL2 = yy1.L(0.0f, fIntBitsToFloat3, Float.intBitsToFloat((int) (ph4Var7.i() >> 32)), ph4Var7.getLayoutDirection());
                float f8 = fL2 + fIntBitsToFloat3;
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (ph4Var7.i() & 4294967295L));
                ai2 ai2VarE0 = ph4Var7.E0();
                long jO = ai2VarE0.O();
                ai2VarE0.H().j();
                try {
                    ((p26) ai2VarE0.t).h(fL2, 0.0f, f8, fIntBitsToFloat4, 1);
                    ew ewVar = ru7Var.c;
                    float f9 = ru7Var.h;
                    av7 av7Var = ru7Var.a;
                    ph4.z0(ph4Var7, ewVar, ru7Var.d, 0.0f, null, 0, 60);
                    ph4 ph4Var8 = ph4Var7;
                    ph4.d1(ph4Var8, ru7Var.b, t8gVar.f, 0.0f, new gdg(ph4Var8.y0(2.0f), 0.0f, 1, 1, null, 18), 52);
                    ai2VarE0.H().q();
                    ai2VarE0.j0(jO);
                    float fT2 = zsk.t((fFloatValue3 - 0.75f) / 0.25f, 0.0f, 1.0f);
                    if (fT2 > 0.0f) {
                        qu7 qu7Var = ru7Var.e;
                        List list3 = av7Var.a;
                        long j3 = t8gVar.j;
                        if (num2 == null || (rmaVar2 = (rma) ql2.N0(num2.intValue(), list3)) == null) {
                            f = f9;
                        } else {
                            long j4 = rmaVar2.a;
                            f = f9;
                            int i5 = (int) (j4 >> 32);
                            ph4.x(ph4Var8, t8gVar.c, ((long) Float.floatToRawIntBits(Float.intBitsToFloat(i5))) << 32, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i5))) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L), ph4Var8.y0(1.0f), 0, null, fT2, 432);
                            t8gVar = t8gVar;
                            fT2 = fT2;
                            ph4.X0(ph4Var8, t8gVar.n, ph4Var8.y0(6.5f), j4, fT2, null, 0, 112);
                            ph4.X0(ph4Var8, j3, ph4Var8.y0(4.5f), j4, fT2, null, 0, 112);
                        }
                        Integer num3 = qu7Var.f;
                        int i6 = qu7Var.c;
                        if (num3 != null && (rmaVar = (rma) ql2.N0(num3.intValue(), list3)) != null) {
                            long j5 = rmaVar.a;
                            ph4.X0(ph4Var8, t8gVar.n, ph4Var8.y0(4.5f), j5, fT2, null, 0, 112);
                            ph4.X0(ph4Var8, t8gVar.f, ph4Var8.y0(4.5f), j5, fT2, new gdg(ph4Var8.y0(2.0f), 0.0f, 0, 0, null, 30), 0, 96);
                        }
                        rma rmaVar3 = (rma) ql2.N0(i6, list3);
                        if (rmaVar3 != null) {
                            ph4Var2 = ph4Var8;
                            ph4.X0(ph4Var2, j3, ph4Var8.y0(4.5f), rmaVar3.a, fT2, null, 0, 112);
                        } else {
                            ph4Var2 = ph4Var8;
                        }
                        for (Map.Entry entry : av7Var.b.entrySet()) {
                            int iIntValue3 = ((Number) entry.getKey()).intValue();
                            b1d b1dVar = (b1d) entry.getValue();
                            long j6 = iIntValue3 == i6 ? ru7Var.i : ru7Var.j;
                            u4h u4hVar = (u4h) ru7Var.f.get(Integer.valueOf(iIntValue3));
                            if (u4hVar != null) {
                                nal.k(ph4Var2, u4hVar, j6, b1dVar.g(), fT2, null, 240);
                            }
                            ph4Var2 = ph4Var2;
                        }
                        ph4Var8 = ph4Var2;
                    } else {
                        f = f9;
                    }
                    ArrayList arrayList3 = ru7Var.g;
                    int size2 = arrayList3.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj7 = arrayList3.get(i7);
                        i7++;
                        nib nibVar = (nib) obj7;
                        nal.k(ph4Var8, nibVar.b, nibVar.d, (((long) Float.floatToRawIntBits(nibVar.c)) << 32) | (((long) Float.floatToRawIntBits(ph4Var8.y0(4.0f) + f)) & 4294967295L), 0.0f, null, 248);
                    }
                    return woiVar;
                } catch (Throwable th) {
                    lra.v(ai2VarE0, jO);
                    throw th;
                }
            case 18:
                d28 d28Var = (d28) obj4;
                e4a e4aVar2 = (e4a) obj2;
                pz7 pz7Var = (pz7) obj;
                pz7Var.getClass();
                ((l76) obj5).a(0);
                if (((d18) ((e4a) obj3).getValue()).J) {
                    d28Var.q(new az7(pz7Var));
                } else if (pz7Var.b == wh9.z) {
                    e4aVar2.setValue(new pgb(pz7Var.d, pz7Var.f, pz7Var.a, pz7Var.p));
                } else {
                    d28Var.q(new vy7(pz7Var));
                }
                return woiVar;
            case 19:
                MainActivity mainActivity = (MainActivity) obj5;
                e4a e4aVar3 = (e4a) obj4;
                cyf cyfVar = (cyf) obj3;
                String str2 = (String) obj2;
                Uri uri = (Uri) obj;
                int i8 = MainActivity.M0;
                if (uri != null) {
                    f41 f41Var = mainActivity.y0;
                    if (f41Var == null) {
                        e77.X("backupFolderPromptManager");
                        throw null;
                    }
                    if (xg7.I0(f41Var.a, uri)) {
                        n5g n5gVar = f41Var.h;
                        Boolean bool2 = Boolean.FALSE;
                        n5gVar.getClass();
                        n5gVar.n(null, bool2);
                        f41Var.g.b(po.a);
                        i53.A(f41Var.b, null, null, new cr(b4, objArr2 == true ? 1 : 0, f41Var, uri), 3);
                        e4aVar3.setValue(bool2);
                        i53.A(qt.B(mainActivity), null, null, new g93(cyfVar, str2, objArr == true ? 1 : 0, b5), 3);
                    } else {
                        e4aVar3.setValue(Boolean.TRUE);
                    }
                }
                return woiVar;
            case 20:
                pt9 pt9Var = (pt9) obj5;
                n1d n1dVar = (n1d) obj4;
                krd krdVar = (krd) obj3;
                mf mfVar = (mf) obj2;
                a30 a30Var = (a30) obj;
                long jC = pt9Var.f.c(a30Var.e.getValue());
                long j7 = n1dVar.q;
                z93 z93Var = pt9Var.f;
                long jF = z93Var.f(jC, j7);
                if (!z93Var.e(jF)) {
                    long jL = z93Var.l(jF);
                    nrd nrdVar = krdVar.a;
                    if (z93Var.e(z93Var.f(jF, z93Var.m(nrdVar.d(nrdVar.k, jL, 1))))) {
                        n1dVar.q = z93Var.i(n1dVar.q, jF);
                        if (((Boolean) mfVar.j(new mqd(n1dVar.q))).booleanValue()) {
                            a30Var.a();
                        }
                    } else {
                        a30Var.a();
                    }
                } else if (((Boolean) mfVar.j(new mqd(n1dVar.q))).booleanValue()) {
                    a30Var.a();
                }
                return woiVar;
            case 21:
                pt9 pt9Var2 = (pt9) obj5;
                o1d o1dVar2 = (o1d) obj4;
                n1d n1dVar2 = (n1d) obj3;
                j1d j1dVar = (j1d) obj2;
                mqd mqdVar = (mqd) obj;
                rp1 rp1Var = pt9Var2.i;
                z93 z93Var2 = pt9Var2.f;
                lt9 lt9VarI = pt9.i(rp1Var);
                if (lt9VarI != null) {
                    oj8 oj8Var2 = pt9Var2.e;
                    long j8 = lt9VarI.b;
                    long j9 = lt9VarI.a;
                    ((sxi) oj8Var2.t).a(Float.intBitsToFloat((int) (j9 >> 32)), j8);
                    ((sxi) oj8Var2.u).a(Float.intBitsToFloat((int) (j9 & 4294967295L)), j8);
                    lt9 lt9VarA = ((lt9) o1dVar2.q).a(lt9VarI);
                    o1dVar2.q = lt9VarA;
                    long jM4 = z93Var2.m(lt9VarA.a);
                    n1dVar2.q = jM4;
                    j1dVar.q = !z93Var2.e(z93Var2.f(jM4, mqdVar.a));
                    zBooleanValue = true;
                }
                return Boolean.valueOf(zBooleanValue);
            case 22:
                mx6 mx6Var8 = (mx6) obj5;
                mn7 mn7Var9 = (mn7) obj;
                mn7Var9.getClass();
                mn7Var9.u0(((k0) mx6Var8).b(), new gl5(new md9(b2), mx6Var8, (byte) 20), new h6(mx6Var8, (byte) 29), new cz2(802480018, true, new ov1((List) mx6Var8, (gt5) obj2, obj4, obj3, (byte) 12)));
                return woiVar;
            case 23:
                List list4 = (List) obj5;
                mn7 mn7Var10 = (mn7) obj;
                mn7Var10.getClass();
                mn7Var10.u0(list4.size(), new gl5(new c7a(b3), list4, b2), new w7a(list4, (byte) 2), new cz2(802480018, true, new xfa(list4, (gt5) obj2, (gt5) obj4, (gt5) obj3, (byte) 0)));
                return woiVar;
            case 24:
                return a(obj);
            case 25:
                String str3 = (String) obj5;
                sm9 sm9Var = (sm9) obj4;
                Integer num4 = (Integer) obj3;
                Integer num5 = (Integer) obj2;
                ym9 ym9Var = (ym9) obj;
                ym9Var.getClass();
                return ym9.b(ym9Var, null, str3 != null, null, num4, num5, sm9Var != null ? sm9Var.d : null, null, null, null, false, null, false, str3, 7332607);
            case 26:
                return awa.e(true, (Double) obj5, (k3b) obj4, (sm9) obj3, (sm9) obj2, (ym9) obj);
            case 27:
                mn7 mn7Var11 = (mn7) obj;
                mn7Var11.getClass();
                mx6 mx6Var9 = ((pxa) obj5).f0;
                mn7Var11.u0(((k0) mx6Var9).b(), new gl5(new wva((byte) 6), mx6Var9, (byte) 27), new w7a(mx6Var9, (byte) 5), new cz2(802480018, true, new xfa(mx6Var9, (gt5) obj2, (gt5) obj4, (gt5) obj3, (byte) 1)));
                return woiVar;
            case 28:
                mob mobVar = (mob) obj;
                mobVar.getClass();
                ((u54) ((aca) obj5).f).a((String) obj4, (Boolean) obj3);
                ((ftg) obj2).j(mobVar.a);
                return woiVar;
            default:
                aca acaVar = (aca) obj5;
                wag wagVar = (wag) obj4;
                kob kobVar = (kob) obj3;
                ut5 ut5Var = (ut5) obj2;
                mob mobVar2 = (mob) obj;
                mobVar2.getClass();
                LinkedHashMap linkedHashMap = mobVar2.b;
                if (linkedHashMap != null) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        if (wagVar.t.contains((String) entry2.getKey())) {
                            linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                    Collection collectionValues = linkedHashMap2.values();
                    if (collectionValues != null && (lobVar = (lob) ql2.L0(collectionValues)) != null && (bool = lobVar.a) != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                }
                ((vg1) acaVar.d).h(((k90) acaVar.b).k, wagVar, zBooleanValue, kobVar);
                if (ut5Var != null) {
                    ut5Var.p(wagVar, mobVar2.a);
                }
                return woiVar;
        }
    }

    public /* synthetic */ mf(mx6 mx6Var, Enum r2, gt5 gt5Var, et5 et5Var, byte b) {
        this.q = b;
        this.v = mx6Var;
        this.w = r2;
        this.t = gt5Var;
        this.u = et5Var;
    }

    public /* synthetic */ mf(byte b, gt5 gt5Var, Object obj, Object obj2, Object obj3) {
        this.q = b;
        this.u = obj;
        this.t = gt5Var;
        this.v = obj2;
        this.w = obj3;
    }

    public /* synthetic */ mf(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.t = obj4;
    }

    public /* synthetic */ mf(ArrayList arrayList, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3) {
        this.q = (byte) 8;
        this.w = arrayList;
        this.t = gt5Var;
        this.u = gt5Var2;
        this.v = gt5Var3;
    }

    public /* synthetic */ mf(List list, String str, gt5 gt5Var, e4a e4aVar) {
        this.q = (byte) 16;
        this.u = list;
        this.v = str;
        this.t = gt5Var;
        this.w = e4aVar;
    }
}
