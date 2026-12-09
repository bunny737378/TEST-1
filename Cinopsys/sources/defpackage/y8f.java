package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class y8f implements Comparator {
    public final /* synthetic */ byte q;

    public /* synthetic */ y8f(byte b) {
        this.q = b;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x028d A[PHI: r8
      0x028d: PHI (r8v39 java.lang.Double) = (r8v36 java.lang.Double), (r8v41 java.lang.Double) binds: [B:137:0x0282, B:131:0x0276] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:189:0x0308 A[PHI: r7
      0x0308: PHI (r7v20 java.lang.Double) = (r7v17 java.lang.Double), (r7v22 java.lang.Double) binds: [B:184:0x02fd, B:178:0x02f1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:227:0x0366 A[PHI: r7
      0x0366: PHI (r7v9 java.lang.Double) = (r7v6 java.lang.Double), (r7v11 java.lang.Double) binds: [B:222:0x035b, B:216:0x034f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Double d;
        wkf wkfVar;
        wkf wkfVar2;
        Double d2;
        wkf wkfVar3;
        wkf wkfVar4;
        wkf wkfVar5;
        wkf wkfVar6;
        Double d3;
        wkf wkfVar7;
        wkf wkfVar8;
        Double d4;
        wkf wkfVar9;
        wkf wkfVar10;
        wkf wkfVar11;
        wkf wkfVar12;
        Double d5;
        wkf wkfVar13;
        wkf wkfVar14;
        Double d6;
        wkf wkfVar15;
        wkf wkfVar16;
        wkf wkfVar17;
        wkf wkfVar18;
        Double d7 = null;
        switch (this.q) {
            case 0:
                return v76.z((Long) ((k3b) obj2).t, (Long) ((k3b) obj).t);
            case 1:
                iqf iqfVar = ((fqf) obj2).f;
                if (iqfVar == null || (wkfVar6 = iqfVar.a) == null || (d = wkfVar6.a) == null) {
                    d = (iqfVar == null || (wkfVar2 = iqfVar.b) == null) ? null : wkfVar2.a;
                    if (d == null) {
                        d = (iqfVar == null || (wkfVar = iqfVar.c) == null) ? null : wkfVar.a;
                    }
                }
                iqf iqfVar2 = ((fqf) obj).f;
                if (iqfVar2 == null || (wkfVar5 = iqfVar2.a) == null || (d2 = wkfVar5.a) == null) {
                    d2 = (iqfVar2 == null || (wkfVar4 = iqfVar2.b) == null) ? null : wkfVar4.a;
                    if (d2 != null) {
                        d7 = d2;
                    } else if (iqfVar2 != null && (wkfVar3 = iqfVar2.c) != null) {
                        d7 = wkfVar3.a;
                    }
                } else {
                    d7 = d2;
                }
                return v76.z(d, d7);
            case 2:
                return v76.z((Long) ((k3b) obj2).t, (Long) ((k3b) obj).t);
            case 3:
                iqf iqfVar3 = ((fqf) obj2).f;
                if (iqfVar3 == null || (wkfVar12 = iqfVar3.a) == null || (d3 = wkfVar12.a) == null) {
                    d3 = (iqfVar3 == null || (wkfVar8 = iqfVar3.b) == null) ? null : wkfVar8.a;
                    if (d3 == null) {
                        d3 = (iqfVar3 == null || (wkfVar7 = iqfVar3.c) == null) ? null : wkfVar7.a;
                    }
                }
                iqf iqfVar4 = ((fqf) obj).f;
                if (iqfVar4 == null || (wkfVar11 = iqfVar4.a) == null || (d4 = wkfVar11.a) == null) {
                    d4 = (iqfVar4 == null || (wkfVar10 = iqfVar4.b) == null) ? null : wkfVar10.a;
                    if (d4 != null) {
                        d7 = d4;
                    } else if (iqfVar4 != null && (wkfVar9 = iqfVar4.c) != null) {
                        d7 = wkfVar9.a;
                    }
                } else {
                    d7 = d4;
                }
                return v76.z(d3, d7);
            case 4:
                Integer num = ((fqf) obj2).s;
                Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 0);
                Integer num2 = ((fqf) obj).s;
                return numValueOf.compareTo(Integer.valueOf(num2 != null ? num2.intValue() : 0));
            case 5:
                iqf iqfVar5 = ((fqf) obj2).f;
                if (iqfVar5 == null || (wkfVar18 = iqfVar5.a) == null || (d5 = wkfVar18.a) == null) {
                    d5 = (iqfVar5 == null || (wkfVar14 = iqfVar5.b) == null) ? null : wkfVar14.a;
                    if (d5 == null) {
                        d5 = (iqfVar5 == null || (wkfVar13 = iqfVar5.c) == null) ? null : wkfVar13.a;
                    }
                }
                Double dValueOf = Double.valueOf(d5 != null ? d5.doubleValue() : 0.0d);
                iqf iqfVar6 = ((fqf) obj).f;
                if (iqfVar6 == null || (wkfVar17 = iqfVar6.a) == null || (d6 = wkfVar17.a) == null) {
                    d6 = (iqfVar6 == null || (wkfVar16 = iqfVar6.b) == null) ? null : wkfVar16.a;
                    if (d6 != null) {
                        d7 = d6;
                    } else if (iqfVar6 != null && (wkfVar15 = iqfVar6.c) != null) {
                        d7 = wkfVar15.a;
                    }
                } else {
                    d7 = d6;
                }
                return dValueOf.compareTo(Double.valueOf(d7 != null ? d7.doubleValue() : 0.0d));
            case 6:
                gu3 gu3Var = gu3.a;
                Long lK = gu3.K(((z7f) obj).k);
                Long lValueOf = Long.valueOf(lK != null ? lK.longValue() : Long.MAX_VALUE);
                Long lK2 = gu3.K(((z7f) obj2).k);
                return lValueOf.compareTo(Long.valueOf(lK2 != null ? lK2.longValue() : Long.MAX_VALUE));
            case 7:
                return Boolean.valueOf(((lf9) obj2).c).compareTo(Boolean.valueOf(((lf9) obj).c));
            case 8:
                return v76.z((Integer) ((k3b) obj).q, (Integer) ((k3b) obj2).q);
            case 9:
                return Integer.valueOf(((lgb) obj2).d).compareTo(Integer.valueOf(((lgb) obj).d));
            case 10:
                return Integer.valueOf(((gw5) obj2).c).compareTo(Integer.valueOf(((gw5) obj).c));
            case 11:
                return Integer.valueOf(((ngc) obj).g).compareTo(Integer.valueOf(((ngc) obj2).g));
            case 12:
                return v76.z((String) ((k3b) obj).q, (String) ((k3b) obj2).q);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return v76.z(((lwg) obj).a, ((lwg) obj2).a);
            case 14:
                return v76.z(((mwg) obj).a, ((mwg) obj2).a);
            case 15:
                return v76.z(((pwg) obj).a, ((pwg) obj2).a);
            case 16:
                return v76.z(((qwg) obj).a, ((qwg) obj2).a);
            case 17:
                Double dValueOf2 = Double.valueOf(0.0d);
                Double d8 = ((ejh) obj).f;
                if (d8 == null) {
                    d8 = dValueOf2;
                }
                Double d9 = ((ejh) obj2).f;
                if (d9 != null) {
                    dValueOf2 = d9;
                }
                return d8.compareTo(dValueOf2);
            case 18:
                Integer num3 = ((weh) obj).d;
                Integer numValueOf2 = Integer.valueOf(num3 != null ? num3.intValue() : Integer.MAX_VALUE);
                Integer num4 = ((weh) obj2).d;
                return numValueOf2.compareTo(Integer.valueOf(num4 != null ? num4.intValue() : Integer.MAX_VALUE));
            case 19:
                Integer num5 = ((heh) obj).d;
                Integer numValueOf3 = Integer.valueOf(num5 != null ? num5.intValue() : Integer.MAX_VALUE);
                Integer num6 = ((heh) obj2).d;
                return numValueOf3.compareTo(Integer.valueOf(num6 != null ? num6.intValue() : Integer.MAX_VALUE));
            case 20:
                Double d10 = ((ejh) obj2).f;
                Double dValueOf3 = Double.valueOf(d10 != null ? d10.doubleValue() : 0.0d);
                Double d11 = ((ejh) obj).f;
                return dValueOf3.compareTo(Double.valueOf(d11 != null ? d11.doubleValue() : 0.0d));
            case 21:
                Double d12 = ((ejh) obj2).f;
                Double dValueOf4 = Double.valueOf(d12 != null ? d12.doubleValue() : 0.0d);
                Double d13 = ((ejh) obj).f;
                return dValueOf4.compareTo(Double.valueOf(d13 != null ? d13.doubleValue() : 0.0d));
            case 22:
                Double d14 = ((ejh) obj2).f;
                Double dValueOf5 = Double.valueOf(d14 != null ? d14.doubleValue() : 0.0d);
                Double d15 = ((ejh) obj).f;
                return dValueOf5.compareTo(Double.valueOf(d15 != null ? d15.doubleValue() : 0.0d));
            case 23:
                return v76.z((String) ((k3b) obj2).t, (String) ((k3b) obj).t);
            case 24:
                return v76.z(((u3j) obj2).b, ((u3j) obj).b);
            case 25:
                return v76.z(((e4j) obj2).b, ((e4j) obj).b);
            case 26:
                return Integer.valueOf(((hei) obj2).b).compareTo(Integer.valueOf(((hei) obj).b));
            case 27:
                return Integer.valueOf(((hei) obj2).b).compareTo(Integer.valueOf(((hei) obj).b));
            case 28:
                return Integer.valueOf(sqh.N(((snh) obj).e)).compareTo(Integer.valueOf(sqh.N(((snh) obj2).e)));
            default:
                Double dValueOf6 = Double.valueOf(0.0d);
                Double d16 = ((j7j) obj2).d();
                if (d16 == null) {
                    d16 = dValueOf6;
                }
                Double d17 = ((j7j) obj).d();
                if (d17 != null) {
                    dValueOf6 = d17;
                }
                return d16.compareTo(dValueOf6);
        }
    }
}
