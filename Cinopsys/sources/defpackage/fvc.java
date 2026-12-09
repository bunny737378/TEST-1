package defpackage;

import java.util.Comparator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class fvc implements Comparator {
    public final /* synthetic */ byte q;

    public /* synthetic */ fvc(byte b) {
        this.q = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.q) {
            case 0:
                return Integer.valueOf(((nx4) obj).a).compareTo(Integer.valueOf(((nx4) obj2).a));
            case 1:
                gu3 gu3Var = gu3.a;
                Long lK = gu3.K((String) ((k3b) obj2).q);
                Long lValueOf = Long.valueOf(lK != null ? lK.longValue() : 0L);
                Long lK2 = gu3.K((String) ((k3b) obj).q);
                return lValueOf.compareTo(Long.valueOf(lK2 != null ? lK2.longValue() : 0L));
            case 2:
                return v76.z((Integer) ((k3b) obj).q, (Integer) ((k3b) obj2).q);
            case 3:
                return v76.z((Integer) ((Map.Entry) obj2).getValue(), (Integer) ((Map.Entry) obj).getValue());
            case 4:
                Double d = ((ejh) obj2).f;
                Double dValueOf = Double.valueOf(d != null ? d.doubleValue() : 0.0d);
                Double d2 = ((ejh) obj).f;
                return dValueOf.compareTo(Double.valueOf(d2 != null ? d2.doubleValue() : 0.0d));
            case 5:
                return v76.z(((xlh) obj).b, ((xlh) obj2).b);
            case 6:
                return Long.valueOf(((sch) obj).d).compareTo(Long.valueOf(((sch) obj2).d));
            case 7:
                return Long.valueOf(((gfg) obj).d).compareTo(Long.valueOf(((gfg) obj2).d));
            case 8:
                return v76.z((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 9:
                return v76.z((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 10:
                return v76.z((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 11:
                return v76.z((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 12:
                return Integer.valueOf(((nx4) obj2).a).compareTo(Integer.valueOf(((nx4) obj).a));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                int i = ((h0e) obj).a;
                if (i == 0) {
                    i = Integer.MAX_VALUE;
                }
                Integer numValueOf = Integer.valueOf(i);
                int i2 = ((h0e) obj2).a;
                return numValueOf.compareTo(Integer.valueOf(i2 != 0 ? i2 : Integer.MAX_VALUE));
            case 14:
                return Integer.valueOf(((d0e) obj).a).compareTo(Integer.valueOf(((d0e) obj2).a));
            case 15:
                return Integer.valueOf(((p8i) obj).a).compareTo(Integer.valueOf(((p8i) obj2).a));
            case 16:
                return Integer.valueOf(((zwh) obj).b).compareTo(Integer.valueOf(((zwh) obj2).b));
            case 17:
                return Integer.valueOf(((lv4) obj).d).compareTo(Integer.valueOf(((lv4) obj2).d));
            case 18:
                return Integer.valueOf(((d0e) obj).a).compareTo(Integer.valueOf(((d0e) obj2).a));
            case 19:
                return Integer.valueOf(((nx4) obj).a).compareTo(Integer.valueOf(((nx4) obj2).a));
            case 20:
                return Integer.valueOf(((za8) obj).m).compareTo(Integer.valueOf(((za8) obj2).m));
            case 21:
                return v76.z(((za8) obj).o, ((za8) obj2).o);
            case 22:
                return Integer.valueOf(((za8) obj2).m).compareTo(Integer.valueOf(((za8) obj).m));
            case 23:
                return v76.z(((za8) obj2).o, ((za8) obj).o);
            case 24:
                return Integer.valueOf(((jce) obj2).b).compareTo(Integer.valueOf(((jce) obj).b));
            case 25:
                Double d3 = ((ejh) obj2).f;
                Double dValueOf2 = Double.valueOf(d3 != null ? d3.doubleValue() : 0.0d);
                Double d4 = ((ejh) obj).f;
                return dValueOf2.compareTo(Double.valueOf(d4 != null ? d4.doubleValue() : 0.0d));
            case 26:
                return Boolean.valueOf(((rti) obj2).e).compareTo(Boolean.valueOf(((rti) obj).e));
            case 27:
                return Integer.valueOf(((d0e) obj).a).compareTo(Integer.valueOf(((d0e) obj2).a));
            case 28:
                return Integer.valueOf(((d0e) obj2).a).compareTo(Integer.valueOf(((d0e) obj).a));
            default:
                return Integer.valueOf(((nx4) obj).a).compareTo(Integer.valueOf(((nx4) obj2).a));
        }
    }
}
