package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n6f implements gt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ n6f(byte b) {
        this.q = b;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                o6f o6fVar = (o6f) obj;
                o6fVar.getClass();
                return o6fVar.c;
            case 1:
                o6f o6fVar2 = (o6f) obj;
                o6fVar2.getClass();
                return Integer.valueOf(o6fVar2.d());
            case 2:
                o6f o6fVar3 = (o6f) obj;
                o6fVar3.getClass();
                return Integer.valueOf(o6fVar3.c());
            case 3:
                shh shhVar = (shh) obj;
                shhVar.getClass();
                mhh mhhVar = (mhh) ql2.M0(shhVar.a());
                if (mhhVar != null) {
                    return Integer.valueOf(mhhVar.a());
                }
                return null;
            case 4:
                return fmf.a((String) obj);
            case 5:
                ma7 ma7Var = (ma7) obj;
                ma7Var.getClass();
                ma7Var.c = true;
                return woiVar;
            case 6:
                n0a n0aVar = (n0a) obj;
                n0aVar.getClass();
                return n0aVar.f;
            case 7:
                n0a n0aVar2 = (n0a) obj;
                n0aVar2.getClass();
                return n0aVar2.b;
            case 8:
                cze czeVar = (cze) obj;
                czeVar.getClass();
                return czeVar.y();
            case 9:
                cze czeVar2 = (cze) obj;
                czeVar2.getClass();
                return czeVar2.g();
            case 10:
                iji ijiVar = (iji) obj;
                ijiVar.getClass();
                int iIntValue = ((Number) ijiVar.q).intValue();
                int iIntValue2 = ((Number) ijiVar.t).intValue();
                Integer numH = ((o9f) ijiVar.u).h();
                if (numH == null) {
                    return null;
                }
                if (numH.intValue() <= 0) {
                    numH = null;
                }
                if (numH != null) {
                    return new k3b(new k3b(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)), Integer.valueOf(numH.intValue()));
                }
                return null;
            case 11:
                iji ijiVar2 = (iji) obj;
                ijiVar2.getClass();
                return Integer.valueOf(((Number) ijiVar2.q).intValue());
            case 12:
                iji ijiVar3 = (iji) obj;
                ijiVar3.getClass();
                return Boolean.valueOf(((Number) ijiVar3.q).intValue() > 0);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                iji ijiVar4 = (iji) obj;
                ijiVar4.getClass();
                return (Comparable) ijiVar4.q;
            case 14:
                iji ijiVar5 = (iji) obj;
                ijiVar5.getClass();
                return (Comparable) ijiVar5.t;
            case 15:
                kad kadVar = (kad) obj;
                kadVar.getClass();
                kadVar.e("ids_only", "extended", false);
                return woiVar;
            case 16:
                ((String) obj).getClass();
                return new mtf();
            case 17:
                vwf vwfVar = (vwf) obj;
                vwfVar.getClass();
                return vwfVar.a();
            case 18:
                String str = (String) obj;
                str.getClass();
                String upperCase = str.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                return upperCase;
            case 19:
                String str2 = (String) obj;
                str2.getClass();
                String upperCase2 = str2.toUpperCase(Locale.ROOT);
                upperCase2.getClass();
                return upperCase2;
            case 20:
                String str3 = (String) obj;
                str3.getClass();
                String upperCase3 = str3.toUpperCase(Locale.ROOT);
                upperCase3.getClass();
                return upperCase3;
            case 21:
                lxf lxfVar = (lxf) obj;
                lxfVar.getClass();
                boolean z = lxfVar.b;
                String str4 = lxfVar.a;
                return z ? bjb.p("−", str4) : str4;
            case 22:
                Object obj2 = (wa7) obj;
                obj2.getClass();
                if (obj2 instanceof ja7) {
                    return ql2.R0((Iterable) obj2, ",", null, null, new n6f((byte) 22), 30);
                }
                return obj2 instanceof zb7 ? ((zb7) obj2).d() : obj2.toString();
            case 23:
                String str5 = (String) obj;
                str5.getClass();
                if (str5.length() <= 0) {
                    return str5;
                }
                StringBuilder sb = new StringBuilder();
                String strValueOf = String.valueOf(str5.charAt(0));
                strValueOf.getClass();
                String upperCase4 = strValueOf.toUpperCase(Locale.ROOT);
                upperCase4.getClass();
                sb.append((Object) upperCase4);
                sb.append(str5.substring(1));
                return sb.toString();
            case 24:
                sui suiVar = (sui) obj;
                suiVar.getClass();
                return suiVar.d;
            case 25:
                z0g z0gVar = (z0g) obj;
                z0gVar.getClass();
                return z0g.a(z0gVar, true, false, null, false, null, 46);
            case 26:
                z0g z0gVar2 = (z0g) obj;
                z0gVar2.getClass();
                return z0g.a(z0gVar2, false, false, null, false, "Not supported for this backend", 44);
            case 27:
                z0g z0gVar3 = (z0g) obj;
                z0gVar3.getClass();
                return z0g.a(z0gVar3, false, false, null, false, null, 12);
            case 28:
                z0g z0gVar4 = (z0g) obj;
                z0gVar4.getClass();
                return z0g.a(z0gVar4, false, false, null, false, null, 53);
            default:
                z0g z0gVar5 = (z0g) obj;
                z0gVar5.getClass();
                return z0g.a(z0gVar5, false, true, null, false, null, 61);
        }
    }
}
