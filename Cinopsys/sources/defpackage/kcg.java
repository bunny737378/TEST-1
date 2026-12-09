package defpackage;

import android.content.res.Resources;
import android.icu.text.NumberFormat;
import android.icu.util.ULocale;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class kcg {
    public final vmb a;
    public final ztk b;

    public kcg(vmb vmbVar, ztk ztkVar) {
        this.a = vmbVar;
        this.b = ztkVar;
    }

    public final String a(List list) {
        list.getClass();
        return ql2.R0(list, e(gz1.M, new String[0]), null, null, null, 62);
    }

    public final String b(int i) {
        String str = NumberFormat.getIntegerInstance((ULocale) this.b.t).format(i);
        str.getClass();
        return str;
    }

    public final String c(gz1 gz1Var, int i, String... strArr) {
        String quantityString;
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        gz1Var.getClass();
        boolean zIsEmpty = listAsList.isEmpty();
        Resources resources = (Resources) this.a.t;
        int iG = k2g.G(gz1Var);
        if (zIsEmpty) {
            quantityString = resources.getQuantityString(iG, i);
        } else {
            String[] strArr2 = (String[]) listAsList.toArray(new String[0]);
            quantityString = resources.getQuantityString(iG, i, Arrays.copyOf(strArr2, strArr2.length));
        }
        quantityString.getClass();
        return quantityString;
    }

    public final String d(kz1 kz1Var) {
        kz1Var.getClass();
        gu3 gu3Var = gu3.a;
        ea8 ea8VarN = gu3.N();
        int iOrdinal = kz1Var.ordinal();
        if (iOrdinal == 0) {
            return e(gz1.y, new String[0]);
        }
        if (iOrdinal == 1) {
            return e(gz1.z, String.valueOf(ea8VarN.q.getYear()));
        }
        if (iOrdinal != 2) {
            qp3.c();
            return null;
        }
        String strY = this.b.y(ea8VarN, "LLLL");
        if (strY.length() <= 0) {
            return strY;
        }
        return ((Object) c2i.z(strY.charAt(0))) + strY.substring(1);
    }

    public final String e(gz1 gz1Var, String... strArr) {
        String string;
        List listAsList = Arrays.asList(strArr);
        listAsList.getClass();
        gz1Var.getClass();
        boolean zIsEmpty = listAsList.isEmpty();
        Resources resources = (Resources) this.a.t;
        int iG = k2g.G(gz1Var);
        if (zIsEmpty) {
            string = resources.getString(iG);
        } else {
            String[] strArr2 = (String[]) listAsList.toArray(new String[0]);
            string = resources.getString(iG, Arrays.copyOf(strArr2, strArr2.length));
        }
        string.getClass();
        return string;
    }

    public final qwi f(int i) {
        return i >= 60 ? new qwi(b(i / 60), e(gz1.B, new String[0])) : new qwi(b(i), e(gz1.C, new String[0]));
    }
}
