package defpackage;

import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class bfg {
    public static final afg Companion = new afg();
    public final double a;
    public final String b;

    public /* synthetic */ bfg(int i, double d, String str) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, zeg.a.e());
            throw null;
        }
        this.a = d;
        this.b = str;
    }

    public final /* synthetic */ sqb a(Locale locale) {
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
        String str = this.b;
        currencyInstance.setCurrency(Currency.getInstance(str));
        double d = this.a;
        String str2 = currencyInstance.format(d);
        str2.getClass();
        return new sqb(ul8.S(d * 1000000.0d), str2, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bfg)) {
            return false;
        }
        bfg bfgVar = (bfg) obj;
        return Double.compare(this.a, bfgVar.a) == 0 && e77.i(this.b, bfgVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Double.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PriceResponse(amount=");
        sb.append(this.a);
        sb.append(", currencyCode=");
        return tb2.p(sb, this.b, ')');
    }
}
