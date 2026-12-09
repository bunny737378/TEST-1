package defpackage;

import java.util.Comparator;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class mcc implements Comparator {
    public final /* synthetic */ byte q;

    public /* synthetic */ mcc(byte b) {
        this.q = b;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x015a  */
    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str;
        String str2 = "";
        switch (this.q) {
            case 0:
                String str3 = ((i38) obj2).d;
                Locale locale = Locale.ROOT;
                String lowerCase = str3.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((i38) obj).d.toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 1:
                String str4 = ((i38) obj2).j;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = ((i38) obj).j;
                return str4.compareTo(str5 != null ? str5 : "");
            case 2:
                String str6 = ((i38) obj2).i;
                if (str6 == null) {
                    str6 = "";
                }
                String str7 = ((i38) obj).i;
                return str6.compareTo(str7 != null ? str7 : "");
            case 3:
                return Integer.valueOf(((i38) obj2).f).compareTo(Integer.valueOf(((i38) obj).f));
            case 4:
                return v76.z(((i38) obj2).n, ((i38) obj).n);
            case 5:
                return Boolean.valueOf(((jwf) obj).c == null).compareTo(Boolean.valueOf(((jwf) obj2).c == null));
            case 6:
                String str8 = ((jwf) obj).e;
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = str8.toLowerCase(locale2);
                lowerCase3.getClass();
                String lowerCase4 = ((jwf) obj2).e.toLowerCase(locale2);
                lowerCase4.getClass();
                return lowerCase3.compareTo(lowerCase4);
            case 7:
                return v76.z(((jwf) obj).j, ((jwf) obj2).j);
            case 8:
                String str9 = ((jwf) obj2).e;
                Locale locale3 = Locale.ROOT;
                String lowerCase5 = str9.toLowerCase(locale3);
                lowerCase5.getClass();
                String lowerCase6 = ((jwf) obj).e.toLowerCase(locale3);
                lowerCase6.getClass();
                return lowerCase5.compareTo(lowerCase6);
            case 9:
                return v76.z(((jwf) obj2).j, ((jwf) obj).j);
            case 10:
                return v76.z(((pk4) obj2).p, ((pk4) obj).p);
            case 11:
                return v76.z(((pk4) obj2).p, ((pk4) obj).p);
            case 12:
                Double dValueOf = Double.valueOf(0.0d);
                Double d = ((m0f) obj2).n;
                if (d == null) {
                    d = dValueOf;
                }
                Double d2 = ((m0f) obj).n;
                if (d2 != null) {
                    dValueOf = d2;
                }
                return d.compareTo(dValueOf);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                Integer num = 0;
                Integer num2 = ((m0f) obj2).o;
                if (num2 == null) {
                    num2 = num;
                }
                Integer num3 = ((m0f) obj).o;
                return num2.compareTo(num3 != null ? num3 : 0);
            case 14:
                m0f m0fVar = (m0f) obj2;
                String str10 = m0fVar.m;
                if (str10 == null && (str10 = m0fVar.j) == null) {
                    str10 = "";
                }
                m0f m0fVar2 = (m0f) obj;
                String str11 = m0fVar2.m;
                if (str11 != null) {
                    str2 = str11;
                } else {
                    String str12 = m0fVar2.j;
                    if (str12 != null) {
                        str2 = str12;
                    }
                }
                return str10.compareTo(str2);
            case 15:
                String str13 = ((m0f) obj2).k;
                if (str13 != null) {
                    gu3 gu3Var = gu3.a;
                    if (gu3.s(str13)) {
                        str13 = null;
                    }
                    if (str13 == null) {
                        str13 = "";
                    }
                } else {
                    str13 = "";
                }
                String str14 = ((m0f) obj).k;
                if (str14 != null) {
                    gu3 gu3Var2 = gu3.a;
                    str = gu3.s(str14) ? null : str14;
                    if (str != null) {
                        str2 = str;
                    }
                }
                return str13.compareTo(str2);
            case 16:
                String str15 = ((m0f) obj2).l;
                if (str15 == null) {
                    str15 = "";
                }
                String str16 = ((m0f) obj).l;
                return str15.compareTo(str16 != null ? str16 : "");
            case 17:
                Integer num4 = 0;
                Integer num5 = ((m0f) obj2).p;
                if (num5 == null) {
                    num5 = num4;
                }
                Integer num6 = ((m0f) obj).p;
                return num5.compareTo(num6 != null ? num6 : 0);
            case 18:
                Integer num7 = 0;
                Integer num8 = ((m0f) obj2).t;
                if (num8 == null) {
                    num8 = num7;
                }
                Integer num9 = ((m0f) obj).t;
                return num8.compareTo(num9 != null ? num9 : 0);
            case 19:
                return Integer.valueOf(((m0f) obj2).q).compareTo(Integer.valueOf(((m0f) obj).q));
            case 20:
                Double dValueOf2 = Double.valueOf(0.0d);
                Double d3 = ((q0a) obj2).l;
                if (d3 == null) {
                    d3 = dValueOf2;
                }
                Double d4 = ((q0a) obj).l;
                if (d4 != null) {
                    dValueOf2 = d4;
                }
                return d3.compareTo(dValueOf2);
            case 21:
                Integer num10 = 0;
                Integer num11 = ((q0a) obj2).m;
                if (num11 == null) {
                    num11 = num10;
                }
                Integer num12 = ((q0a) obj).m;
                return num11.compareTo(num12 != null ? num12 : 0);
            case 22:
                String str17 = ((q0a) obj2).i;
                if (str17 == null) {
                    str17 = "";
                }
                String str18 = ((q0a) obj).i;
                return str17.compareTo(str18 != null ? str18 : "");
            case 23:
                String str19 = ((q0a) obj2).j;
                if (str19 != null) {
                    gu3 gu3Var3 = gu3.a;
                    if (gu3.s(str19)) {
                        str19 = null;
                    }
                    if (str19 == null) {
                        str19 = "";
                    }
                } else {
                    str19 = "";
                }
                String str20 = ((q0a) obj).j;
                if (str20 != null) {
                    gu3 gu3Var4 = gu3.a;
                    str = gu3.s(str20) ? null : str20;
                    if (str != null) {
                        str2 = str;
                    }
                }
                return str19.compareTo(str2);
            case 24:
                String str21 = ((q0a) obj2).k;
                if (str21 == null) {
                    str21 = "";
                }
                String str22 = ((q0a) obj).k;
                return str21.compareTo(str22 != null ? str22 : "");
            case 25:
                Integer num13 = 0;
                Integer num14 = ((q0a) obj2).n;
                if (num14 == null) {
                    num14 = num13;
                }
                Integer num15 = ((q0a) obj).n;
                return num14.compareTo(num15 != null ? num15 : 0);
            case 26:
                return Integer.valueOf(((q0a) obj2).o).compareTo(Integer.valueOf(((q0a) obj).o));
            case 27:
                return Long.valueOf(((wag) obj).v).compareTo(Long.valueOf(((wag) obj2).v));
            case 28:
                return Integer.valueOf(((nx4) obj).a).compareTo(Integer.valueOf(((nx4) obj2).a));
            default:
                return Integer.valueOf(((d0e) obj).a).compareTo(Integer.valueOf(((d0e) obj2).a));
        }
    }
}
