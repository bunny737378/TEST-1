package defpackage;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class klb {
    public static final z1d a = new z1d("\\p{M}+");
    public static final z1d b = new z1d("[^\\p{L}\\p{N}]+");

    public static final String a(String str) {
        str.getClass();
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
        strNormalize.getClass();
        String lowerCase = a.g(strNormalize, "").toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return b.g(edg.B0(lowerCase, "&", "and", false), "");
    }

    public static final hlb b(List list, String str, Integer num, elb elbVar) {
        Object obj;
        Object obj2;
        Object obj3;
        str.getClass();
        elbVar.getClass();
        String str2 = elbVar == elb.q ? "movie" : "show";
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : list) {
            String str3 = ((hlb) obj4).c;
            if (str3 != null && !xcg.X0(str3)) {
                arrayList.add(obj4);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj5 = arrayList.get(i2);
            i2++;
            String str4 = ((hlb) obj5).d;
            if (str4 == null || str4.equalsIgnoreCase(str2)) {
                arrayList2.add(obj5);
            }
        }
        String strA = a(str);
        Object obj6 = null;
        if (num == null) {
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj7 = arrayList2.get(i);
                i++;
                if (c((hlb) obj7, strA)) {
                    obj6 = obj7;
                    break;
                }
            }
            hlb hlbVar = (hlb) obj6;
            return hlbVar == null ? (hlb) ql2.M0(arrayList2) : hlbVar;
        }
        int size3 = arrayList2.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size3) {
                obj = null;
                break;
            }
            obj = arrayList2.get(i3);
            i3++;
            hlb hlbVar2 = (hlb) obj;
            if (c(hlbVar2, strA) && d(hlbVar2, num, 0)) {
                break;
            }
        }
        hlb hlbVar3 = (hlb) obj;
        if (hlbVar3 == null) {
            int size4 = arrayList2.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size4) {
                    obj2 = null;
                    break;
                }
                obj2 = arrayList2.get(i4);
                i4++;
                hlb hlbVar4 = (hlb) obj2;
                if (c(hlbVar4, strA) && d(hlbVar4, num, 1)) {
                    break;
                }
            }
            hlbVar3 = (hlb) obj2;
            if (hlbVar3 == null) {
                int size5 = arrayList2.size();
                int i5 = 0;
                do {
                    if (i5 >= size5) {
                        obj3 = null;
                        break;
                    }
                    obj3 = arrayList2.get(i5);
                    i5++;
                } while (!d((hlb) obj3, num, 0));
                hlbVar3 = (hlb) obj3;
                if (hlbVar3 == null) {
                    int size6 = arrayList2.size();
                    while (i < size6) {
                        Object obj8 = arrayList2.get(i);
                        i++;
                        hlb hlbVar5 = (hlb) obj8;
                        if (c(hlbVar5, strA) && hlbVar5.b == null) {
                            obj6 = obj8;
                            break;
                        }
                    }
                    return (hlb) obj6;
                }
            }
        }
        return hlbVar3;
    }

    public static final boolean c(hlb hlbVar, String str) {
        String str2 = hlbVar.a;
        if (str2 == null) {
            str2 = "";
        }
        return a(str2).equals(str);
    }

    public static final boolean d(hlb hlbVar, Integer num, int i) {
        Integer num2 = hlbVar.b;
        return num2 != null && Math.abs(num2.intValue() - num.intValue()) <= i;
    }
}
