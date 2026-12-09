package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class hs9 {
    public static final hs9 b;
    public final List a;

    static {
        new hs9(bn1.O("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"));
        b = new hs9(bn1.O("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"));
    }

    public hs9(List list) {
        this.a = list;
        if (list.size() != 12) {
            ds.i("Month names must contain exactly 12 elements");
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
                ds.i("A month name can not be empty");
                throw null;
            }
            for (int i = 0; i < iNextInt; i++) {
                if (e77.i(this.a.get(iNextInt), this.a.get(i))) {
                    ds.g(tb2.q(new StringBuilder("Month names must be unique, but '"), (String) this.a.get(iNextInt), "' was repeated"));
                    throw null;
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hs9) {
            return this.a.equals(((hs9) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return ql2.R0(this.a, ", ", "MonthNames(", ")", gs9.z, 24);
    }
}
