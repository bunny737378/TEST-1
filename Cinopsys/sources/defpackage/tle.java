package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class tle implements Comparator {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ tle(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.q;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) obj2;
                wv0 wv0Var2 = ((cme) obj3).a;
                return Boolean.valueOf(wv0Var == wv0Var2).compareTo(Boolean.valueOf(((wv0) obj) == wv0Var2));
            case 1:
                rv2 rv2Var = (rv2) obj3;
                Integer num = ((fqf) obj).r;
                Integer num2 = null;
                if (num == null || num.intValue() <= 0) {
                    num = null;
                }
                Integer num3 = ((fqf) obj2).r;
                if (num3 != null && num3.intValue() > 0) {
                    num2 = num3;
                }
                return rv2Var.compare(num, num2);
            case 2:
                Integer num4 = 0;
                int iCompare = ((y8f) obj3).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                Integer num5 = ((ejh) obj).c;
                if (num5 == null) {
                    num5 = num4;
                }
                Integer num6 = ((ejh) obj2).c;
                return num5.compareTo(num6 != null ? num6 : 0);
            case 3:
                int iCompare2 = ((y8f) obj3).compare(obj, obj2);
                return iCompare2 == 0 ? Boolean.valueOf(!((snh) obj).f).compareTo(Boolean.valueOf(!((snh) obj2).f)) : iCompare2;
            default:
                int iCompare3 = ((u45) obj3).compare(obj, obj2);
                if (iCompare3 != 0) {
                    return iCompare3;
                }
                String str = ((snh) obj2).j;
                if (str == null) {
                    str = "";
                }
                String str2 = ((snh) obj).j;
                return str.compareTo(str2 != null ? str2 : "");
        }
    }
}
