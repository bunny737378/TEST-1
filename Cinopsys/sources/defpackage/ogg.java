package defpackage;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class ogg implements bjd {
    public final rr5 q;

    public ogg(rr5 rr5Var) {
        rr5Var.getClass();
        this.q = rr5Var;
    }

    @Override // defpackage.bjd
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final chg f0(String str) {
        str.getClass();
        rr5 rr5Var = this.q;
        rr5Var.getClass();
        String string = xcg.y1(str).toString();
        if (string.length() >= 3) {
            String upperCase = string.substring(0, 3).toUpperCase(Locale.ROOT);
            upperCase.getClass();
            int iHashCode = upperCase.hashCode();
            if (iHashCode == 79487 ? upperCase.equals("PRA") : !(iHashCode == 81978 ? !upperCase.equals("SEL") : !(iHashCode == 85954 && upperCase.equals("WIT")))) {
                ahg ahgVar = new ahg(rr5Var, str, (byte) 1);
                ahgVar.w = new int[0];
                ahgVar.x = new long[0];
                ahgVar.y = new double[0];
                ahgVar.z = new String[0];
                ahgVar.A = new byte[0][];
                return ahgVar;
            }
        }
        return new bhg(rr5Var, str);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.q.close();
    }
}
