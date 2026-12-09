package defpackage;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class n75 implements Comparator {
    public final /* synthetic */ byte q;

    public /* synthetic */ n75(byte b) {
        this.q = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.q) {
            case 0:
                Integer num = ((w35) obj).e;
                Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 0);
                Integer num2 = ((w35) obj2).e;
                return numValueOf.compareTo(Integer.valueOf(num2 != null ? num2.intValue() : 0));
            case 1:
                return v76.z(((w35) obj).k, ((w35) obj2).k);
            case 2:
                Integer num3 = ((w35) obj).i;
                Integer numValueOf2 = Integer.valueOf(num3 != null ? num3.intValue() : 0);
                Integer num4 = ((w35) obj2).i;
                return numValueOf2.compareTo(Integer.valueOf(num4 != null ? num4.intValue() : 0));
            case 3:
                Double d = ((w35) obj2).h;
                Double dValueOf = Double.valueOf(d != null ? d.doubleValue() : 0.0d);
                Double d2 = ((w35) obj).h;
                return dValueOf.compareTo(Double.valueOf(d2 != null ? d2.doubleValue() : 0.0d));
            case 4:
                Integer num5 = ((w35) obj2).e;
                Integer numValueOf3 = Integer.valueOf(num5 != null ? num5.intValue() : 0);
                Integer num6 = ((w35) obj).e;
                return numValueOf3.compareTo(Integer.valueOf(num6 != null ? num6.intValue() : 0));
            case 5:
                return v76.z(((w35) obj2).k, ((w35) obj).k);
            case 6:
                Integer num7 = ((w35) obj2).i;
                Integer numValueOf4 = Integer.valueOf(num7 != null ? num7.intValue() : 0);
                Integer num8 = ((w35) obj).i;
                return numValueOf4.compareTo(Integer.valueOf(num8 != null ? num8.intValue() : 0));
            case 7:
                return Integer.valueOf(((w35) obj).m).compareTo(Integer.valueOf(((w35) obj2).m));
            case 8:
                return Integer.valueOf(((ly1) obj2).a.f).compareTo(Integer.valueOf(((ly1) obj).a.f));
            case 9:
                Long l = ((pz7) obj).k;
                Long lValueOf = Long.valueOf(l != null ? l.longValue() : Long.MAX_VALUE);
                Long l2 = ((pz7) obj2).k;
                return lValueOf.compareTo(Long.valueOf(l2 != null ? l2.longValue() : Long.MAX_VALUE));
            case 10:
                Double d3 = ((pz7) obj).i;
                Double dValueOf2 = Double.valueOf(d3 != null ? d3.doubleValue() : 0.0d);
                Double d4 = ((pz7) obj2).i;
                return dValueOf2.compareTo(Double.valueOf(d4 != null ? d4.doubleValue() : 0.0d));
            case 11:
                Integer num9 = ((pz7) obj).e;
                Integer numValueOf5 = Integer.valueOf(num9 != null ? num9.intValue() : 0);
                Integer num10 = ((pz7) obj2).e;
                return numValueOf5.compareTo(Integer.valueOf(num10 != null ? num10.intValue() : 0));
            case 12:
                String str = ((pz7) obj).l;
                if (str == null) {
                    str = "";
                }
                String str2 = ((pz7) obj2).l;
                return str.compareTo(str2 != null ? str2 : "");
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                Long l3 = ((pz7) obj2).k;
                Long lValueOf2 = Long.valueOf(l3 != null ? l3.longValue() : 0L);
                Long l4 = ((pz7) obj).k;
                return lValueOf2.compareTo(Long.valueOf(l4 != null ? l4.longValue() : 0L));
            case 14:
                Double d5 = ((pz7) obj2).i;
                Double dValueOf3 = Double.valueOf(d5 != null ? d5.doubleValue() : 0.0d);
                Double d6 = ((pz7) obj).i;
                return dValueOf3.compareTo(Double.valueOf(d6 != null ? d6.doubleValue() : 0.0d));
            case 15:
                Integer num11 = ((pz7) obj2).e;
                Integer numValueOf6 = Integer.valueOf(num11 != null ? num11.intValue() : 0);
                Integer num12 = ((pz7) obj).e;
                return numValueOf6.compareTo(Integer.valueOf(num12 != null ? num12.intValue() : 0));
            case 16:
                String str3 = ((pz7) obj2).l;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = ((pz7) obj).l;
                return str3.compareTo(str4 != null ? str4 : "");
            case 17:
                return v76.z((Long) ((Map.Entry) obj2).getValue(), (Long) ((Map.Entry) obj).getValue());
            case 18:
                String str5 = ((an5) obj).b;
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = ((an5) obj2).b;
                return String.CASE_INSENSITIVE_ORDER.compare(str5, str6 != null ? str6 : "");
            case 19:
                return v76.z(((eg) obj2).n, ((eg) obj).n);
            case 20:
                return v76.z((ea8) ((k3b) obj2).t, (ea8) ((k3b) obj).t);
            case 21:
                return v76.z(((m4i) obj).i, ((m4i) obj2).i);
            case 22:
                return Long.valueOf(((m98) obj).c).compareTo(Long.valueOf(((m98) obj2).c));
            case 23:
                return Long.valueOf(((m98) obj2).c).compareTo(Long.valueOf(((m98) obj).c));
            case 24:
                return Integer.valueOf(((m5h) obj).a).compareTo(Integer.valueOf(((m5h) obj2).a));
            case 25:
                return Integer.valueOf(((ac4) obj).d).compareTo(Integer.valueOf(((ac4) obj2).d));
            case 26:
                Integer num13 = ((weh) obj).d;
                Integer numValueOf7 = Integer.valueOf(num13 != null ? num13.intValue() : Integer.MAX_VALUE);
                Integer num14 = ((weh) obj2).d;
                return numValueOf7.compareTo(Integer.valueOf(num14 != null ? num14.intValue() : Integer.MAX_VALUE));
            case 27:
                return v76.z(((lnh) obj).d, ((lnh) obj2).d);
            case 28:
                myi myiVar = ((ai9) obj2).b;
                myi myiVar2 = myi.q;
                return Boolean.valueOf(myiVar == myiVar2).compareTo(Boolean.valueOf(((ai9) obj).b == myiVar2));
            default:
                gu3 gu3Var = gu3.a;
                Long lK = gu3.K(((nu8) obj).n);
                Long lValueOf3 = Long.valueOf(lK != null ? lK.longValue() : Long.MAX_VALUE);
                Long lK2 = gu3.K(((nu8) obj2).n);
                return lValueOf3.compareTo(Long.valueOf(lK2 != null ? lK2.longValue() : Long.MAX_VALUE));
        }
    }
}
