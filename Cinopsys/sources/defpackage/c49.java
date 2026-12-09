package defpackage;

import java.util.Comparator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class c49 implements Comparator {
    public final /* synthetic */ byte q;

    public /* synthetic */ c49(byte b) {
        this.q = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.q) {
            case 0:
                return String.CASE_INSENSITIVE_ORDER.compare(((pz7) obj).d, ((pz7) obj2).d);
            case 1:
                return v76.z(((pz7) obj).i, ((pz7) obj2).i);
            case 2:
                return v76.z(((pz7) obj).e, ((pz7) obj2).e);
            case 3:
                return v76.z(((pz7) obj).l, ((pz7) obj2).l);
            case 4:
                return v76.z(((pz7) obj).k, ((pz7) obj2).k);
            case 5:
                myi myiVar = ((ai9) obj2).b;
                myi myiVar2 = myi.q;
                return Boolean.valueOf(myiVar == myiVar2).compareTo(Boolean.valueOf(((ai9) obj).b == myiVar2));
            case 6:
                return Long.valueOf(((yk0) obj2).m).compareTo(Long.valueOf(((yk0) obj).m));
            case 7:
                return Long.valueOf(((oqi) obj2).o).compareTo(Long.valueOf(((oqi) obj).o));
            case 8:
                return v76.z((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 9:
                String str = (String) obj;
                if (str == null) {
                    str = "";
                }
                String str2 = (String) obj2;
                return str.compareTo(str2 != null ? str2 : "");
            case 10:
                String str3 = (String) obj;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = (String) obj2;
                return str3.compareTo(str4 != null ? str4 : "");
            case 11:
                String str5 = (String) obj2;
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = (String) obj;
                return str5.compareTo(str6 != null ? str6 : "");
            case 12:
                return v76.z((Integer) ((iji) obj).q, (Integer) ((iji) obj2).q);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return Integer.valueOf(((m4b) obj2).a).compareTo(Integer.valueOf(((m4b) obj).a));
            case 14:
                Integer num = ((gc5) obj2).c;
                Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : Integer.MAX_VALUE);
                Integer num2 = ((gc5) obj).c;
                return numValueOf.compareTo(Integer.valueOf(num2 != null ? num2.intValue() : Integer.MAX_VALUE));
            case 15:
                Integer num3 = Integer.MAX_VALUE;
                Integer num4 = (Integer) ((k3b) obj2).q;
                if (num4 == null) {
                    num4 = num3;
                }
                Integer num5 = (Integer) ((k3b) obj).q;
                return num4.compareTo(num5 != null ? num5 : Integer.MAX_VALUE);
            case 16:
                return v76.z((Comparable) ((k3b) ((Map.Entry) obj2).getValue()).q, (Comparable) ((k3b) ((Map.Entry) obj).getValue()).q);
            case 17:
                String str7 = ((kt7) obj).e;
                Locale locale = Locale.ROOT;
                String lowerCase = str7.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((kt7) obj2).e.toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 18:
                return v76.z(((kt7) obj).h, ((kt7) obj2).h);
            case 19:
                String str8 = ((kt7) obj).i;
                if (str8 == null) {
                    str8 = "";
                }
                String str9 = ((kt7) obj2).i;
                return str8.compareTo(str9 != null ? str9 : "");
            case 20:
                return Integer.valueOf(((kt7) obj).g).compareTo(Integer.valueOf(((kt7) obj2).g));
            case 21:
                String str10 = ((kt7) obj2).e;
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = str10.toLowerCase(locale2);
                lowerCase3.getClass();
                String lowerCase4 = ((kt7) obj).e.toLowerCase(locale2);
                lowerCase4.getClass();
                return lowerCase3.compareTo(lowerCase4);
            case 22:
                return v76.z(((kt7) obj2).h, ((kt7) obj).h);
            case 23:
                String str11 = ((kt7) obj2).i;
                if (str11 == null) {
                    str11 = "";
                }
                String str12 = ((kt7) obj).i;
                return str11.compareTo(str12 != null ? str12 : "");
            case 24:
                return Integer.valueOf(((kt7) obj2).g).compareTo(Integer.valueOf(((kt7) obj).g));
            case 25:
                String str13 = ((i38) obj).d;
                Locale locale3 = Locale.ROOT;
                String lowerCase5 = str13.toLowerCase(locale3);
                lowerCase5.getClass();
                String lowerCase6 = ((i38) obj2).d.toLowerCase(locale3);
                lowerCase6.getClass();
                return lowerCase5.compareTo(lowerCase6);
            case 26:
                String str14 = ((i38) obj).j;
                if (str14 == null) {
                    str14 = "";
                }
                String str15 = ((i38) obj2).j;
                return str14.compareTo(str15 != null ? str15 : "");
            case 27:
                String str16 = ((i38) obj).i;
                if (str16 == null) {
                    str16 = "";
                }
                String str17 = ((i38) obj2).i;
                return str16.compareTo(str17 != null ? str17 : "");
            case 28:
                return Integer.valueOf(((i38) obj).f).compareTo(Integer.valueOf(((i38) obj2).f));
            default:
                return v76.z(((i38) obj).n, ((i38) obj2).n);
        }
    }
}
