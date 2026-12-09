package defpackage;

import java.text.Collator;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class s7 implements Comparator {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ s7(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0171  */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String lowerCase;
        int i;
        byte b = this.q;
        Object lowerCase2 = null;
        i = 1;
        int i2 = 1;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                s6 s6Var = (s6) obj2;
                o1d o1dVar = (o1d) obj3;
                s6 s6Var2 = (s6) obj;
                return Integer.valueOf(x71.a(s6Var, dbg.o0(s6Var, ((Number) jk8.R(s6Var, (Map) o1dVar.q)).intValue())).ordinal()).compareTo(Integer.valueOf(x71.a(s6Var2, dbg.o0(s6Var2, ((Number) jk8.R(s6Var2, (Map) o1dVar.q)).intValue())).ordinal()));
            case 1:
                int iCompare = ((s7) obj3).compare(obj, obj2);
                return iCompare == 0 ? Integer.valueOf(((s6) obj).u).compareTo(Integer.valueOf(((s6) obj2).u)) : iCompare;
            case 2:
                ArrayList arrayList = (ArrayList) obj3;
                return Integer.valueOf(arrayList.indexOf(((qb1) obj).a)).compareTo(Integer.valueOf(arrayList.indexOf(((qb1) obj2).a)));
            case 3:
                int iCompare2 = ((s7) obj3).compare(obj, obj2);
                return iCompare2 == 0 ? ((wu3) obj).a.compareTo(((wu3) obj2).a) : iCompare2;
            case 4:
                int iCompare3 = ((pk5) obj3).compare(obj, obj2);
                return iCompare3 == 0 ? Integer.valueOf(((wu3) obj2).c()).compareTo(Integer.valueOf(((wu3) obj).c())) : iCompare3;
            case 5:
                int iCompare4 = ((pk5) obj3).compare(obj, obj2);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                String str = ((fed) obj).b;
                if (str == null) {
                    str = "";
                }
                String str2 = ((fed) obj2).b;
                return str.compareTo(str2 != null ? str2 : "");
            case 6:
                z9h z9hVar = (z9h) obj3;
                return Integer.valueOf(Math.abs(((z9h) obj).ordinal() - z9hVar.ordinal())).compareTo(Integer.valueOf(Math.abs(((z9h) obj2).ordinal() - z9hVar.ordinal())));
            case 7:
                Map map = (Map) obj3;
                return v76.z((Integer) jk8.R(((oa4) obj).b, map), (Integer) jk8.R(((oa4) obj2).b, map));
            case 8:
                int iCompare5 = ((pk5) obj3).compare(obj, obj2);
                return iCompare5 == 0 ? ((ni4) obj2).b.compareTo(((ni4) obj).b) : iCompare5;
            case 9:
                tof tofVar = (tof) obj3;
                return ((Comparable) tofVar.j(obj)).compareTo((Comparable) tofVar.j(obj2));
            case 10:
                int iCompare6 = ((n75) obj3).compare(obj, obj2);
                return iCompare6 == 0 ? v76.z(((w35) obj2).k, ((w35) obj).k) : iCompare6;
            case 11:
                int iCompare7 = ((s7) obj3).compare(obj, obj2);
                return iCompare7 == 0 ? v76.z(((ly1) obj).a.a, ((ly1) obj2).a.a) : iCompare7;
            case 12:
                int iCompare8 = ((n75) obj3).compare(obj, obj2);
                return iCompare8 == 0 ? ((ly1) obj2).b.compareTo(((ly1) obj).b) : iCompare8;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                int iCompare9 = ((n75) obj3).compare(obj, obj2);
                return iCompare9 == 0 ? v76.z(((eg) obj2).a, ((eg) obj).a) : iCompare9;
            case 14:
                Integer num = 0;
                int iCompare10 = ((n75) obj3).compare(obj, obj2);
                if (iCompare10 != 0) {
                    return iCompare10;
                }
                Integer num2 = ((ai9) obj2).e;
                if (num2 == null) {
                    num2 = num;
                }
                Integer num3 = ((ai9) obj).e;
                return num2.compareTo(num3 != null ? num3 : 0);
            case 15:
                Set set = (Set) obj3;
                return Boolean.valueOf(ql2.E0(set, ((nu8) obj2).a)).compareTo(Boolean.valueOf(ql2.E0(set, ((nu8) obj).a)));
            case 16:
                Integer num4 = 0;
                int iCompare11 = ((s7) obj3).compare(obj, obj2);
                if (iCompare11 != 0) {
                    return iCompare11;
                }
                Integer num5 = ((nu8) obj2).f;
                if (num5 == null) {
                    num5 = num4;
                }
                Integer num6 = ((nu8) obj).f;
                return num5.compareTo(num6 != null ? num6 : 0);
            case 17:
                int iCompare12 = ((c49) obj3).compare(obj, obj2);
                return iCompare12 == 0 ? Boolean.valueOf(((ai9) obj2).g).compareTo(Boolean.valueOf(((ai9) obj).g)) : iCompare12;
            case 18:
                k3a k3aVar = (k3a) obj3;
                return Float.valueOf(k3aVar.c(((Map.Entry) obj2).getKey())).compareTo(Float.valueOf(k3aVar.c(((Map.Entry) obj).getKey())));
            case 19:
                int iCompare13 = ((c49) obj3).compare(obj, obj2);
                return iCompare13 == 0 ? v76.z((Comparable) ((Map.Entry) obj).getKey(), (Comparable) ((Map.Entry) obj2).getKey()) : iCompare13;
            case 20:
                jt jtVar = (jt) obj3;
                String str3 = (String) ((k3b) obj2).t;
                if (str3 != null) {
                    gu3 gu3Var = gu3.a;
                    if (gu3.s(str3)) {
                        str3 = null;
                    }
                } else {
                    str3 = null;
                }
                String str4 = (String) ((k3b) obj).t;
                if (str4 != null) {
                    gu3 gu3Var2 = gu3.a;
                    if (!gu3.s(str4)) {
                        lowerCase2 = str4;
                    }
                }
                return jtVar.compare(str3, lowerCase2);
            case 21:
                wv0 wv0Var = (wv0) obj3;
                return Boolean.valueOf(((hw0) obj2).a == wv0Var).compareTo(Boolean.valueOf(((hw0) obj).a == wv0Var));
            case 22:
                int iCompare14 = ((s7) obj3).compare(obj, obj2);
                return iCompare14 == 0 ? Integer.valueOf(((hw0) obj).a.ordinal()).compareTo(Integer.valueOf(((hw0) obj2).a.ordinal())) : iCompare14;
            case 23:
                int iCompare15 = ((mcc) obj3).compare(obj, obj2);
                return iCompare15 == 0 ? Integer.valueOf(((jwf) obj2).d).compareTo(Integer.valueOf(((jwf) obj).d)) : iCompare15;
            case 24:
                nfh nfhVar = (nfh) obj;
                nfh nfhVar2 = (nfh) obj2;
                return ((Collator) obj3).compare(dbb.U(nfhVar.a, nfhVar.b), dbb.U(nfhVar2.a, nfhVar2.b));
            case 25:
                ysc yscVar = (ysc) obj3;
                return ((String) yscVar.j(((tfh) obj).a)).compareTo((String) yscVar.j(((tfh) obj2).a));
            case 26:
                int iCompare16 = ((Comparator) obj3).compare(obj, obj2);
                if (iCompare16 != 0) {
                    return iCompare16;
                }
                ci7 ci7Var = ((d8e) obj).c;
                ci7 ci7Var2 = ((d8e) obj2).c;
                return ci7Var.y() == ci7Var2.y() ? e77.s(ci7Var.w(), ci7Var2.w()) : Float.compare(ci7Var.y(), ci7Var2.y());
            case 27:
                int iCompare17 = ((s7) obj3).compare(obj, obj2);
                return iCompare17 == 0 ? Integer.valueOf(((d8e) obj).f).compareTo(Integer.valueOf(((d8e) obj2).f)) : iCompare17;
            case 28:
                String str5 = (String) obj3;
                String str6 = ((hf0) obj).c;
                if (str6 != null) {
                    lowerCase = str6.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                } else {
                    lowerCase = null;
                }
                if (e77.i(lowerCase, str5)) {
                    i = 0;
                } else {
                    i = (lowerCase == null || lowerCase.equals("xx")) ? 1 : 2;
                }
                Integer numValueOf = Integer.valueOf(i);
                String str7 = ((hf0) obj2).c;
                if (str7 != null) {
                    lowerCase2 = str7.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                }
                if (e77.i(lowerCase2, str5)) {
                    i2 = 0;
                } else if (lowerCase2 != null && !lowerCase2.equals("xx")) {
                    i2 = 2;
                }
                return numValueOf.compareTo(Integer.valueOf(i2));
            default:
                int iCompare18 = ((fvc) obj3).compare(obj, obj2);
                return iCompare18 == 0 ? v76.z(((rti) obj2).k, ((rti) obj).k) : iCompare18;
        }
    }
}
