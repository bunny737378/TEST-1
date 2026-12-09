package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class su3 {
    public static final su3 b;
    public final List a;

    static {
        new su3(bn1.O("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"));
        b = new su3(bn1.O("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"));
    }

    public su3(List list) {
        this.a = list;
        if (list.size() != 7) {
            ds.i("Day of week names must contain exactly 7 elements");
            throw null;
        }
        Iterator it = bn1.E(list).iterator();
        while (true) {
            t47 t47Var = (t47) it;
            if (!t47Var.u) {
                return;
            }
            int iNextInt = t47Var.nextInt();
            if (((CharSequence) this.a.get(iNextInt)).length() <= 0) {
                ds.i("A day-of-week name can not be empty");
                throw null;
            }
            for (int i = 0; i < iNextInt; i++) {
                if (e77.i(this.a.get(iNextInt), this.a.get(i))) {
                    ds.g(tb2.q(new StringBuilder("Day-of-week names must be unique, but '"), (String) this.a.get(iNextInt), "' was repeated"));
                    throw null;
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof su3) {
            return this.a.equals(((su3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return ql2.R0(this.a, ", ", "DayOfWeekNames(", ")", ru3.z, 24);
    }
}
