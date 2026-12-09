package defpackage;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class u45 implements Comparator {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ u45(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String str;
        String lowerCase;
        String lowerCase2;
        int i;
        String lowerCase3;
        byte b = this.q;
        int i2 = 2;
        String lowerCase4 = null;
        Object obj3 = this.u;
        Object obj4 = this.t;
        switch (b) {
            case 0:
                LinkedHashMap linkedHashMap = (LinkedHashMap) obj3;
                int iCompare = ((me) obj4).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                t45 t45Var = (t45) obj2;
                String str2 = "";
                if (!(t45Var instanceof s45)) {
                    if (t45Var instanceof r45) {
                        str = ((r45) t45Var).a.k;
                    }
                    qp3.c();
                    return 0;
                }
                str = (String) linkedHashMap.get(dr4.X((s45) t45Var));
                if (str == null) {
                    str = "";
                }
                t45 t45Var2 = (t45) obj;
                if (!(t45Var2 instanceof s45)) {
                    if (t45Var2 instanceof r45) {
                        str2 = ((r45) t45Var2).a.k;
                    }
                    qp3.c();
                    return 0;
                }
                String str3 = (String) linkedHashMap.get(dr4.X((s45) t45Var2));
                if (str3 != null) {
                    str2 = str3;
                }
                return v76.z(str, str2);
            case 1:
                String str4 = (String) obj3;
                int iCompare2 = ((s7) obj4).compare(obj, obj2);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                String str5 = ((ai9) obj2).f;
                if (str5 != null) {
                    lowerCase = str5.toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                } else {
                    lowerCase = null;
                }
                Boolean boolValueOf = Boolean.valueOf(e77.i(lowerCase, str4));
                String str6 = ((ai9) obj).f;
                if (str6 != null) {
                    lowerCase4 = str6.toLowerCase(Locale.ROOT);
                    lowerCase4.getClass();
                }
                return boolValueOf.compareTo(Boolean.valueOf(e77.i(lowerCase4, str4)));
            case 2:
                mx6 mx6Var = (mx6) obj3;
                int iCompare3 = ((m7b) obj4).compare(obj, obj2);
                return iCompare3 == 0 ? v76.z(edg.G0(10, xcg.h1(((cv3) mx6Var.get(((Number) obj).intValue())).a, "s")), edg.G0(10, xcg.h1(((cv3) mx6Var.get(((Number) obj2).intValue())).a, "s"))) : iCompare3;
            case 3:
                String str7 = (String) obj3;
                String str8 = (String) obj4;
                String str9 = ((ejh) obj).d;
                if (str9 != null) {
                    lowerCase2 = str9.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                } else {
                    lowerCase2 = null;
                }
                if (str8 != null && e77.i(lowerCase2, str8)) {
                    i = 0;
                } else if (str7 != null && e77.i(lowerCase2, str7)) {
                    i = 1;
                } else if (lowerCase2 == null || lowerCase2.equals("xx")) {
                    i = 2;
                } else {
                    i = lowerCase2.equals("en") ? 3 : 4;
                }
                Integer numValueOf = Integer.valueOf(i);
                String str10 = ((ejh) obj2).d;
                if (str10 != null) {
                    lowerCase4 = str10.toLowerCase(Locale.ROOT);
                    lowerCase4.getClass();
                }
                if (str8 != null && e77.i(lowerCase4, str8)) {
                    i2 = 0;
                } else if (str7 != null && e77.i(lowerCase4, str7)) {
                    i2 = 1;
                } else if (lowerCase4 != null && !lowerCase4.equals("xx")) {
                    i2 = lowerCase4.equals("en") ? 3 : 4;
                }
                return numValueOf.compareTo(Integer.valueOf(i2));
            case 4:
                String str11 = (String) obj3;
                int iCompare4 = ((tle) obj4).compare(obj, obj2);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                String str12 = ((snh) obj).h;
                if (str12 != null) {
                    lowerCase3 = str12.toLowerCase(Locale.ROOT);
                    lowerCase3.getClass();
                } else {
                    lowerCase3 = null;
                }
                Boolean boolValueOf2 = Boolean.valueOf(!e77.i(lowerCase3, str11));
                String str13 = ((snh) obj2).h;
                if (str13 != null) {
                    lowerCase4 = str13.toLowerCase(Locale.ROOT);
                    lowerCase4.getClass();
                }
                return boolValueOf2.compareTo(Boolean.valueOf(!e77.i(lowerCase4, str11)));
            default:
                dsk dskVar = (dsk) obj;
                dsk dskVar2 = (dsk) obj2;
                if (dskVar instanceof osk) {
                    return dskVar2 instanceof osk ? 0 : 1;
                }
                if (dskVar2 instanceof osk) {
                    return -1;
                }
                upk upkVar = (upk) obj4;
                return upkVar == null ? dskVar.f().compareTo(dskVar2.f()) : (int) u1l.h(upkVar.a((gi) obj3, Arrays.asList(dskVar, dskVar2)).e().doubleValue());
        }
    }
}
