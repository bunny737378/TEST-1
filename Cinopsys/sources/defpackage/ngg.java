package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class ngg implements bjd {
    public final rr5 q;

    public ngg(rr5 rr5Var) {
        this.q = rr5Var;
    }

    @Override // defpackage.bjd
    public final boolean P() {
        return this.q.q.inTransaction();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.q.close();
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00c2  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.bjd
    public final jjd f0(String str) {
        xgg xggVar;
        int i;
        str.getClass();
        rr5 rr5Var = this.q;
        pp6 pp6Var = null;
        if (!rr5Var.q.isOpen()) {
            q7b.j0(21, "connection is closed");
            throw null;
        }
        String upperCase = xcg.y1(str).toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        int length = upperCase.length() - 2;
        int i2 = -1;
        if (length >= 0) {
            int iT0 = 0;
            loop0: while (iT0 < length) {
                char cCharAt = upperCase.charAt(iT0);
                if (e77.s(cCharAt, 32) > 0) {
                    if (cCharAt != '-') {
                        if (cCharAt == '/') {
                            int iT1 = iT0 + 1;
                            if (upperCase.charAt(iT1) == '*') {
                                do {
                                    iT1 = xcg.T0(upperCase, '*', iT1 + 1, 4);
                                    if (iT1 < 0) {
                                        break loop0;
                                    }
                                    i = iT1 + 1;
                                    if (i >= length) {
                                        break;
                                    }
                                } while (upperCase.charAt(i) != '/');
                                iT0 = iT1 + 2;
                            }
                        }
                        i2 = iT0;
                        break;
                    }
                    if (upperCase.charAt(iT0 + 1) != '-') {
                        i2 = iT0;
                        break;
                    }
                    iT0 = xcg.T0(upperCase, '\n', iT0 + 2, 4);
                    if (iT0 < 0) {
                        break;
                    }
                }
                iT0++;
            }
        }
        String strSubstring = (i2 < 0 || i2 > upperCase.length()) ? null : upperCase.substring(i2, Math.min(i2 + 3, upperCase.length()));
        if (strSubstring == null) {
            return new ygg(rr5Var, str);
        }
        switch (strSubstring.hashCode()) {
            case 65636:
                if (!strSubstring.equals("BEG")) {
                    xggVar = null;
                } else if (!xcg.K0(upperCase, "EXCLUSIVE", false)) {
                    xggVar = !xcg.K0(upperCase, "IMMEDIATE", false) ? xgg.w : xgg.v;
                } else {
                    xggVar = xgg.u;
                }
                break;
            case 66913:
                if (!strSubstring.equals("COM")) {
                    xggVar = null;
                } else {
                    xggVar = xgg.q;
                }
                break;
            case 68795:
                if (!strSubstring.equals("END")) {
                    xggVar = null;
                } else {
                    xggVar = xgg.q;
                }
                break;
            case 81327:
                xggVar = (strSubstring.equals("ROL") && !xcg.K0(upperCase, " TO ", false)) ? xgg.t : null;
                break;
            default:
                xggVar = null;
                break;
        }
        if (xggVar != null) {
            return new ygg(rr5Var, str, xggVar);
        }
        if (strSubstring.equals("PRA")) {
            String lowerCase = upperCase.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (xcg.K0(xcg.r1(lowerCase, "journal_mode", ""), "=", false)) {
                pp6Var = pp6.N;
            }
        }
        if (pp6Var != null) {
            return new ygg(rr5Var, str, new zgg(rr5Var, str));
        }
        int iHashCode = strSubstring.hashCode();
        return (iHashCode == 79487 ? !strSubstring.equals("PRA") : iHashCode == 81978 ? !strSubstring.equals("SEL") : !(iHashCode == 85954 && strSubstring.equals("WIT"))) ? new ygg(rr5Var, str) : new zgg(rr5Var, str);
    }
}
