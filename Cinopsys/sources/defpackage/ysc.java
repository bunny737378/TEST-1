package defpackage;

import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ysc implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ ysc(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                n00 n00Var = (n00) obj;
                n00Var.getClass();
                boolean z = ((Number) n00Var.d()).doubleValue() > ((Number) n00Var.b()).doubleValue();
                return n00Var.a(rn3.e0(qr4.n(ayc.e0(0.0f, 400.0f, new r47(4294967297L), 1), new q21((byte) 7, z)).a(qr4.f(ayc.o0(150, 0, null, 6), 0.0f, 2)), qr4.q(ayc.e0(0.0f, 400.0f, new r47(4294967297L), 1), new q21((byte) 8, z)).a(qr4.g(ayc.o0(150, 0, null, 6), 0.0f, 2))), rn3.l(2));
            case 1:
                return ((xtc) obj).q;
            case 2:
                return ((xtc) obj).q;
            case 3:
                ((l8e) obj).getClass();
                return woiVar;
            case 4:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 5:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 6:
                ((fl7) obj).getClass();
                return new x56(v76.e(fl7.b));
            case 7:
                wtc wtcVar = (wtc) obj;
                wtcVar.getClass();
                return wtcVar.a;
            case 8:
                ((n00) obj).getClass();
                return rn3.e0(qr4.f(ayc.o0(300, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(200, 0, null, 6), 0.0f, 2));
            case 9:
                wtc wtcVar2 = (wtc) obj;
                wtcVar2.getClass();
                return wtcVar2.a;
            case 10:
                return woiVar;
            case 11:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return (Comparable) ((k3b) entry.getKey()).q;
            case 12:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                return (Comparable) ((k3b) entry2.getKey()).t;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                nfh nfhVar = (nfh) obj;
                nfhVar.getClass();
                return nfhVar.a;
            case 14:
                k3b k3bVar = (k3b) obj;
                k3bVar.getClass();
                return (Comparable) k3bVar.t;
            case 15:
                k3b k3bVar2 = (k3b) obj;
                k3bVar2.getClass();
                return (Comparable) k3bVar2.q;
            case 16:
                String str = (String) obj;
                str.getClass();
                try {
                    String displayCountry = new Locale.Builder().setRegion(str).build().getDisplayCountry();
                    displayCountry.getClass();
                    return displayCountry;
                } catch (Exception unused) {
                    return str;
                }
            case 17:
                od3 od3Var = (od3) obj;
                od3Var.getClass();
                return od3Var.a;
            case 18:
                Map.Entry entry3 = (Map.Entry) obj;
                entry3.getClass();
                return ((String) entry3.getKey()) + " -> items=" + ((j33) entry3.getValue()).q.keySet();
            case 19:
                return ((k24) obj).q;
            case 20:
                return ((k24) obj).q;
            case 21:
                return ((cyb) obj).q;
            case 22:
                fhk fhkVar = (fhk) obj;
                fhkVar.getClass();
                p6b p6bVar = dbd.x;
                return Boolean.valueOf(jn4.Q(fhkVar.a));
            case 23:
                String str2 = (String) obj;
                str2.getClass();
                return Boolean.valueOf(dbb.y(str2) == null);
            case 24:
                String str3 = (String) obj;
                str3.getClass();
                return dbb.y(str3);
            case 25:
                fed fedVar = (fed) obj;
                fedVar.getClass();
                return fedVar.a + ":" + fedVar.f + ":" + fedVar.g;
            case 26:
                ((u4h) obj).getClass();
                return woiVar;
            case 27:
                Map.Entry entry4 = (Map.Entry) obj;
                entry4.getClass();
                String str4 = (String) entry4.getKey();
                Object value = entry4.getValue();
                String strF1 = xcg.f1(str4, "inline:");
                if (strF1 == str4) {
                    strF1 = null;
                }
                if (strF1 == null) {
                    return null;
                }
                value.getClass();
                return new k3b(strF1, (n17) value);
            case 28:
                ((jjd) obj).getClass();
                return woiVar;
            default:
                k3b k3bVar3 = (k3b) obj;
                k3bVar3.getClass();
                return (Comparable) k3bVar3.q;
        }
    }
}
