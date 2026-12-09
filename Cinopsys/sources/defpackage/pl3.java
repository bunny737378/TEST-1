package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class pl3 implements Parcelable {
    public static final Parcelable.Creator<pl3> CREATOR = new ekk(6);
    public final Date A;
    public final JSONObject B;
    public final cm3 C;
    public final boolean D;
    public final Set E;
    public final cvg F;
    public final cvg G;
    public final cvg H;
    public final cvg I;
    public final cvg J;
    public final JSONObject K;
    public final ds4 q;
    public final Map t;
    public final Map u;
    public final Date v;
    public final int w;
    public final Date x;
    public final String y;
    public final Uri z;

    public pl3(ds4 ds4Var, Map map, Map map2, Date date, int i, Date date2, String str, Uri uri, Date date3, JSONObject jSONObject, cm3 cm3Var, boolean z, Set set) {
        ds4Var.getClass();
        date.getClass();
        date2.getClass();
        str.getClass();
        jSONObject.getClass();
        cm3Var.getClass();
        this.q = ds4Var;
        this.t = map;
        this.u = map2;
        this.v = date;
        this.w = i;
        this.x = date2;
        this.y = str;
        this.z = uri;
        this.A = date3;
        this.B = jSONObject;
        this.C = cm3Var;
        this.D = z;
        this.E = set;
        final byte b = 0;
        this.F = new cvg(new et5(this) { // from class: nl3
            public final /* synthetic */ pl3 t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() throws JSONException {
                byte b2 = b;
                pl3 pl3Var = this.t;
                switch (b2) {
                    case 0:
                        Map map3 = pl3Var.t;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : map3.entrySet()) {
                            Date date4 = (Date) entry.getValue();
                            int i2 = pq3.b;
                            if (ae0.k(date4, pl3Var.v).a()) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        return linkedHashMap.keySet();
                    case 1:
                        List list = (List) pl3Var.I.getValue();
                        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((lfi) it.next()).a());
                        }
                        return cce.n0(ql2.D1(arrayList), pl3Var.t.keySet());
                    case 2:
                        List listN1 = ql2.n1(pl3Var.t.values(), new pk5((byte) 20));
                        if (listN1.isEmpty()) {
                            listN1 = null;
                        }
                        if (listN1 != null) {
                            return (Date) ql2.S0(listN1);
                        }
                        return null;
                    case 3:
                        ArrayList arrayList2 = new ArrayList();
                        JSONObject jSONObject2 = pl3Var.K.getJSONObject("non_subscriptions");
                        Iterator<String> itKeys = jSONObject2.keys();
                        itKeys.getClass();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            JSONArray jSONArray = jSONObject2.getJSONArray(next);
                            int length = jSONArray.length();
                            for (int i3 = 0; i3 < length; i3++) {
                                JSONObject jSONObject3 = jSONArray.getJSONObject(i3);
                                next.getClass();
                                jSONObject3.getClass();
                                arrayList2.add(new lfi(next, jSONObject3));
                            }
                        }
                        return ql2.n1(arrayList2, new pk5((byte) 21));
                    default:
                        JSONObject jSONObject4 = pl3Var.K;
                        jSONObject4.getClass();
                        Date date5 = pl3Var.v;
                        date5.getClass();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        JSONObject jSONObject5 = jSONObject4.getJSONObject("subscriptions");
                        try {
                            Iterator<String> itKeys2 = jSONObject5.keys();
                            itKeys2.getClass();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                JSONObject jSONObject6 = jSONObject5.getJSONObject(next2);
                                hb7 hb7Var = dc7.a;
                                String string = jSONObject6.toString();
                                string.getClass();
                                hb7Var.getClass();
                                cfg cfgVar = (cfg) hb7Var.b(cfg.Companion.serializer(), string);
                                next2.getClass();
                                linkedHashMap2.put(next2, new weg(next2, date5, cfgVar));
                            }
                        } catch (IllegalArgumentException e) {
                            Log.e("[Purchases] - ERROR", "Error deserializing subscription information. The input is not a SubscriptionInfo", e);
                        } catch (p9e e2) {
                            Log.e("[Purchases] - ERROR", "Error deserializing subscription information", e2);
                        }
                        return linkedHashMap2;
                }
            }
        });
        final byte b2 = 1;
        this.G = new cvg(new et5(this) { // from class: nl3
            public final /* synthetic */ pl3 t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() throws JSONException {
                byte b3 = b2;
                pl3 pl3Var = this.t;
                switch (b3) {
                    case 0:
                        Map map3 = pl3Var.t;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : map3.entrySet()) {
                            Date date4 = (Date) entry.getValue();
                            int i2 = pq3.b;
                            if (ae0.k(date4, pl3Var.v).a()) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        return linkedHashMap.keySet();
                    case 1:
                        List list = (List) pl3Var.I.getValue();
                        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((lfi) it.next()).a());
                        }
                        return cce.n0(ql2.D1(arrayList), pl3Var.t.keySet());
                    case 2:
                        List listN1 = ql2.n1(pl3Var.t.values(), new pk5((byte) 20));
                        if (listN1.isEmpty()) {
                            listN1 = null;
                        }
                        if (listN1 != null) {
                            return (Date) ql2.S0(listN1);
                        }
                        return null;
                    case 3:
                        ArrayList arrayList2 = new ArrayList();
                        JSONObject jSONObject2 = pl3Var.K.getJSONObject("non_subscriptions");
                        Iterator<String> itKeys = jSONObject2.keys();
                        itKeys.getClass();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            JSONArray jSONArray = jSONObject2.getJSONArray(next);
                            int length = jSONArray.length();
                            for (int i3 = 0; i3 < length; i3++) {
                                JSONObject jSONObject3 = jSONArray.getJSONObject(i3);
                                next.getClass();
                                jSONObject3.getClass();
                                arrayList2.add(new lfi(next, jSONObject3));
                            }
                        }
                        return ql2.n1(arrayList2, new pk5((byte) 21));
                    default:
                        JSONObject jSONObject4 = pl3Var.K;
                        jSONObject4.getClass();
                        Date date5 = pl3Var.v;
                        date5.getClass();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        JSONObject jSONObject5 = jSONObject4.getJSONObject("subscriptions");
                        try {
                            Iterator<String> itKeys2 = jSONObject5.keys();
                            itKeys2.getClass();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                JSONObject jSONObject6 = jSONObject5.getJSONObject(next2);
                                hb7 hb7Var = dc7.a;
                                String string = jSONObject6.toString();
                                string.getClass();
                                hb7Var.getClass();
                                cfg cfgVar = (cfg) hb7Var.b(cfg.Companion.serializer(), string);
                                next2.getClass();
                                linkedHashMap2.put(next2, new weg(next2, date5, cfgVar));
                            }
                        } catch (IllegalArgumentException e) {
                            Log.e("[Purchases] - ERROR", "Error deserializing subscription information. The input is not a SubscriptionInfo", e);
                        } catch (p9e e2) {
                            Log.e("[Purchases] - ERROR", "Error deserializing subscription information", e2);
                        }
                        return linkedHashMap2;
                }
            }
        });
        final byte b3 = 2;
        this.H = new cvg(new et5(this) { // from class: nl3
            public final /* synthetic */ pl3 t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() throws JSONException {
                byte b4 = b3;
                pl3 pl3Var = this.t;
                switch (b4) {
                    case 0:
                        Map map3 = pl3Var.t;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : map3.entrySet()) {
                            Date date4 = (Date) entry.getValue();
                            int i2 = pq3.b;
                            if (ae0.k(date4, pl3Var.v).a()) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        return linkedHashMap.keySet();
                    case 1:
                        List list = (List) pl3Var.I.getValue();
                        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((lfi) it.next()).a());
                        }
                        return cce.n0(ql2.D1(arrayList), pl3Var.t.keySet());
                    case 2:
                        List listN1 = ql2.n1(pl3Var.t.values(), new pk5((byte) 20));
                        if (listN1.isEmpty()) {
                            listN1 = null;
                        }
                        if (listN1 != null) {
                            return (Date) ql2.S0(listN1);
                        }
                        return null;
                    case 3:
                        ArrayList arrayList2 = new ArrayList();
                        JSONObject jSONObject2 = pl3Var.K.getJSONObject("non_subscriptions");
                        Iterator<String> itKeys = jSONObject2.keys();
                        itKeys.getClass();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            JSONArray jSONArray = jSONObject2.getJSONArray(next);
                            int length = jSONArray.length();
                            for (int i3 = 0; i3 < length; i3++) {
                                JSONObject jSONObject3 = jSONArray.getJSONObject(i3);
                                next.getClass();
                                jSONObject3.getClass();
                                arrayList2.add(new lfi(next, jSONObject3));
                            }
                        }
                        return ql2.n1(arrayList2, new pk5((byte) 21));
                    default:
                        JSONObject jSONObject4 = pl3Var.K;
                        jSONObject4.getClass();
                        Date date5 = pl3Var.v;
                        date5.getClass();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        JSONObject jSONObject5 = jSONObject4.getJSONObject("subscriptions");
                        try {
                            Iterator<String> itKeys2 = jSONObject5.keys();
                            itKeys2.getClass();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                JSONObject jSONObject6 = jSONObject5.getJSONObject(next2);
                                hb7 hb7Var = dc7.a;
                                String string = jSONObject6.toString();
                                string.getClass();
                                hb7Var.getClass();
                                cfg cfgVar = (cfg) hb7Var.b(cfg.Companion.serializer(), string);
                                next2.getClass();
                                linkedHashMap2.put(next2, new weg(next2, date5, cfgVar));
                            }
                        } catch (IllegalArgumentException e) {
                            Log.e("[Purchases] - ERROR", "Error deserializing subscription information. The input is not a SubscriptionInfo", e);
                        } catch (p9e e2) {
                            Log.e("[Purchases] - ERROR", "Error deserializing subscription information", e2);
                        }
                        return linkedHashMap2;
                }
            }
        });
        final byte b4 = 3;
        this.I = new cvg(new et5(this) { // from class: nl3
            public final /* synthetic */ pl3 t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() throws JSONException {
                byte b5 = b4;
                pl3 pl3Var = this.t;
                switch (b5) {
                    case 0:
                        Map map3 = pl3Var.t;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : map3.entrySet()) {
                            Date date4 = (Date) entry.getValue();
                            int i2 = pq3.b;
                            if (ae0.k(date4, pl3Var.v).a()) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        return linkedHashMap.keySet();
                    case 1:
                        List list = (List) pl3Var.I.getValue();
                        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((lfi) it.next()).a());
                        }
                        return cce.n0(ql2.D1(arrayList), pl3Var.t.keySet());
                    case 2:
                        List listN1 = ql2.n1(pl3Var.t.values(), new pk5((byte) 20));
                        if (listN1.isEmpty()) {
                            listN1 = null;
                        }
                        if (listN1 != null) {
                            return (Date) ql2.S0(listN1);
                        }
                        return null;
                    case 3:
                        ArrayList arrayList2 = new ArrayList();
                        JSONObject jSONObject2 = pl3Var.K.getJSONObject("non_subscriptions");
                        Iterator<String> itKeys = jSONObject2.keys();
                        itKeys.getClass();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            JSONArray jSONArray = jSONObject2.getJSONArray(next);
                            int length = jSONArray.length();
                            for (int i3 = 0; i3 < length; i3++) {
                                JSONObject jSONObject3 = jSONArray.getJSONObject(i3);
                                next.getClass();
                                jSONObject3.getClass();
                                arrayList2.add(new lfi(next, jSONObject3));
                            }
                        }
                        return ql2.n1(arrayList2, new pk5((byte) 21));
                    default:
                        JSONObject jSONObject4 = pl3Var.K;
                        jSONObject4.getClass();
                        Date date5 = pl3Var.v;
                        date5.getClass();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        JSONObject jSONObject5 = jSONObject4.getJSONObject("subscriptions");
                        try {
                            Iterator<String> itKeys2 = jSONObject5.keys();
                            itKeys2.getClass();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                JSONObject jSONObject6 = jSONObject5.getJSONObject(next2);
                                hb7 hb7Var = dc7.a;
                                String string = jSONObject6.toString();
                                string.getClass();
                                hb7Var.getClass();
                                cfg cfgVar = (cfg) hb7Var.b(cfg.Companion.serializer(), string);
                                next2.getClass();
                                linkedHashMap2.put(next2, new weg(next2, date5, cfgVar));
                            }
                        } catch (IllegalArgumentException e) {
                            Log.e("[Purchases] - ERROR", "Error deserializing subscription information. The input is not a SubscriptionInfo", e);
                        } catch (p9e e2) {
                            Log.e("[Purchases] - ERROR", "Error deserializing subscription information", e2);
                        }
                        return linkedHashMap2;
                }
            }
        });
        final byte b5 = 4;
        this.J = new cvg(new et5(this) { // from class: nl3
            public final /* synthetic */ pl3 t;

            {
                this.t = this;
            }

            @Override // defpackage.et5
            public final Object b() throws JSONException {
                byte b6 = b5;
                pl3 pl3Var = this.t;
                switch (b6) {
                    case 0:
                        Map map3 = pl3Var.t;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Map.Entry entry : map3.entrySet()) {
                            Date date4 = (Date) entry.getValue();
                            int i2 = pq3.b;
                            if (ae0.k(date4, pl3Var.v).a()) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        return linkedHashMap.keySet();
                    case 1:
                        List list = (List) pl3Var.I.getValue();
                        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((lfi) it.next()).a());
                        }
                        return cce.n0(ql2.D1(arrayList), pl3Var.t.keySet());
                    case 2:
                        List listN1 = ql2.n1(pl3Var.t.values(), new pk5((byte) 20));
                        if (listN1.isEmpty()) {
                            listN1 = null;
                        }
                        if (listN1 != null) {
                            return (Date) ql2.S0(listN1);
                        }
                        return null;
                    case 3:
                        ArrayList arrayList2 = new ArrayList();
                        JSONObject jSONObject2 = pl3Var.K.getJSONObject("non_subscriptions");
                        Iterator<String> itKeys = jSONObject2.keys();
                        itKeys.getClass();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            JSONArray jSONArray = jSONObject2.getJSONArray(next);
                            int length = jSONArray.length();
                            for (int i3 = 0; i3 < length; i3++) {
                                JSONObject jSONObject3 = jSONArray.getJSONObject(i3);
                                next.getClass();
                                jSONObject3.getClass();
                                arrayList2.add(new lfi(next, jSONObject3));
                            }
                        }
                        return ql2.n1(arrayList2, new pk5((byte) 21));
                    default:
                        JSONObject jSONObject4 = pl3Var.K;
                        jSONObject4.getClass();
                        Date date5 = pl3Var.v;
                        date5.getClass();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        JSONObject jSONObject5 = jSONObject4.getJSONObject("subscriptions");
                        try {
                            Iterator<String> itKeys2 = jSONObject5.keys();
                            itKeys2.getClass();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                JSONObject jSONObject6 = jSONObject5.getJSONObject(next2);
                                hb7 hb7Var = dc7.a;
                                String string = jSONObject6.toString();
                                string.getClass();
                                hb7Var.getClass();
                                cfg cfgVar = (cfg) hb7Var.b(cfg.Companion.serializer(), string);
                                next2.getClass();
                                linkedHashMap2.put(next2, new weg(next2, date5, cfgVar));
                            }
                        } catch (IllegalArgumentException e) {
                            Log.e("[Purchases] - ERROR", "Error deserializing subscription information. The input is not a SubscriptionInfo", e);
                        } catch (p9e e2) {
                            Log.e("[Purchases] - ERROR", "Error deserializing subscription information", e2);
                        }
                        return linkedHashMap2;
                }
            }
        });
        this.K = jSONObject.getJSONObject("subscriber");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof pl3) && new nv2(this).equals(new nv2((pl3) obj));
    }

    public final int hashCode() {
        return new nv2(this).hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<CustomerInfo\n latestExpirationDate: ");
        sb.append((Date) this.H.getValue());
        sb.append("\nactiveSubscriptions:  ");
        Set<String> set = (Set) this.F.getValue();
        ArrayList arrayList = new ArrayList(rl2.t0(set, 10));
        for (String str : set) {
            str.getClass();
            Map mapSingletonMap = Collections.singletonMap("expiresDate", (Date) this.t.get(str));
            mapSingletonMap.getClass();
            arrayList.add(new k3b(str, mapSingletonMap));
        }
        sb.append(jk8.b0(arrayList));
        sb.append(",\nactiveEntitlements: ");
        ds4 ds4Var = this.q;
        LinkedHashMap linkedHashMap = ds4Var.u;
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList2.add(((Map.Entry) it.next()).toString());
        }
        sb.append(arrayList2);
        sb.append(",\nentitlements: ");
        Map map = ds4Var.q;
        ArrayList arrayList3 = new ArrayList(map.size());
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList3.add(((Map.Entry) it2.next()).toString());
        }
        sb.append(arrayList3);
        sb.append(",\nnonSubscriptionTransactions: ");
        sb.append((List) this.I.getValue());
        sb.append(",\nrequestDate: ");
        sb.append(this.v);
        sb.append("\n>");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        this.q.writeToParcel(parcel, i);
        Map map = this.t;
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            parcel.writeString((String) entry.getKey());
            parcel.writeSerializable((Serializable) entry.getValue());
        }
        Map map2 = this.u;
        parcel.writeInt(map2.size());
        for (Map.Entry entry2 : map2.entrySet()) {
            parcel.writeString((String) entry2.getKey());
            parcel.writeSerializable((Serializable) entry2.getValue());
        }
        parcel.writeSerializable(this.v);
        parcel.writeInt(this.w);
        parcel.writeSerializable(this.x);
        parcel.writeString(this.y);
        parcel.writeParcelable(this.z, i);
        parcel.writeSerializable(this.A);
        gq4.n0(this.B, parcel);
        parcel.writeString(this.C.name());
        parcel.writeInt(this.D ? 1 : 0);
        Set set = this.E;
        parcel.writeInt(set.size());
        Iterator it = set.iterator();
        while (it.hasNext()) {
            parcel.writeString((String) it.next());
        }
    }
}
