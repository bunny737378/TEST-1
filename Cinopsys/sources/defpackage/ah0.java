package defpackage;

import java.net.URL;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ah0 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public ah0(bea beaVar, e4a e4aVar, e4a e4aVar2) {
        this.q = (byte) 15;
        this.t = beaVar;
        this.v = e4aVar;
        this.u = e4aVar2;
    }

    @Override // defpackage.et5
    public final Object b() {
        String str;
        String str2;
        String strA;
        String str3;
        String strA2;
        byte b = this.q;
        mp4 mp4Var = mp4.q;
        String strConcat = null;
        woi woiVar = woi.a;
        Object obj = this.v;
        Object obj2 = this.u;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                o7g.f((tme) obj2, (e4a) obj, ((hf0) obj3).b);
                return woiVar;
            case 1:
                StringBuilder sb = new StringBuilder(ql2.R0(((qe8) obj3).a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{((k9d) obj2).a.t.get(0), ((p46) obj).a()}, 2, "Moving from old SKU %s to sku %s", sb);
            case 2:
                StringBuilder sb2 = new StringBuilder(ql2.R0(((qe8) obj3).a(), "", null, null, null, 62));
                sb2.append(' ');
                String str4 = String.format("BillingWrapper purchases failed to update: %s", Arrays.copyOf(new Object[]{ick.E0((ih1) obj2)}, 1));
                List list = (List) obj;
                List list2 = !list.isEmpty() ? list : null;
                sb2.append(str4.concat(list2 != null ? " Purchases:".concat(ql2.R0(list2, ", ", null, null, tw.y, 30)) : " No purchases received"));
                return sb2.toString();
            case 3:
                ((gt5) obj3).j((tv1) obj2);
                ((et5) obj).b();
                return woiVar;
            case 4:
                ((gt5) obj3).j((ew1) obj2);
                ((et5) obj).b();
                return woiVar;
            case 5:
                ((gt5) obj3).j((bx1) obj2);
                ((et5) obj).b();
                return woiVar;
            case 6:
                ((gt5) obj3).j((e84) obj2);
                ((et5) obj).b();
                return woiVar;
            case 7:
                ((gt5) obj3).j((la4) obj2);
                ((et5) obj).b();
                return woiVar;
            case 8:
                ((gt5) obj3).j((ma4) obj2);
                ((et5) obj).b();
                return woiVar;
            case 9:
                ((gt5) obj3).j((na4) obj2);
                ((et5) obj).b();
                return woiVar;
            case 10:
                ((gt5) obj3).j((zb4) obj2);
                ((et5) obj).b();
                return woiVar;
            case 11:
                ((gt5) obj3).j((jqf) obj2);
                ((et5) obj).b();
                return woiVar;
            case 12:
                StringBuilder sb3 = new StringBuilder(ql2.R0(((qe8) obj3).a(), "", null, null, null, 62));
                sb3.append(' ');
                return tb2.r(new Object[]{((t) obj2).f((3 & 1) == 0), (URL) obj}, 2, "Retrying request %s using fallback URL %s", sb3);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                StringBuilder sb4 = new StringBuilder(ql2.R0(((qe8) obj3).a(), "", null, null, null, 62));
                sb4.append(' ');
                return tb2.r(new Object[]{(String) ((t) obj2).t, ((i) obj).b}, 2, "Retrying request %s using next API source host %s", sb4);
            case 14:
                ((ut5) obj3).p((String) obj2, ((ce9) obj).d);
                return woiVar;
            case 15:
                bea beaVar = (bea) obj3;
                wh9 wh9Var = beaVar.b;
                String str5 = beaVar.c;
                if (wh9Var == wh9.t) {
                    ((ut5) ((e4a) obj).getValue()).p(str5, null);
                } else {
                    ((ut5) ((e4a) obj2).getValue()).p(str5, null);
                }
                return woiVar;
            case 16:
                StringBuilder sb5 = new StringBuilder(ql2.R0(((qe8) obj3).a(), "", null, null, null, 62));
                sb5.append(' ');
                return tb2.r(new Object[]{((wag) obj2).u, (String) obj}, 2, "Purchase of type %s with hash %s", sb5);
            case 17:
                orc orcVar = (orc) obj2;
                rh9.a((a6a) obj3, orcVar.c, wh9.t, orcVar.d, false, orcVar.e, orcVar.f, orcVar.g, null, orcVar.h, null, null, null, null, null, null, orcVar.i, null, null, true, 229000);
                ((ut5) obj).p(orcVar.c, null);
                return woiVar;
            case 18:
                StringBuilder sb6 = new StringBuilder(ql2.R0(((qe8) obj3).a(), "", null, null, null, 62));
                sb6.append(' ');
                StringBuilder sb7 = new StringBuilder(" ");
                sb7.append((blc) obj2);
                sb7.append(' ');
                hqb hqbVar = (hqb) obj;
                if (hqbVar != null && (str = hqbVar.q) != null) {
                    strConcat = " - offering: ".concat(str);
                }
                sb7.append(strConcat);
                return tb2.r(new Object[]{sb7.toString()}, 1, "Purchase started - product: %s", sb6);
            case 19:
                ae9 ae9Var = (ae9) obj3;
                boolean z = ae9Var.m;
                String str6 = ae9Var.c;
                List list3 = ae9Var.q;
                String str7 = ae9Var.a;
                if (z) {
                    ((gt5) obj2).j(new hai(ae9Var.b, ae9Var.f, new yyh(ul8.c0(str7), 114, ae9Var.i, null, ae9Var.j), ae9Var.l, ae9Var.g, ae9Var.h, !list3.isEmpty() ? list3 : null, str6 != null ? new bzh(125, null, bn1.N(xcg.f1(str6, "https://")), null) : null, ae9Var.p, ae9Var.k, 254671816));
                } else {
                    ((gt5) obj).j(new l1i(ae9Var.b, ae9Var.f, new yyh(ul8.c0(str7), 114, ae9Var.i, null, ae9Var.j), ae9Var.l, ae9Var.g, ae9Var.h, !list3.isEmpty() ? list3 : null, str6 != null ? new bzh(125, null, bn1.N(xcg.f1(str6, "https://")), null) : null, ae9Var.p, 128842696));
                }
                return woiVar;
            case 20:
                StringBuilder sb8 = new StringBuilder(ql2.R0(((qe8) obj3).a(), "", null, null, null, 62));
                sb8.append(' ');
                StringBuilder sb9 = new StringBuilder("Unknown preference type for key ");
                sb9.append((String) obj2);
                sb9.append(": ");
                sb9.append(obj != null ? obj.getClass().getSimpleName() : null);
                sb8.append(sb9.toString());
                return sb8.toString();
            case 21:
                a6a a6aVar = (a6a) obj3;
                l1i l1iVar = ((twf) obj2).a;
                String strValueOf = String.valueOf(l1iVar.c.a);
                wh9 wh9Var2 = wh9.t;
                String str8 = l1iVar.a;
                Integer num = l1iVar.b;
                bzh bzhVar = l1iVar.u;
                if (bzhVar != null) {
                    String strB = bzhVar.b();
                    strA = bzhVar.a();
                    str2 = strB;
                } else {
                    str2 = null;
                    strA = null;
                }
                String str9 = l1iVar.e;
                Double d = l1iVar.k;
                Integer num2 = l1iVar.f;
                String str10 = l1iVar.z;
                String str11 = l1iVar.w;
                List list4 = l1iVar.r;
                List list5 = list4 == null ? mp4Var : list4;
                yyh yyhVar = l1iVar.c;
                rh9.a(a6aVar, strValueOf, wh9Var2, str8, false, num, str2, strA, str9, d, num2, str10, str11, list5, null, null, yyhVar.d, yyhVar.c, yyhVar.e, false, 286728);
                ((gt5) obj).j(String.valueOf(l1iVar.c.a));
                return woiVar;
            case 22:
                a6a a6aVar2 = (a6a) obj3;
                hai haiVar = ((uwf) obj2).a;
                String strValueOf2 = String.valueOf(haiVar.c.a);
                wh9 wh9Var3 = wh9.u;
                String str12 = haiVar.a;
                Integer num3 = haiVar.b;
                bzh bzhVar2 = haiVar.u;
                if (bzhVar2 != null) {
                    String strB2 = bzhVar2.b();
                    strA2 = bzhVar2.a();
                    str3 = strB2;
                } else {
                    str3 = null;
                    strA2 = null;
                }
                String str13 = haiVar.e;
                Double d2 = haiVar.k;
                Integer num4 = haiVar.f;
                String str14 = haiVar.y;
                List list6 = haiVar.r;
                List list7 = list6 == null ? mp4Var : list6;
                String str15 = haiVar.A;
                Integer num5 = haiVar.x;
                yyh yyhVar2 = haiVar.c;
                rh9.a(a6aVar2, strValueOf2, wh9Var3, str12, false, num3, str3, strA2, str13, d2, num4, str14, null, list7, str15, num5, yyhVar2.d, yyhVar2.c, yyhVar2.e, false, 264200);
                ((gt5) obj).j(String.valueOf(haiVar.c.a));
                return woiVar;
            case 23:
                StringBuilder sb10 = new StringBuilder(ql2.R0(((qe8) obj3).a(), "", null, null, null, 62));
                sb10.append(' ');
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj2;
                sb10.append(String.format("Found %d unsynced attributes for App User ID: %s", Arrays.copyOf(new Object[]{Integer.valueOf(linkedHashMap.size()), (String) obj}, 2)).concat(!linkedHashMap.isEmpty() ? ql2.R0(linkedHashMap.values(), "\n", null, null, null, 62) : ""));
                return sb10.toString();
            case 24:
                return ql2.R0(((qe8) obj3).a(), "", null, null, null, 62) + ' ' + String.format("Marking the following attributes as synced for App User ID: %s", Arrays.copyOf(new Object[]{(String) obj2}, 1)).concat(ql2.R0(((Map) obj).values(), "\n", null, null, null, 62));
            case 25:
                StringBuilder sb11 = new StringBuilder(ql2.R0(((qe8) obj3).a(), "", null, null, null, 62));
                sb11.append(' ');
                return tb2.r(new Object[]{(String) obj2, (ujc) obj}, 2, "Error when syncing subscriber attributes. App User ID: %s, Error: %s", sb11);
            default:
                adh adhVar = (adh) obj3;
                g85 g85Var = ((e85) obj2).a;
                adhVar.getClass();
                g85Var.getClass();
                adhVar.b.b(new vo(g85Var.name()));
                ((et5) obj).b();
                return woiVar;
        }
    }

    public /* synthetic */ ah0(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }
}
