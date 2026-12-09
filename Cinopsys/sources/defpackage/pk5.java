package defpackage;

import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class pk5 implements Comparator {
    public static final pk5 t = new pk5(0);
    public static final pk5 u = new pk5(1);
    public static final pk5 v = new pk5(2);
    public static final pk5 w = new pk5(3);
    public static final /* synthetic */ pk5 x = new pk5(4);
    public final /* synthetic */ byte q;

    public /* synthetic */ pk5(byte b) {
        this.q = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.q) {
            case 0:
                lk5 lk5Var = (lk5) obj;
                lk5 lk5Var2 = (lk5) obj2;
                if (gq4.b0(lk5Var) && gq4.b0(lk5Var2)) {
                    ci7 ci7VarS = rn3.S(lk5Var);
                    ci7 ci7VarS2 = rn3.S(lk5Var2);
                    if (!e77.i(ci7VarS, ci7VarS2)) {
                        Object[] objArr = new ci7[16];
                        int i = 0;
                        while (ci7VarS != null) {
                            int i2 = i + 1;
                            if (objArr.length < i2) {
                                int length = objArr.length;
                                Object[] objArr2 = new Object[Math.max(i2, length << 1)];
                                System.arraycopy(objArr, 0, objArr2, 0, length);
                                objArr = objArr2;
                            }
                            if (i != 0) {
                                System.arraycopy(objArr, 0, objArr, 0 + 1, i + 0);
                            }
                            objArr[0] = ci7VarS;
                            i++;
                            ci7VarS = ci7VarS.v();
                        }
                        Object[] objArr3 = new ci7[16];
                        int i3 = 0;
                        while (ci7VarS2 != null) {
                            int i4 = i3 + 1;
                            if (objArr3.length < i4) {
                                int length2 = objArr3.length;
                                Object[] objArr4 = new Object[Math.max(i4, length2 << 1)];
                                System.arraycopy(objArr3, 0, objArr4, 0, length2);
                                objArr3 = objArr4;
                            }
                            if (i3 != 0) {
                                System.arraycopy(objArr3, 0, objArr3, 0 + 1, i3 + 0);
                            }
                            objArr3[0] = ci7VarS2;
                            i3++;
                            ci7VarS2 = ci7VarS2.v();
                        }
                        int iMin = Math.min(i - 1, i3 - 1);
                        if (iMin >= 0) {
                            int i5 = 0;
                            while (e77.i(objArr[i5], objArr3[i5])) {
                                if (i5 != iMin) {
                                    i5++;
                                }
                            }
                            return e77.s(((ci7) objArr[i5]).w(), ((ci7) objArr3[i5]).w());
                        }
                        ds.r("Could not find a common ancestor between the two FocusModifiers.");
                    }
                } else {
                    if (gq4.b0(lk5Var)) {
                        return -1;
                    }
                    if (gq4.b0(lk5Var2)) {
                        return 1;
                    }
                }
                return 0;
            case 1:
                b1d b1dVarH = ((d8e) obj).h();
                b1d b1dVarH2 = ((d8e) obj2).h();
                int iCompare = Float.compare(b1dVarH.a, b1dVarH2.a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(b1dVarH.b, b1dVarH2.b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(b1dVarH.d, b1dVarH2.d);
                return iCompare3 == 0 ? Float.compare(b1dVarH.c, b1dVarH2.c) : iCompare3;
            case 2:
                b1d b1dVarH3 = ((d8e) obj).h();
                b1d b1dVarH4 = ((d8e) obj2).h();
                int iCompare4 = Float.compare(b1dVarH4.c, b1dVarH3.c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(b1dVarH3.b, b1dVarH4.b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(b1dVarH3.d, b1dVarH4.d);
                return iCompare6 == 0 ? Float.compare(b1dVarH4.a, b1dVarH3.a) : iCompare6;
            case 3:
                k3b k3bVar = (k3b) obj;
                k3b k3bVar2 = (k3b) obj2;
                int iCompare7 = Float.compare(((b1d) k3bVar.q).b, ((b1d) k3bVar2.q).b);
                return iCompare7 == 0 ? Float.compare(((b1d) k3bVar.q).d, ((b1d) k3bVar2.q).d) : iCompare7;
            case 4:
                return ((Scope) obj).t.compareTo(((Scope) obj2).t);
            case 5:
                return v76.z(((gn3) obj).a, ((gn3) obj2).a);
            case 6:
                return Integer.valueOf(((qb1) obj).a.u).compareTo(Integer.valueOf(((qb1) obj2).a.u));
            case 7:
                return Integer.valueOf(((wu3) obj2).b()).compareTo(Integer.valueOf(((wu3) obj).b()));
            case 8:
                return Integer.valueOf(((a40) obj).b).compareTo(Integer.valueOf(((a40) obj2).b));
            case 9:
                return Integer.valueOf(((a40) obj).b).compareTo(Integer.valueOf(((a40) obj2).b));
            case 10:
                return Integer.valueOf(((pk0) obj2).b).compareTo(Integer.valueOf(((pk0) obj).b));
            case 11:
                int iIntValue = ((Number) obj).intValue();
                ArrayList arrayList = bu0.i;
                int iIndexOf = arrayList.indexOf(Integer.valueOf(iIntValue));
                Integer numValueOf = Integer.valueOf(iIndexOf);
                if (iIndexOf < 0) {
                    numValueOf = null;
                }
                Integer numValueOf2 = Integer.valueOf(numValueOf != null ? numValueOf.intValue() : arrayList.size());
                int iIndexOf2 = arrayList.indexOf(Integer.valueOf(((Number) obj2).intValue()));
                Integer numValueOf3 = iIndexOf2 >= 0 ? Integer.valueOf(iIndexOf2) : null;
                return numValueOf2.compareTo(Integer.valueOf(numValueOf3 != null ? numValueOf3.intValue() : arrayList.size()));
            case 12:
                return Integer.valueOf(((s6) obj).u).compareTo(Integer.valueOf(((s6) obj2).u));
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                Integer num = ((teh) obj2).b;
                Integer numValueOf4 = Integer.valueOf(num != null ? num.intValue() : 0);
                Integer num2 = ((teh) obj).b;
                return numValueOf4.compareTo(Integer.valueOf(num2 != null ? num2.intValue() : 0));
            case 14:
                Integer num3 = ((qeh) obj2).b;
                Integer numValueOf5 = Integer.valueOf(num3 != null ? num3.intValue() : 0);
                Integer num4 = ((qeh) obj).b;
                return numValueOf5.compareTo(Integer.valueOf(num4 != null ? num4.intValue() : 0));
            case 15:
                String str = (String) obj;
                String str2 = (String) obj2;
                if (k2a.z(str, str2)) {
                    return 0;
                }
                if (str == null) {
                    return -1;
                }
                if (str2 != null) {
                    return str.compareTo(str2);
                }
                return 1;
            case 16:
                return v76.z(((src) obj2).c(), ((src) obj).c());
            case 17:
                String str3 = ((za8) obj).e;
                Locale locale = Locale.ROOT;
                String lowerCase = str3.toLowerCase(locale);
                lowerCase.getClass();
                String lowerCase2 = ((za8) obj2).e.toLowerCase(locale);
                lowerCase2.getClass();
                return lowerCase.compareTo(lowerCase2);
            case 18:
                return v76.z(((za8) obj2).o, ((za8) obj).o);
            case 19:
                return Integer.valueOf(((za8) obj2).m).compareTo(Integer.valueOf(((za8) obj).m));
            case 20:
                return v76.z((Date) obj, (Date) obj2);
            case 21:
                return v76.z(((lfi) obj).w, ((lfi) obj2).w);
            case 22:
                return ((wu3) obj).a.compareTo(((wu3) obj2).a);
            case 23:
                return Integer.valueOf(((cv3) obj2).b).compareTo(Integer.valueOf(((cv3) obj).b));
            case 24:
                return Integer.valueOf(((n9d) obj2).e).compareTo(Integer.valueOf(((n9d) obj).e));
            case 25:
                return Integer.valueOf(((n9d) obj2).e).compareTo(Integer.valueOf(((n9d) obj).e));
            case 26:
                return Integer.valueOf(((fed) obj2).i).compareTo(Integer.valueOf(((fed) obj).i));
            case 27:
                return v76.z(((z64) obj2).c, ((z64) obj).c);
            case 28:
                return Long.valueOf(((ni4) obj2).c).compareTo(Long.valueOf(((ni4) obj).c));
            default:
                Double d = ((w35) obj).h;
                Double dValueOf = Double.valueOf(d != null ? d.doubleValue() : 0.0d);
                Double d2 = ((w35) obj2).h;
                return dValueOf.compareTo(Double.valueOf(d2 != null ? d2.doubleValue() : 0.0d));
        }
    }
}
